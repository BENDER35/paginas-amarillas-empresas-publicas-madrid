using PaginasAmarillas.Core;

// Páginas Amarillas de las Empresas Públicas de Madrid — versión .NET (consola)
// La misma lógica que usa la ventana de Windows (PaginasAmarillas.Windows).
//   PaginasAmarillas --buscar "metro transporte"
//   PaginasAmarillas --listar --tipo "Fundación"
//   PaginasAmarillas --persona "Jorge Rodrigo"
//   PaginasAmarillas --self-test

var buscar = ""; var persona = ""; var tipo = ""; var ambito = ""; var idioma = "es"; var exportar = ""; var datos = "";
bool ayuda = false, listar = false, detalle = false, selfTest = false;

string Siguiente(int i) => i + 1 < args.Length ? args[i + 1] : "";
for (int i = 0; i < args.Length; i++)
{
    var a = args[i];
    switch (a)
    {
        case "--ayuda": case "--help": case "-h": ayuda = true; break;
        case "--buscar": case "-b": buscar = Siguiente(i); i++; break;
        case "--persona": persona = Siguiente(i); i++; break;
        case "--tipo": tipo = Siguiente(i); i++; break;
        case "--ambito": ambito = Siguiente(i); i++; break;
        case "--idioma": case "--lang": idioma = Siguiente(i); i++; break;
        case "--datos": datos = Siguiente(i); i++; break;
        case "--exportar": exportar = Siguiente(i); i++; break;
        case "--listar": case "-l": listar = true; break;
        case "--detalle": case "-d": detalle = true; break;
        case "--cli": break;
        case "--self-test": selfTest = true; break;
        default:
            if (a.StartsWith("--buscar=")) buscar = a[9..];
            else if (a.StartsWith("--persona=")) persona = a[10..];
            else if (a.StartsWith("--tipo=")) tipo = a[7..];
            else if (a.StartsWith("--ambito=")) ambito = a[9..];
            else if (a.StartsWith("--idioma=")) idioma = a[9..];
            else if (a.StartsWith("--lang=")) idioma = a[7..];
            else if (a.StartsWith("--datos=")) datos = a[8..];
            else if (a.StartsWith("--exportar=")) exportar = a[11..];
            else if (!a.StartsWith("-")) buscar = a;
            else Console.Error.WriteLine($"Opción desconocida: {a} (usa --ayuda)");
            break;
    }
}

const string AYUDA = """
    Páginas Amarillas de las Empresas Públicas de Madrid (.NET)

    Uso sin opciones: consola interactiva.
      --cli                 consola interactiva (explícito)
      --buscar <texto>      busca en todos los campos (admite varias palabras)
      --listar              lista todas las entidades
      --persona <texto>     busca en «persona de referencia»
      --buscar <texto> --detalle   muestra la ficha completa de cada resultado
      --tipo <tipo>         filtra por tipo
      --ambito <ámbito>     filtra por ámbito
      --idioma es|en|eu|ast idioma de la interfaz (español, inglés, euskera, asturiano/bable)
      --datos <ruta.csv>    usa otro fichero de datos
      --exportar <fichero>  exporta los resultados (.csv o .json)
      --self-test           ejecuta las pruebas automáticas
      --ayuda               esta ayuda

    Ejemplos:
      PaginasAmarillas --buscar "canal agua"
      PaginasAmarillas --buscar metro --detalle
      PaginasAmarillas --listar --tipo "Fundación" --idioma eu
    """;

if (ayuda) { Console.WriteLine(AYUDA); return 0; }

var t = new Idiomas(idioma);
BuscadorEmpresas buscador;
try { buscador = BuscadorEmpresas.Cargar(string.IsNullOrWhiteSpace(datos) ? null : datos); }
catch (Exception ex) { Console.Error.WriteLine("ERROR: " + ex.Message); return 2; }

if (selfTest) return Pruebas.Ejecutar(buscador) ? 0 : 1;

void Imprimir(IEnumerable<Empresa> filas)
{
    var r = filas.ToList();
    if (r.Count == 0) { Console.WriteLine(t["sin_resultados"]); return; }
    Console.WriteLine($"{r.Count} {t["resultados"]}:");
    foreach (var e in r)
    {
        Console.WriteLine($"  {e.Id,3}. {Recortar(e.Nombre, 62),-62} | {Recortar(e.Tipo, 33),-33} | {(string.IsNullOrWhiteSpace(e.Telefono) ? "-" : e.Telefono)}");
        if (detalle) Console.WriteLine("      " + e.Ficha(t).Replace("\n", "\n      "));
    }
}
static string Recortar(string s, int n) => s.Length > n ? s[..(n - 1)] + "…" : s;

void Exportar(List<Empresa> filas)
{
    if (exportar.EndsWith(".json", StringComparison.OrdinalIgnoreCase)) buscador.ExportarJson(exportar, filas);
    else buscador.ExportarCsv(exportar, filas);
    Console.WriteLine($"Exportado: {Path.GetFullPath(exportar)} ({filas.Count} filas)");
}

IEnumerable<Empresa> AplicarFiltros()
{
    IEnumerable<Empresa> r = !string.IsNullOrWhiteSpace(persona) ? buscador.BuscarPorPersona(persona)
        : !string.IsNullOrWhiteSpace(buscar) ? buscador.Buscar(buscar)
        : listar ? buscador.Todas : buscador.Todas;
    return buscador.Filtrar(r, tipo, ambito);
}

if (!string.IsNullOrWhiteSpace(buscar) || listar || !string.IsNullOrWhiteSpace(persona))
{
    var r = AplicarFiltros().ToList();
    Imprimir(r);
    if (!string.IsNullOrWhiteSpace(exportar)) Exportar(r);
    return 0;
}
if (!string.IsNullOrWhiteSpace(exportar)) { Exportar(buscador.Todas.ToList()); return 0; }

// Consola interactiva
Console.WriteLine($"== {t["titulo"]} ==");
Console.WriteLine($"{buscador.Total} {t["cargadas"]}");
Console.WriteLine(t["comandos"]);
while (true)
{
    Console.Write(t["prompt"]);
    var linea = Console.ReadLine();
    if (linea == null) break;
    linea = linea.Trim();
    if (linea == "") continue;
    var bajo = BuscadorEmpresas.Normalizar(linea);
    if (bajo == BuscadorEmpresas.Normalizar(t["salir"]) || bajo is "salir" or "exit" or "quit") break;
    if (bajo == BuscadorEmpresas.Normalizar(t["ayuda"]) || bajo is "ayuda" or "help") { Console.WriteLine(AYUDA); continue; }
    if (bajo is "listar" or "listar todas" or "list") { Imprimir(buscador.Todas); continue; }
    var texto = linea;
    foreach (var pref in new[] { "buscar ", "search ", "bilatu ", "buscar:" })
        if (bajo.StartsWith(BuscadorEmpresas.Normalizar(pref))) { texto = linea[pref.Length..].Trim(); break; }
    Imprimir(buscador.Buscar(texto));
}
return 0;
