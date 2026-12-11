namespace PaginasAmarillas.Core;

/// <summary>Pruebas automáticas compartidas (se ejecutan con --self-test).</summary>
public static class Pruebas
{
    public static bool Ejecutar(BuscadorEmpresas b)
    {
        bool ok = true;
        bool Comprobar(string nombre, bool condicion, string detalle = "")
        {
            Console.WriteLine((condicion ? "  ✓ " : "  ✗ FALLO ") + nombre + (detalle == "" ? "" : $"  [{detalle}]"));
            return condicion;
        }

        ok &= Comprobar("carga >= 90 entidades", b.Total >= 90, $"total={b.Total}");
        ok &= Comprobar("buscar 'metro' encuentra Metro de Madrid",
            b.Buscar("metro").Any(e => e.Nombre.Contains("Metro de Madrid")));
        ok &= Comprobar("buscar sin acentos 'television' encuentra Radio Televisión Madrid",
            b.Buscar("television").Any(e => e.Nombre.Contains("Radio Televisión")));
        ok &= Comprobar("buscar 'canal agua' (multi-palabra)",
            b.Buscar("canal agua").Any(e => e.Nombre.Contains("Canal de Isabel")));
        ok &= Comprobar("buscar por persona 'Jorge Rodrigo'", b.BuscarPorPersona("Jorge Rodrigo").Any());
        ok &= Comprobar("filtro tipo=Fundación > 10", b.Filtrar(b.Todas, "Fundación", "").Count() > 10);
        ok &= Comprobar("buscar EMT encuentra la Empresa Municipal de Transportes",
            b.Buscar("EMT").Any(e => e.Nombre.Contains("Empresa Municipal de Transportes")));
        ok &= Comprobar("al menos 40 con teléfono", b.Todas.Count(e => !string.IsNullOrWhiteSpace(e.Telefono)) >= 40);
        try
        {
            var tmpCsv = Path.GetTempFileName() + ".csv";
            var tmpJson = Path.GetTempFileName() + ".json";
            b.ExportarCsv(tmpCsv, b.Buscar("metro"));
            b.ExportarJson(tmpJson, b.Buscar("metro"));
            ok &= Comprobar("exportar CSV/JSON", File.Exists(tmpCsv) && File.Exists(tmpJson));
            File.Delete(tmpCsv); File.Delete(tmpJson);
            ok &= Comprobar("idiomas es/en/eu/ast cargan",
                new Idiomas("eu")["buscar"].Contains("Bilatu") && new Idiomas("ast")["titulo"].Contains("Páxines"));
        }
        catch (Exception ex) { ok &= Comprobar("exportar sin excepción", false, ex.Message); }

        Console.WriteLine(ok ? "SELF-TEST: OK ✅" : "SELF-TEST: FALLO ❌");
        return ok;
    }
}
