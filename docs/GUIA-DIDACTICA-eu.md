# Didaktika-gida — Madrilgo Enpresa Publikoen Orrialde Horiak

*Programa pausoz pauso erabiltzen ikasteko, enpresa publikoa zer den ulertzeko eta adibide errealeekin praktikatzeko. [Español](GUIA-DIDACTICA-es.md) · [English](GUIA-DIDACTICA-en.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md) ere bai.*

---

## 1. Zer da enpresa publiko bat?

**Enpresa publikoa** interes orokorreko zerbitzu bat (garraioa, ura, etxebizitza…) eskaintzen duen erakundea da, eta haren kapitala edo tutoretza administrazio publiko batena da. Madrilen bi administrazio nagusi daude:

- **Madrilgo Erkidegoa** (metroa, Canal de Isabel II, ospitaleak, unibertsitate publikoak…) eta
- **Madrilgo Udala** (EMT autobusak, EMVS etxebizitza, Mercamadrid, IFEMA…).

Forma juridiko desberdinak dituzte, eta programa honek bereizten ditu:

| Mota | Adibidea | Gako-ideia |
|---|---|---|
| Merkataritza-sozietate publikoa | Metro de Madrid, S.A.; Canal de Isabel II, S.A. | Edozein enpresa bezala, baina jabari publikokoa |
| Erakunde publikoa / Agentzia | Servicio Madrileño de Salud; Agencia de Ciberseguridad | Sail baten zerbitzura dagoen nortasun juridiko propioa duen organoa |
| Partzuergoa | Consorcio Urbanístico Ciudad Universitaria | Administrazio batzuek proiektu batean elkarlanean (adib. hirigintza) |
| Fundazio publikoa | Fundación IMDEA Energía; Fundación Canal | Interes orokorreko helburura bideratutako ondarea |
| Unibertsitate publikoa | Universidad Complutense; Universidad Politécnica | Irakaskuntza eta ikerkuntza finantziazio publikoarekin |

## 2. Zer datu gordetzen ditu programak?

**92 entitateetako** bakoitzeko (Gardentasun Atariko fitxa ofiziala, 2026-12-11n egiaztatuta):

- **Izena** eta, badagoenean, **sigla** (EMT, CRTM…).
- **Mota**, **eremua** (Madrilgo Erkidegoa / Madrilgo Udala) eta **jarduera-sektorea**.
- **Atxikipeneko saila**.
- **Kontaktua**: helbidea, telefonoa, posta elektronikoa eta webgunea —fitxa ofizialean argitaratzen badira—.
- **Erreferentziazko pertsona**: fitxa ofizialean izendatutako titularra/arduraduna, presidentea edo kontseilari delegatua. Ez badago jasota, «Consultar organigrama oficial» ikusiko duzu eta iturriaren esteka.
- **Egoera** (aktiboa edo likidazioan), **iturri ofiziala** (URLa) eta **egiaztapen-data**.

> 💡 Pentsa entitate bakoitza kutxa batean gordetako **bisita-txartela** dela. Bilatzea txartel zuzena aurkitzea da.

## 3. Lehen abiaraztea

### Linuxen (Java)
Java 17 edo berriagoa behar duzu (`java -version` komandoarekin egiazta dezakezu). ZIPa deskonprimitu duzun karpetatik:
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar
```
Leiho bat irekiko da. Argumenturik gabe, programak beti irekitzen du leiho grafikoa.

### Windowsen (.NET)
64 biteko Windows 10/11 behar duzu; ez duzu ezer gehiago instalatu beharrik: egin klik bikoitza `PaginasAmarillas-EmpresasPublicasMadrid.exe` fitxategian (bertsioaren «dena batera» bertsio autonomoa).

## 4. Bilaketa pausoz pauso (leiho grafikoa)

1. **Idatzi hitz bat** «Bilatu beharreko testua» eremuan: `metro`, `agua`, `vivien`, `IMDEA`…
   - Azentuak eta maiuskulek ez dute axola: `television` aurkitzen du «Radio Televisión Madrid».
   - Hitz batzuk idazten badituzu (`canal agua`), **guztiak** agertu behar dira (edozein eremutan).
2. **Iragazi** «Mota» eta «Eremua» goitibeherakoekin (adib. Mota = *Fundación*).
3. **Egin klik enpresa batean** zerrendan: behean ikusiko duzu haren fitxa osoa —telefonoa, posta elektronikoa, erreferentziazko pertsona, iturri ofiziala, egiaztapen-data—.
4. **Esportatu…** ikusgai dagoen zerrenda CSV edo JSON fitxategi batean gordetzen du kalkulu-orri batean erabiltzeko.

Gidatutako adibideak: 🔎 `metro` → Metro de Madrid, S.A. (91 379 88 00). 🔎 `canal agua` → Canal de Isabel II (erakunde publikoa eta sozietatea), Canal Extensia, Canal Gestión Lanzarote, Fundación Canal. 🔎 `91545` → telefonoa aurrizki horrekin hasten zaien entitate guztiak. 🔎 Mota = *Universidad pública* → Madrilgo sei unibertsitate publikoak.

## 5. Kontsolatik bilatzea

```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # hitz guztiek bat etorri behar dute, fitxa osoak
java -jar paginas.jar --persona "Jorge Rodrigo"         # erreferentziazko pertsonetan soilik
java -jar paginas.jar --listar --tipo "Fundación"       # motaren arabera iragazita zerrendatzen du
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                             # kontsola interaktiboa: bilatu/zerrendatu/laguntza/irten
java -jar paginas.jar --ayuda                           # aukera guztiak
```
.NET kontsolak (`PaginasAmarillas.Cli`) aukera berberak onartzen ditu eta Windows leihoaren logika partekatzen du; probetarako eta automatizaziorako erabilgarria da.

## 6. Hizkuntza aldatzea

Interfazea **lau hizkuntzatan** dago. Leihoan, erabili «Hizkuntza» hautatzailea; kontsolan: `--idioma es|en|eu|ast` (gaztelania, ingelesa, euskara, asturiera/bable).

## 7. Enpresaren fitxa irakurtzea

Adibidea (Canal de Isabel II, S.A.): Mota = merkataritza-sozietate publikoa · Eremua = Madrilgo Erkidegoa · Sektorea = edateko ura eta saneamendua · Telefonoa 91 545 12 34 · Posta elektronikoa contacto@canaldeisabelsegunda.es · Erreferentziazko pertsona fitxa ofizialean izendatutakoa · **Iturri ofiziala**: Gardentasun Atariko fitxaren lotura — **egiaztatu beti iturri hori** datua oraindik indarrean dagoela baieztatzeko.

## 8. Pribatutasuna eta erabilera ona

- Aipatutako pertsonak **arduradun publikoak** dira (goi-kargudunak edo titularrak) fitxa ofizial publikoen arabera: ez dago telefono edo posta pertsonalik.
- Datuak **2026-12-11ko argazkia** dira. Karguak eta telefonoak aldatu egiten dira: egiaztatu lotutako iturburuan daturen bat izapide ofizialetarako, kontrataziorako edo bidalketarako erabili aurretik.
- Programa **konexiorik gabe** funtzionatzen du: bilaketa, iragazketa eta esportazioa zure ordenagailuan egiten dira. Datuen eguneratzeak soilik (`tools/extraer_datos_oficiales.py`) erabiltzen du internet.

## 9. Jakin-minduentzat: eraikitzea eta autoegiaztapenak

```bash
java -jar paginas.jar --self-test     # 10 egiaztapen automatiko (Java bertsioa)
PaginasAmarillas.Cli --self-test      # kontrol berberak (.NET)
cd java && mvn test                   # Java bertsioko JUnit 5 probak
```
Zerbait huts egiten badu, irteera-kodea ez-zero izango da eta mezuak azalduko du zer gertatu den (adib. datu-fitxategia falta bada, `--datos <bidea>` edo `PAGINAS_AMARILLAS_DATOS` aldagaia iradokiko du).

## 10. Datuak eguneratzea

```bash
python3 tools/extraer_datos_oficiales.py
```
Scriptak «Sector Público Autonómico» orri ofiziala zeharkatzen du, entitate bakoitzaren fitxa irekitzen du, telefonoa/posta/helbidea/erreferentziazko pertsona ateratzen ditu, eta `data/empresas_publicas_madrid.csv` eta `.json` idazten ditu. Bi aplikazioek (Java eta .NET) **fitxategi bera** irakurtzen dute, beraz eguneratze bakarrak biei balio die.

## 11. Proposatutako ariketak

1. Aurkitu Metro de Madriden eta EMTren telefonoak. Zein eremutakoak dira?
2. Bilatu `IMDEA` eta adierazi agertzen diren institutuak. Zer mota entitate dira?
3. Bilatu pertsonaren arabera: zein enpresek dute Jorge Rodrigo Domínguez titular/presidente gisa fitxan?
4. Esportatu fundazio guztiak CSVra (`--listar --tipo Fundación --exportar fundaciones.csv`) eta ireki kalkulu-orri batean.
5. Aldatu interfazea euskaraz edo asturieraz eta errepikatu `metro` bilaketa. Emaitza berdinak ematen ditu? (Bai: datuak ez dira aldatzen, interfazea soilik.)
6. Eraiki Java bertsioa iturritik (`cd java && mvn package`) eta exekutatu `--self-test` zure JARrarekin.

## 12. Non dagoen zer

| Karpeta | Edukia |
|---|---|
| `data/` | Partekatutako datu-basea (CSV + JSON) |
| `java/` | Linux programa (Java/Swing + kontsola) |
| `dotnet/PaginasAmarillas.Windows/` | Windows programa (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Logika partekatua (bilatzailea, hizkuntzak, probak) |
| `dotnet/PaginasAmarillas.Cli/` | .NET kontsola (probetarako erabilgarria) |
| `tools/` | Datu ofizialen erauzgailua |
| `docs/` | Gida hau eta lau READMEak |

Bilatu zoriontsu! 🟡
