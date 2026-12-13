# Yellow Pages of Madrid's Public Companies

> Search contact details (phone, email, address, website) and reference people (head, president, managing director) of Madrid's public companies and bodies.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid) · 🦊 GitLab mirror: [BENDER_5000/paginas-amarillas-empresas-publicas-madrid](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid) · 📦 Release ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [Euskara](README.eu.md) · [Asturianu (bable)](README.ast.md) — 🪜 Teaching guide: [English](GUIA-DIDACTICA-en.md)

## What is it?

A “yellow pages” of **92 Madrid public companies and entities** (Community of Madrid and Madrid City Council), with data retrieved on **2026-12-11** from the [Transparency Portal of the Community of Madrid (Autonomous Public Sector, 2026 Budget Law)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) and the official municipal websites.

For each entity: name, legal type (public company, public body/agency, consortium, foundation, public university…), scope, sector of activity, parent department, address, phone, email, website, **reference person** where the official record names one (holder/responsible person, president or managing director), status, official source URL and verification date. When a field is not in the official record, the program says so and links to the source.

## Versions

| Platform | Technology | How to run |
|---|---|---|
| 🐧 **Linux** (also macOS/Windows) | **Java 17+** (Swing + console, no external dependencies) | `java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (single self-contained `.exe` in the release) | Double-click `PaginasAmarillas-EmpresasPublicasMadrid.exe` |
| .NET console (tests/automation) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --buscar "metro"` |

Both share the same database: [`data/empresas_publicas_madrid.csv`](../data/empresas_publicas_madrid.csv) (plus JSON).

## Quick use

Graphical window (default, no arguments): type a word (`metro`, `agua`, `television` — **accents don't matter**), optionally filter by type/scope, click a company and see its full card (phone, email, reference person, official source…). You can **export** results to CSV/JSON.

Console:
```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # all words must match
java -jar paginas.jar --persona "Jorge Rodrigo"         # search reference persons only
java -jar paginas.jar --listar --tipo "Fundación" --idioma en
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                       # automatic tests
java -jar paginas.jar --cli                             # interactive console: buscar <text>, listar, ayuda, salir
```
The .NET console uses the same options.

🌍 Interface in **Spanish, English, Basque (euskera) and Asturian (bable)** (`--idioma es|en|eu|ast` or the window's selector).

## Data and how to refresh it

Main source: Transparency Portal of the Community of Madrid (verification date in every row). Municipal entities added: EMT Madrid, Madrid Destino, EMVS Madrid, Mercamadrid, IFEMA Madrid, Regional Transport Consortium and Madrid Espacios y Congresos.

```bash
python3 tools/extraer_datos_oficiales.py   # regenerates the database from the official source
```
⚠️ Roles and phone numbers change: **always verify the data at the official source linked in each card** before professional or legal use. Named people are public officials according to their official record on the stated date.

## Building

```bash
cd java && mvn package                                   # Java 17+, runs JUnit 5 tests
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadrid.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Tests and mirror

Both versions ship `--self-test` (loading, accent-insensitive and multi-word search, by-person search, filters, CSV/JSON export, languages); Java also has JUnit 5 tests. Both are rebuilt in CI on every push.

The repository lives on GitHub and is **automatically mirrored to GitLab in both directions**. Details in [`MIRROR.md`](MIRROR.md).

## Licence

Code under the **MIT** licence ([LICENSE](../LICENSE)). Data from official transparency portals and public entity websites; verify at the linked source.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
