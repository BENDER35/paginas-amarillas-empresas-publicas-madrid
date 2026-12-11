package es.bender.paginasamarillas;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Carga los datos (CSV compartido con la versión .NET) y busca entidades
 * por texto libre (sin distinguir mayúsculas ni acentos), por tipo,
 * por ámbito y por persona de referencia.
 */
public class BuscadorEmpresas {

    private final List<Empresa> empresas;

    public BuscadorEmpresas(List<Empresa> empresas) {
        this.empresas = List.copyOf(empresas);
    }

    public int total() { return empresas.size(); }
    public List<Empresa> todas() { return empresas; }

    /** Minúsculas y sin diacríticos: «television» encuentra «Televisión». */
    public static String normalizar(String texto) {
        if (texto == null) return "";
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{M}+", "")
                .toLowerCase(Locale.ROOT)
                .trim();
    }

    /**
     * Busca todas las palabras de la consulta (en cualquier campo).
     * Consulta vacía = todas. Ejemplo: buscar("metro transporte").
     */
    public List<Empresa> buscar(String consulta) {
        if (consulta == null || consulta.isBlank()) return empresas;
        String[] palabras = normalizar(consulta).split("\\s+");
        return empresas.stream()
                .filter(e -> Arrays.stream(palabras).allMatch(p -> e.textoBuscable().contains(p)))
                .collect(Collectors.toList());
    }

    /** Busca solo en el campo «persona de referencia». */
    public List<Empresa> buscarPorPersona(String texto) {
        if (texto == null || texto.isBlank()) return empresas;
        String q = normalizar(texto);
        return empresas.stream()
                .filter(e -> normalizar(e.getPersonaReferencia()).contains(q))
                .collect(Collectors.toList());
    }

    /** Filtra por tipo y/o ámbito (valores exactos de los desplegables; vacío = sin filtro). */
    public List<Empresa> filtrar(List<Empresa> base, String tipo, String ambito) {
        return base.stream()
                .filter(e -> tipo == null || tipo.isBlank() || e.getTipo().equalsIgnoreCase(tipo))
                .filter(e -> ambito == null || ambito.isBlank() || e.getAmbito().equalsIgnoreCase(ambito))
                .collect(Collectors.toList());
    }

    public List<String> tipos() {
        return empresas.stream().map(Empresa::getTipo).distinct().sorted().collect(Collectors.toList());
    }

    public List<String> ambitos() {
        return empresas.stream().map(Empresa::getAmbito).distinct().sorted().collect(Collectors.toList());
    }

    // ---------- Carga ----------
    /** Busca el CSV en: ruta explícita, ./data, ../data, ../../data y en el classpath/JAR. */
    public static BuscadorEmpresas cargar(Path rutaExplicita) throws IOException {
        List<Path> candidatos = new ArrayList<>();
        if (rutaExplicita != null) candidatos.add(rutaExplicita);
        String env = System.getenv("PAGINAS_AMARILLAS_DATOS");
        if (env != null && !env.isBlank()) candidatos.add(Path.of(env));
        candidatos.add(Path.of("data/empresas_publicas_madrid.csv"));
        candidatos.add(Path.of("../data/empresas_publicas_madrid.csv"));
        candidatos.add(Path.of("../../data/empresas_publicas_madrid.csv"));
        candidatos.add(Path.of("empresas_publicas_madrid.csv"));

        for (Path p : candidatos) {
            if (Files.isRegularFile(p)) {
                try (InputStream in = Files.newInputStream(p)) { return new BuscadorEmpresas(leerCsv(in)); }
            }
        }
        try (InputStream in = BuscadorEmpresas.class.getResourceAsStream("/empresas_publicas_madrid.csv")) {
            if (in != null) return new BuscadorEmpresas(leerCsv(in));
        }
        throw new IOException("No se encuentra empresas_publicas_madrid.csv. "
                + "Copia el CSV junto al programa, usa --datos <ruta> o la variable PAGINAS_AMARILLAS_DATOS.");
    }

    public static List<Empresa> leerCsv(InputStream in) throws IOException {
        List<Empresa> out = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String cabecera = br.readLine();
            if (cabecera == null) return out;
            List<String> cols = parsearLineaCsv(cabecera);
            Map<String, Integer> idx = new HashMap<>();
            for (int i = 0; i < cols.size(); i++) idx.put(cols.get(i).trim(), i);

            String linea;
            // El CSV está generado sin saltos dentro de campos entrecomillados complejos,
            // pero se soporta el caso leyendo registro a registro con comillas abiertas.
            StringBuilder registro = new StringBuilder();
            boolean dentroComillas = false;
            while ((linea = br.readLine()) != null) {
                if (registro.length() > 0) registro.append('\n');
                registro.append(linea);
                for (char c : linea.toCharArray()) if (c == '"') dentroComillas = !dentroComillas;
                if (dentroComillas) continue;
                List<String> v = parsearLineaCsv(registro.toString());
                registro.setLength(0);
                if (v.size() < 2 || v.get(0).isBlank()) continue;
                out.add(new Empresa(
                        parseEntero(campo(v, idx, "id")),
                        campo(v, idx, "nombre"), campo(v, idx, "tipo"), campo(v, idx, "ambito"),
                        campo(v, idx, "sector_actividad"), campo(v, idx, "consejeria_adscripcion"),
                        campo(v, idx, "direccion"), campo(v, idx, "telefono"), campo(v, idx, "email"),
                        campo(v, idx, "web"), campo(v, idx, "persona_referencia"), campo(v, idx, "estado"),
                        campo(v, idx, "fuente_url"), campo(v, idx, "fecha_verificacion")));
            }
        }
        return out;
    }

    private static String campo(List<String> v, Map<String, Integer> idx, String nombre) {
        Integer i = idx.get(nombre);
        return (i == null || i >= v.size()) ? "" : v.get(i);
    }

    private static int parseEntero(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }

    /** Parser CSV sencillo con soporte de comillas y comillas dobles escapadas. */
    static List<String> parsearLineaCsv(String linea) {
        List<String> campos = new ArrayList<>();
        StringBuilder actual = new StringBuilder();
        boolean dentro = false;
        for (int i = 0; i < linea.length(); i++) {
            char c = linea.charAt(i);
            if (dentro) {
                if (c == '"') {
                    if (i + 1 < linea.length() && linea.charAt(i + 1) == '"') { actual.append('"'); i++; }
                    else dentro = false;
                } else actual.append(c);
            } else if (c == '"' && actual.isEmpty()) {
                dentro = true;
            } else if (c == ',') {
                campos.add(actual.toString()); actual.setLength(0);
            } else actual.append(c);
        }
        campos.add(actual.toString());
        return campos;
    }

    // ---------- Exportación ----------
    public void exportarCsv(Path destino, List<Empresa> filas) throws IOException {
        try (BufferedWriter w = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            w.write(Empresa.cabeceraCsv()); w.newLine();
            for (Empresa e : filas) { w.write(e.aCsv()); w.newLine(); }
        }
    }

    public void exportarJson(Path destino, List<Empresa> filas) throws IOException {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < filas.size(); i++) {
            Empresa e = filas.get(i);
            sb.append("  {")
              .append("\"id\":").append(e.getId())
              .append(",\"nombre\":\"").append(escJson(e.getNombre())).append("\"")
              .append(",\"tipo\":\"").append(escJson(e.getTipo())).append("\"")
              .append(",\"ambito\":\"").append(escJson(e.getAmbito())).append("\"")
              .append(",\"sector_actividad\":\"").append(escJson(e.getSectorActividad())).append("\"")
              .append(",\"telefono\":\"").append(escJson(e.getTelefono())).append("\"")
              .append(",\"email\":\"").append(escJson(e.getEmail())).append("\"")
              .append(",\"web\":\"").append(escJson(e.getWeb())).append("\"")
              .append(",\"persona_referencia\":\"").append(escJson(e.getPersonaReferencia())).append("\"")
              .append(",\"direccion\":\"").append(escJson(e.getDireccion())).append("\"")
              .append(",\"fuente_url\":\"").append(escJson(e.getFuenteUrl())).append("\"}")
              .append(i + 1 < filas.size() ? ",\n" : "\n");
        }
        sb.append("]\n");
        Files.writeString(destino, sb.toString(), StandardCharsets.UTF_8);
    }

    private static String escJson(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ").replace("\r", " ");
    }
}
