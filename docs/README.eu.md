# Madrilgo Enpresa Publikoen Orrialde Horiak

> Madrilgo enpresa eta erakunde publikoen **kontaktu-datuak** (telefonoa, posta elektronikoa, helbidea, webgunea) eta **erreferentziazko pertsonak** (titularra, presidentea, kontseilari delegatua) bilatzeko programaren.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid) · 🦊 GitLab ispilua: [BENDER_5000/paginas-amarillas-empresas-publicas-madrid](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid) · 📦 ZIP bertsioa: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Asturianu (bable)](README.ast.md) — 🪜 Didaktika-gida: [Euskara](GUIA-DIDACTICA-eu.md)

## Zer da?

Madrilgo **92 enpresa eta entitate publikoren** (Madrilgo Erkidegoa eta Madrilgo Udala) «orrialde horiak». Datuak **2026-12-11an** hartu ziren [Madrilgo Erkidegoko Gardentasun Ataritik (Sektore Publiko Autonomikoa, 2026ko Aurrekontuen Legea)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) eta udal webgune ofizialetatik.

Entitate bakoitzarentzat: izena, forma juridikoa (merkataritza-sozietate publikoa, erakunde publikoa/agentzia, partzuergoa, fundazioa, unibertsitate publikoa…), eremua, jarduera-sektorea, atxikipeneko saila, helbidea, telefonoa, posta elektronikoa, webgunea, **erreferentziazko pertsona** fitxa ofizialean agertzen denean (titularra/arduraduna, presidentea edo kontseilari delegatua), egoera, iturri ofizialaren URLa eta egiaztapen-data. Daturen bat fitxa ofizialean ez badago, programak adierazi egiten du eta iturrirantz estekatzen du.

## Bertsioak

| Plataforma | Teknologia | Nola exekutatu |
|---|---|---|
| 🐧 **Linux** (macOS/Windows ere) | **Java 17+** (Swing + kontsola, kanpoko mendekotasunik gabe) | `java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` bakanagarri autonomoa bertsioan) | Klik bikoitza `PaginasAmarillas-EmpresasPublicasMadrid.exe` fitxategian |
| .NET kontsola (proba eta automatizazioa) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --buscar "metro"` |

Bi bertsioek datu-base bera partekatzen dute: [`data/empresas_publicas_madrid.csv`](../data/empresas_publicas_madrid.csv) (eta JSON bertsioa).

## Erabilera azkarra

Leiho grafikoa (lehenespenez, argumenturik gabe): idatzi hitz bat (`metro`, `agua`, `television` — **azentuak ez du axola**), iragazi mota/eremuaren arabera nahi izanez gero, egin klik enpresa batean eta ikusiko duzu haren fitxa osoa (telefonoa, posta elektronikoa, erreferentziazko pertsona, iturri ofiziala…). Emaitzak CSV/JSONra **esporta** ditzakezu.

Kontsolan:
```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # hitz guztiek etortu behar dute bat
java -jar paginas.jar --persona "Jorge Rodrigo"         # erreferentziazko pertsonetan bakarrik bilatzen du
java -jar paginas.jar --listar --tipo "Fundación" --idioma eu
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                       # proba automatikoak
java -jar paginas.jar --cli                             # kontsola interaktiboa: bilatu <testua>, zerrendatu, laguntza, irten
```
.NET kontsolak aukera berberak ditu.

🌍 Interfazea **gaztelaniaz, ingelesez, euskaraz eta asturieraz (bable)** dago (`--idioma es|en|eu|ast` edo leihoaren hautatzailea).

## Datuak eta nola eguneratu

Iturri nagusia: Madrilgo Erkidegoko Gardentasun Ataria (egiaztapen-data lerro bakoitzean). Gehitu diren udal-erakundeak: EMT Madrid, Madrid Destino, EMVS Madrid, Mercamadrid, IFEMA Madrid, Garraio Eskualdeko Partzuergoa eta Madrid Espacios y Congresos.

```bash
python3 tools/extraer_datos_oficiales.py   # datu-basea iturri ofizialetik berregiten du
```
⚠️ Karguak eta telefonoak aldatu egiten dira: **egiaztatu beti datua fitxa bakoitzean estekatutako iturri ofizialean** erabilera profesional edo juridikoaren aurretik. Aipatutako pertsonak arduradun publikoak dira, adierazitako datan haien fitxa ofizialaren arabera.

## Eraikitzea

```bash
cd java && mvn package
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadrid.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Probak eta ispilua

Bi bertsioek `--self-test` dakarte (karga, azenturik gabeko eta hitz anitzeko bilaketa, pertsonaren araberako bilaketa, iragazkiak, CSV/JSON esportazioa, hizkuntzak); Javak JUnit 5 probak ere baditu. Biak berreraiki egiten dira CIan push bakoitzean.

Biltegia GitHuben bizi da eta **bi noranzkoetan ispilu automatikoki GitLabera** esportatzen da. Xehetasunak [`MIRROR.md`](MIRROR.md) fitxategian.

## Lizentzia

Kodea **MIT** lizentziapean ([LICENSE](../LICENSE)). Datuak gardentasun-atal ofizialetatik eta entitateen webgune publikoetatik datoz; egiaztatu estekatutako iturburuan.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
