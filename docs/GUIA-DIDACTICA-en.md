# Teaching guide — Yellow Pages of Madrid's Public Companies

*Learn to use the program step by step, understand what a public company is, and practise with real examples. Also in [Español](GUIA-DIDACTICA-es.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. What is a public company?

A **public company** provides a service of general interest (transport, water, housing…) and its capital or supervision belongs to a public administration. In Madrid the two main administrations are:

- the **Community of Madrid** (Metro, Canal de Isabel II, hospitals, public universities…) and
- the **Madrid City Council** (EMT buses, EMVS housing, Mercamadrid, IFEMA…).

They come in several legal forms, which this program distinguishes:

| Type | Example | Key idea |
|---|---|---|
| Public company (PLC/SA) | Metro de Madrid, S.A.; Canal de Isabel II, S.A. | A company like any other, but publicly owned |
| Public body / Agency | Servicio Madrileño de Salud; Agencia de Ciberseguridad | A body with its own legal personality serving a department |
| Consortium | Consorcio Urbanístico Ciudad Universitaria | Several administrations cooperate on a project (e.g. urban development) |
| Public foundation | Fundación IMDEA Energía; Fundación Canal | Assets dedicated to a purpose of general interest |
| Public university | Universidad Complutense; Universidad Politécnica | Teaching and research with public funding |

## 2. What data does the program store?

For each of the **92 entities** (official record in the Transparency Portal, verified 2026-12-11):

- **Name** and **acronym** where there is one (EMT, CRTM…).
- **Type**, **scope** (Community of Madrid / Madrid City Council) and **sector of activity**.
- **Parent department** it reports to.
- **Contact details**: address, phone, email and website —when the official record publishes them—.
- **Reference person**: the holder/responsible person, president or managing director named in the official record. If none is listed, you will see “Consultar organigrama oficial” (check the official organigram) and the source link.
- **Status** (active or being wound up), **official source** (URL) and **verification date**.

> 💡 Think of each entity as a **business card** in a drawer. Searching is finding the right card.

## 3. First run

### On Linux (Java)
You need Java 17 or newer (`java -version` to check). From the folder where you unzipped the release:
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar
```
A window opens. With no arguments the program always opens the graphical window.

### On Windows (.NET)
64-bit Windows 10/11; nothing else to install: double-click `PaginasAmarillas-EmpresasPublicasMadrid.exe` (the release's all-in-one self-contained build).

## 4. Searching step by step (graphical window)

1. **Type a word** in “Text to search”: `metro`, `agua`, `vivien`, `IMDEA`…
   - Accents and capitals don't matter: `television` finds “Radio Televisión Madrid”.
   - With several words (`canal agua`) **all** of them must appear (in any field).
2. **Filter** with the “Type” and “Scope” dropdowns (e.g. Type = *Fundación*).
3. **Click a company** in the list: below you will see its full card — phone, email, reference person, official source, verification date.
4. **Export…** saves the visible list as a CSV or JSON file for a spreadsheet.

Guided examples: 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (public body and company), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 `91545` → every entity whose phone starts with that prefix. 🔎 Type = *Universidad pública* → the six Madrid public universities.

## 5. Searching from the console

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # all words must match, full cards
java -jar paginas.jar --persona "Jorge Rodrigo"         # reference persons only
java -jar paginas.jar --listar --tipo "Fundación"       # list all, filtered by type
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # interactive console: buscar/listar/ayuda/salir
java -jar paginas.jar --ayuda                           # all options
```
The .NET console (`PaginasAmarillas.Cli`) accepts exactly the same options and shares the logic of the Windows window; it is handy for tests and automation.

## 6. Changing the language

The interface exists in **four languages**. In the window use the “Language” selector; in the console: `--idioma es|en|eu|ast` (Spanish, English, Basque, Asturian/bable).

## 7. Reading a company card

Example (Canal de Isabel II, S.A.): Type = public company · Scope = Community of Madrid · Sector = drinking water and sanitation · Phone 91 545 12 34 · Email contacto@canaldeisabelsegunda.es · Reference person as named in the official record · **Official source**: link to its Transparency Portal record — **always check that source** to confirm the data is still current.

## 8. Privacy and good practice

- Named people are **public officials** (holders/senior officers) from public official records: no personal phones or emails are included.
- The data are a **snapshot of 2026-12-11**. Roles and phone numbers change: verify at the linked source before using a detail for official procedures, procurement or mailings.
- The program works **offline**: searching, filtering and exporting happen on your computer. Only the data refresh (`tools/extraer_datos_oficiales.py`) uses the internet.

## 9. For the curious: building and self-checks

```bash
java -jar paginas.jar --self-test     # 10 automatic checks (Java version)
PaginasAmarillas.Cli --self-test      # the same 10 checks (.NET)
cd java && mvn test                   # JUnit 5 tests
```
If something fails, the exit code is non-zero and the message explains what happened (e.g. a missing data file suggests `--datos <path>` or the `PAGINAS_AMARILLAS_DATOS` variable).

## 10. Updating the data

```bash
python3 tools/extraer_datos_oficiales.py
```
The script walks the official “Sector Público Autonómico” page, opens each entity's record, extracts phone/email/address/reference person, and writes `data/empresas_publicas_madrid.csv` and `.json`. Both applications (Java and .NET) read **that same file**, so one refresh serves both.

## 11. Suggested exercises

1. Find the phone numbers of Metro de Madrid and EMT. Which scope is each?
2. Search `IMDEA` and list the institutes that appear. What type of entities are they?
3. Search by person: which companies have Jorge Rodrigo Domínguez as holder/president in their record?
4. Export all foundations to CSV (`--listar --tipo Fundación --exportar fundaciones.csv`) and open it in a spreadsheet.
5. Switch the interface to Basque or Asturian and repeat the `metro` search. Same results? (Yes: only the interface changes.)
6. Build the Java version from source (`cd java && mvn package`) and run `--self-test` on your own JAR.

## 12. Where everything lives

| Folder | Contents |
|---|---|
| `data/` | Shared database (CSV + JSON) |
| `java/` | Linux program (Java/Swing + console) |
| `dotnet/PaginasAmarillas.Windows/` | Windows program (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Shared logic (search, languages, tests) |
| `dotnet/PaginasAmarillas.Cli/` | .NET console (handy for testing) |
| `tools/` | Official-data extractor |
| `docs/` | This guide and the four READMEs |

Happy searching! 🟡
