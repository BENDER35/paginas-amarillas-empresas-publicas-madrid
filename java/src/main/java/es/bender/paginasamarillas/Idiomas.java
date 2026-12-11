package es.bender.paginasamarillas;

import java.util.*;

/** Textos de interfaz en español, inglés, euskera y asturiano (bable). */
public class Idiomas {
    public static final List<String> CODIGOS = List.of("es", "en", "eu", "ast");
    private final String codigo;
    private final Map<String, String> t;

    private static final Map<String, Map<String, String>> TEXTOS = new HashMap<>();
    static {
        TEXTOS.put("es", Map.ofEntries(
            e("titulo", "Páginas Amarillas de las Empresas Públicas de Madrid"),
            e("buscar", "Texto a buscar (nombre, sector, teléfono, persona…)"),
            e("listar", "Listar todas"), e("resultados", "resultados"), e("sin_resultados", "Sin resultados para esa búsqueda."),
            e("salir", "salir"), e("ayuda", "ayuda"), e("tipo", "Tipo"), e("ambito", "Ámbito"),
            e("sector", "Sector / actividad"), e("consejeria", "Consejería de adscripción"),
            e("direccion", "Dirección"), e("telefono", "Teléfono"), e("email", "Correo electrónico"),
            e("web", "Web"), e("persona", "Persona de referencia"), e("estado", "Estado"),
            e("fuente", "Fuente oficial"), e("fecha", "Fecha de verificación"),
            e("todos_tipos", "Todos los tipos"), e("todos_ambitos", "Todos los ámbitos"),
            e("idioma", "Idioma"), e("exportar", "Exportar…"),
            e("escribe_busqueda", "Escribe algo y pulsa Enter o «Buscar»."),
            e("comandos", "Comandos interactivos:  buscar <texto> | listar | ayuda | salir"),
            e("prompt", "buscar> "),
            e("cargadas", "entidades cargadas")
        ));
        TEXTOS.put("en", Map.ofEntries(
            e("titulo", "Yellow Pages of Madrid's Public Companies"),
            e("buscar", "Text to search (name, sector, phone, person…)"),
            e("listar", "List all"), e("resultados", "results"), e("sin_resultados", "No results for that search."),
            e("salir", "quit"), e("ayuda", "help"), e("tipo", "Type"), e("ambito", "Scope"),
            e("sector", "Sector / activity"), e("consejeria", "Parent department"),
            e("direccion", "Address"), e("telefono", "Phone"), e("email", "Email"),
            e("web", "Website"), e("persona", "Reference person"), e("estado", "Status"),
            e("fuente", "Official source"), e("fecha", "Verification date"),
            e("todos_tipos", "All types"), e("todos_ambitos", "All scopes"),
            e("idioma", "Language"), e("exportar", "Export…"),
            e("escribe_busqueda", "Type something and press Enter or «Search»."),
            e("comandos", "Interactive commands:  search <text> | list | help | quit"),
            e("prompt", "search> "),
            e("cargadas", "entities loaded")
        ));
        TEXTOS.put("eu", Map.ofEntries(
            e("titulo", "Madrilgo Enpresa Publikoen Orrialde Horiak"),
            e("buscar", "Bilatu beharreko testua (izena, sektorea, telefonoa, pertsona…)"),
            e("listar", "Zerrendatu dena"), e("resultados", "emaitza"), e("sin_resultados", "Ez dago emaitzarik bilaketa horretarako."),
            e("salir", "irten"), e("ayuda", "laguntza"), e("tipo", "Mota"), e("ambito", "Eremua"),
            e("sector", "Sektorea / jarduera"), e("consejeria", "Atxikipeneko saila"),
            e("direccion", "Helbidea"), e("telefono", "Telefonoa"), e("email", "Posta elektronikoa"),
            e("web", "Webgunea"), e("persona", "Erreferentziazko pertsona"), e("estado", "Egoera"),
            e("fuente", "Iturri ofiziala"), e("fecha", "Egiaztapen-data"),
            e("todos_tipos", "Mota guztiak"), e("todos_ambitos", "Eremu guztiak"),
            e("idioma", "Hizkuntza"), e("exportar", "Esportatu…"),
            e("escribe_busqueda", "Idatzi zerbait eta sakatu Sartu edo «Bilatu»."),
            e("comandos", "Elkarrekintza-komandoak:  bilatu <testua> | zerrendatu | laguntza | irten"),
            e("prompt", "bilatu> "),
            e("cargadas", "entitate kargatuak")
        ));
        TEXTOS.put("ast", Map.ofEntries(
            e("titulo", "Páxines Amarilles de les Empreses Públiques de Madrid"),
            e("buscar", "Testu a buscar (nome, sector, teléfonu, persona…)"),
            e("listar", "Llistar toes"), e("resultados", "resultaos"), e("sin_resultados", "Nun hai resultadu pa esa busca."),
            e("salir", "salir"), e("ayuda", "ayuda"), e("tipo", "Tipu"), e("ambito", "Ámbitu"),
            e("sector", "Sector / actividá"), e("consejeria", "Conseyera d'adscripción"),
            e("direccion", "Direición"), e("telefono", "Teléfonu"), e("email", "Corréu electrónicu"),
            e("web", "Web"), e("persona", "Persona de referencia"), e("estado", "Estáu"),
            e("fuente", "Fonte oficial"), e("fecha", "Fecha de verificación"),
            e("todos_tipos", "Toos los tipos"), e("todos_ambitos", "Toos los ámbbitos"),
            e("idioma", "Idioma"), e("exportar", "Esportar…"),
            e("escribe_busqueda", "Escribi daqué y calca Enter o «Buscar»."),
            e("comandos", "Comandos interactivos:  buscar <testu> | llistar | ayuda | salir"),
            e("prompt", "buscar> "),
            e("cargadas", "entidaes cargaes")
        ));
    }

    private static Map.Entry<String, String> e(String k, String v) { return Map.entry(k, v); }

    public Idiomas(String codigo) {
        String c = (codigo == null || codigo.isBlank()) ? "es" : codigo.toLowerCase(Locale.ROOT);
        if (c.startsWith("en")) c = "en"; else if (c.startsWith("eu") || c.startsWith("ba")) c = "eu";
        else if (c.startsWith("ast") || c.startsWith("bable")) c = "ast"; else c = "es";
        this.codigo = c;
        this.t = TEXTOS.getOrDefault(c, TEXTOS.get("es"));
    }

    public String codigo() { return codigo; }
    public String get(String clave) { return t.getOrDefault(clave, TEXTOS.get("es").getOrDefault(clave, clave)); }

    public static String nombreVisible(String codigo) {
        return switch (codigo) {
            case "en" -> "English";
            case "eu" -> "Euskara";
            case "ast" -> "Asturianu (bable)";
            default -> "Español";
        };
    }
}
