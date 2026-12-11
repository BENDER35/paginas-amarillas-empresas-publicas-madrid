namespace PaginasAmarillas.Core;

/// <summary>Una empresa/entidad pública de Madrid con sus datos de contacto.</summary>
public sealed class Empresa
{
    public int Id { get; init; }
    public string Nombre { get; init; } = "";
    public string Tipo { get; init; } = "";
    public string Ambito { get; init; } = "";
    public string SectorActividad { get; init; } = "";
    public string ConsejeriaAdscripcion { get; init; } = "";
    public string Direccion { get; init; } = "";
    public string Telefono { get; init; } = "";
    public string Email { get; init; } = "";
    public string Web { get; init; } = "";
    public string PersonaReferencia { get; init; } = "";
    public string Estado { get; init; } = "";
    public string FuenteUrl { get; init; } = "";
    public string FechaVerificacion { get; init; } = "";

    /// <summary>Texto completo normalizado (minúsculas, sin acentos) para buscar.</summary>
    public string TextoBuscable() => BuscadorEmpresas.Normalizar(string.Join(" ",
        Nombre, Tipo, Ambito, SectorActividad, ConsejeriaAdscripcion, Direccion,
        Telefono, Email, Web, PersonaReferencia, Estado));

    /// <summary>Ficha detallada en texto, lista para consola o para el detalle de la GUI.</summary>
    public string Ficha(Idiomas t)
    {
        static string V(string s) => string.IsNullOrWhiteSpace(s) ? "-" : s;
        return string.Join("\n",
            Nombre,
            new string('—', Math.Min(Nombre.Length, 70)),
            $"{t["tipo"]}: {V(Tipo)}",
            $"{t["ambito"]}: {V(Ambito)}",
            $"{t["sector"]}: {V(SectorActividad)}",
            $"{t["consejeria"]}: {V(ConsejeriaAdscripcion)}",
            $"{t["direccion"]}: {V(Direccion)}",
            $"{t["telefono"]}: {V(Telefono)}",
            $"{t["email"]}: {V(Email)}",
            $"{t["web"]}: {V(Web)}",
            $"{t["persona"]}: {V(PersonaReferencia)}",
            $"{t["estado"]}: {V(Estado)}",
            $"{t["fuente"]}: {V(FuenteUrl)}",
            $"{t["fecha"]}: {V(FechaVerificacion)}");
    }

    public string ACsv()
    {
        string[] campos = { Id.ToString(), Nombre, Tipo, Ambito, SectorActividad, ConsejeriaAdscripcion,
            Direccion, Telefono, Email, Web, PersonaReferencia, Estado, FuenteUrl, FechaVerificacion };
        return string.Join(",", campos.Select(c =>
            c.Contains(',') || c.Contains('"') || c.Contains('\n') ? "\"" + c.Replace("\"", "\"\"") + "\"" : c));
    }

    public const string CabeceraCsv =
        "id,nombre,tipo,ambito,sector_actividad,consejeria_adscripcion,direccion,telefono,email,web,persona_referencia,estado,fuente_url,fecha_verificacion";

    public override string ToString() => Nombre;
}
