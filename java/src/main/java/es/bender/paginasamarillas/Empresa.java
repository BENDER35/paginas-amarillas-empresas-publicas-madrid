package es.bender.paginasamarillas;

import java.util.Objects;

/** Una empresa/entidad pública de Madrid con sus datos de contacto. */
public class Empresa {
    private final int id;
    private final String nombre, tipo, ambito, sectorActividad, consejeriaAdscripcion;
    private final String direccion, telefono, email, web, personaReferencia;
    private final String estado, fuenteUrl, fechaVerificacion;

    public Empresa(int id, String nombre, String tipo, String ambito, String sectorActividad,
                   String consejeriaAdscripcion, String direccion, String telefono, String email,
                   String web, String personaReferencia, String estado, String fuenteUrl, String fechaVerificacion) {
        this.id = id;
        this.nombre = n(nombre); this.tipo = n(tipo); this.ambito = n(ambito);
        this.sectorActividad = n(sectorActividad); this.consejeriaAdscripcion = n(consejeriaAdscripcion);
        this.direccion = n(direccion); this.telefono = n(telefono); this.email = n(email);
        this.web = n(web); this.personaReferencia = n(personaReferencia); this.estado = n(estado);
        this.fuenteUrl = n(fuenteUrl); this.fechaVerificacion = n(fechaVerificacion);
    }

    private static String n(String s) { return s == null ? "" : s.trim(); }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getAmbito() { return ambito; }
    public String getSectorActividad() { return sectorActividad; }
    public String getConsejeriaAdscripcion() { return consejeriaAdscripcion; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getWeb() { return web; }
    public String getPersonaReferencia() { return personaReferencia; }
    public String getEstado() { return estado; }
    public String getFuenteUrl() { return fuenteUrl; }
    public String getFechaVerificacion() { return fechaVerificacion; }

    /** Texto completo normalizado (minúsculas, sin acentos) para buscar. */
    public String textoBuscable() {
        return BuscadorEmpresas.normalizar(String.join(" ", nombre, tipo, ambito, sectorActividad,
                consejeriaAdscripcion, direccion, telefono, email, web, personaReferencia, estado));
    }

    /** Ficha detallada en texto, lista para consola o para el área de detalle de la GUI. */
    public String ficha(Idiomas t) {
        StringBuilder sb = new StringBuilder();
        sb.append(nombre).append("\n");
        sb.append("—".repeat(Math.min(nombre.length(), 70))).append("\n");
        linea(sb, t.get("tipo"), tipo);
        linea(sb, t.get("ambito"), ambito);
        linea(sb, t.get("sector"), sectorActividad);
        linea(sb, t.get("consejeria"), consejeriaAdscripcion);
        linea(sb, t.get("direccion"), direccion);
        linea(sb, t.get("telefono"), telefono);
        linea(sb, t.get("email"), email);
        linea(sb, t.get("web"), web);
        linea(sb, t.get("persona"), personaReferencia);
        linea(sb, t.get("estado"), estado);
        linea(sb, t.get("fuente"), fuenteUrl);
        linea(sb, t.get("fecha"), fechaVerificacion);
        return sb.toString();
    }

    private void linea(StringBuilder sb, String etiqueta, String valor) {
        sb.append(etiqueta).append(": ").append(valor.isBlank() ? t_noConsta(etiqueta) : valor).append("\n");
    }

    private String t_noConsta(String etiqueta) { return "-"; }

    @Override public String toString() { return nombre; }

    @Override public boolean equals(Object o) {
        return o instanceof Empresa e && id == e.id && nombre.equals(e.nombre);
    }
    @Override public int hashCode() { return Objects.hash(id, nombre); }

    /** Línea CSV escapada (comillas dobles si hay comas/comillas/saltos). */
    public String aCsv() {
        String[] campos = {String.valueOf(id), nombre, tipo, ambito, sectorActividad, consejeriaAdscripcion,
                direccion, telefono, email, web, personaReferencia, estado, fuenteUrl, fechaVerificacion};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < campos.length; i++) {
            if (i > 0) sb.append(',');
            String c = campos[i];
            if (c.contains(",") || c.contains("\"") || c.contains("\n")) sb.append('"').append(c.replace("\"", "\"\"")).append('"');
            else sb.append(c);
        }
        return sb.toString();
    }

    public static String cabeceraCsv() {
        return "id,nombre,tipo,ambito,sector_actividad,consejeria_adscripcion,direccion,telefono,email,web,persona_referencia,estado,fuente_url,fecha_verificacion";
    }
}
