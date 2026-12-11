# Guía didáctica — Páginas Amarillas de las Empresas Públicas de Madrid

*Para aprender a usar el programa paso a paso, entender qué es una empresa pública y practicar con ejemplos reales. Disponible también en [English](GUIA-DIDACTICA-en.md) · [Euskara](GUIA-DIDACTICA-eu.md) · [Asturianu (bable)](GUIA-DIDACTICA-ast.md).*

---

## 1. ¿Qué es una empresa pública?

Una **empresa pública** es una entidad que presta un servicio de interés general (transporte, agua, vivienda…) y cuyo capital o tutela depende de una administración pública. En Madrid hay dos administraciones principales:

- la **Comunidad de Madrid** (metro, Canal de Isabel II, hospitales, universidades públicas…) y
- el **Ayuntamiento de Madrid** (EMT de autobuses, EMVS de vivienda, Mercamadrid, IFEMA…).

No todas tienen la misma forma jurídica. En este programa distinguimos:

| Tipo | Ejemplo | Idea clave |
|---|---|---|
| Sociedad mercantil pública | Metro de Madrid, S.A.; Canal de Isabel II, S.A. | Empresa como cualquier otra, pero de titularidad pública |
| Ente público / Agencia | Servicio Madrileño de Salud; Agencia de Ciberseguridad | Organismo con personalidad propia al servicio de una consejería |
| Consorcio | Consorcio Urbanístico Ciudad Universitaria | Varias administraciones colaboran en un proyecto (p. ej. urbanístico) |
| Fundación pública | Fundación IMDEA Energía; Fundación Canal | Patrimonio destinado a un fin de interés general |
| Universidad pública | Universidad Complutense; Universidad Politécnica | Docencia e investigación con financiación pública |

## 2. ¿Qué datos guarda el programa?

Por cada una de las **92 entidades** el programa guarda (de la ficha oficial en el Portal de Transparencia, verificados el 2026-12-11):

- **Nombre** y **sigla** cuando la hay (EMT, CRTM…).
- **Tipo**, **ámbito** (Comunidad de Madrid / Ayuntamiento de Madrid) y **sector de actividad**.
- **Consejería de adscripción** (de qué consejería depende).
- **Contacto**: dirección, teléfono, correo electrónico y web —cuando la ficha oficial lo publica—.
- **Persona de referencia**: el titular/responsable, presidente/a o consejero/a delegado/a que nombra la ficha oficial. Si no consta, verás «Consultar organigrama oficial» y el enlace a la fuente.
- **Estado** (activa o en liquidación), **fuente oficial** (URL) y **fecha de verificación**.

> 💡 Piensa en cada entidad como una **tarjeta de visita** guardada en un cajón. Buscar es encontrar la tarjeta correcta.

## 3. Primera puesta en marcha

### En Linux (Java)
Necesitas Java 17 o superior. Comprueba tu versión:
```bash
java -version
```
Ejecuta el programa (desde la carpeta donde descomprimiste el ZIP):
```bash
java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar
```
Se abre una ventana. ¡Ya está! Sin argumentos, el programa siempre abre la ventana gráfica.

### En Windows (.NET)
Necesitas Windows 10/11 de 64 bits. No hace falta instalar nada más: haz doble clic en
`PaginasAmarillas-EmpresasPublicasMadrid.exe` (versión autónoma de la release «todo en uno»).

## 4. Buscar paso a paso (ventana gráfica)

1. **Escribe en «Texto a buscar»** una palabra: `metro`, `agua`, `vivien`, `IMDEA`…
   - Da igual que pongas acentos o mayúsculas: `television` encuentra «Radio Televisión Madrid».
   - Si escribes varias palabras (`canal agua`), deben aparecer **todas** (en cualquier campo).
2. **Filtra** con los desplegables «Tipo» y «Ámbito» (p. ej. Tipo = *Fundación*).
3. **Pulsa una empresa** de la lista: abajo verás su ficha completa con teléfono, correo, persona de referencia, fuente oficial y fecha de verificación.
4. **Exportar…** guarda la lista visible en un fichero CSV o JSON para usarla en una hoja de cálculo.

### Ejemplos guiados
- 🔎 Buscar `metro` → Metro de Madrid, S.A. — teléfono 91 379 88 00, persona de referencia: su presidente según la ficha.
- 🔎 Buscar `canal agua` → Canal de Isabel II (ente público y sociedad), Canal Extensia, Canal Gestión Lanzarote y Fundación Canal.
- 🔎 Buscar `91545` → todas las entidades cuyo teléfono empieza por ese prefijo.
- 🔎 Filtrar Tipo = *Universidad pública* → las seis universidades públicas madrileñas.

## 5. Buscar desde la consola (satélite: también vale en Windows)

La consola es como la ventana pero escribiendo órdenes. Es muy útil para repetir búsquedas o guardar resultados.

```bash
# Java (Linux/macOS/Windows)
java -jar paginas.jar --buscar "canal agua" --detalle
java -jar paginas.jar --persona "Jorge Rodrigo"
java -jar paginas.jar --listar --tipo "Fundación"
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --cli                    # consola interactiva
java -jar paginas.jar --ayuda                  # ver todas las opciones
```

```powershell
# Windows (.NET consola, incluida en el código fuente)
.\PaginasAmarillas.Cli.exe --buscar "canal agua" --detalle
```
Nota: en la ventana de Windows (.exe gráfico) no hace falta consola; la versión de consola .NET comparte la misma lógica y sirve para pruebas y automatización.

**Consola interactiva:** al ejecutarla sin búsqueda muestra el indicador `buscar>`. Escribe:
```
buscar metro
listar
ayuda
salir
```

## 6. Cambiar el idioma

La interfaz está en **cuatro idiomas**. En la ventana, usa el selector «Idioma». En la consola:
```bash
java -jar paginas.jar --buscar metro --idioma en     # English
java -jar paginas.jar --buscar metro --idioma eu     # Euskara
java -jar paginas.jar --buscar metro --idioma ast    # Asturianu (bable)
java -jar paginas.jar --buscar metro --idioma es     # Español (por defecto)
```

## 7. Entender la ficha de una empresa

Ejemplo (Canal de Isabel II, S.A.):
- **Tipo** Sociedad mercantil pública · **Ámbito** Comunidad de Madrid
- **Sector** Agua potable y saneamiento — el programa resume de qué se ocupa.
- **Teléfono** 91 545 12 34 · **Correo** contacto@canaldeisabelsegunda.es
- **Persona de referencia**: nombre y cargo tal como figuran en la ficha oficial.
- **Fuente oficial**: el enlace a la ficha del Portal de Transparencia. **Pulsa siempre esa fuente** para confirmar que el dato sigue vigente.

## 8. Privacidad y buen uso (importante)

- Las personas citadas son **responsables públicos** (altos cargos o titulares) según fichas oficiales públicas: no se incluyen teléfonos ni correos personales.
- Los datos son una **fotografía del 2026-12-11**. Los cargos y teléfonos cambian: verifica en la fuente enlazada antes de usar un dato para gestiones oficiales, contratación o envíos.
- El programa funciona **sin conexión**: todo el trabajo (buscar, filtrar, exportar) ocurre en tu ordenador. Solo la actualización de datos (`tools/extraer_datos_oficiales.py`) consulta internet.

## 9. Para curiosos: compilar y comprobar que todo funciona

```bash
java -jar paginas.jar --self-test        # 10 comprobaciones automáticas (versión Java)
# En .NET:
PaginasAmarillas.Cli --self-test         # las mismas 10 comprobaciones
cd java && mvn test                      # tests JUnit 5 de la versión Java
```

Si algo falla, el programa termina con un código distinto de cero y un mensaje que explica qué pasó (por ejemplo, si no encuentra el fichero de datos te sugiere `--datos <ruta>` o la variable `PAGINAS_AMARILLAS_DATOS`).

## 10. Actualizar los datos

Los datos vienen del Portal de Transparencia. Para regenerar la base completa:
```bash
python3 tools/extraer_datos_oficiales.py
```
El script recorre la página oficial «Sector Público Autonómico», abre la ficha de cada entidad, extrae teléfono/correo/dirección/persona de referencia y escribe `data/empresas_publicas_madrid.csv` y `.json`. Las dos aplicaciones (Java y .NET) leen **ese mismo fichero**, así que una sola actualización sirve para ambas.

## 11. Ejercicios propuestos

1. Encuentra el teléfono de Metro de Madrid y el de la EMT. ¿En qué ámbitos están?
2. Busca «IMDEA» y ordena mentalmente qué institutos aparecen. ¿Qué tipo de entidades son?
3. Busca por persona: ¿qué empresas tienen a Jorge Rodrigo Domínguez como titular/presidente según su ficha?
4. Exporta a CSV todas las fundaciones (`--listar --tipo Fundación --exportar fundaciones.csv`) y ábrelo en tu hoja de cálculo.
5. Cambia el idioma a euskera o asturiano y repite la búsqueda `metro`. ¿Encuentra lo mismo? (Sí: los datos no cambian, solo la interfaz.)
6. Compila la versión Java desde el código (`cd java && mvn package`) y ejecuta `--self-test` sobre tu propio JAR.

## 12. Dónde está cada cosa

| Carpeta | Contenido |
|---|---|
| `data/` | La base de datos compartida (CSV + JSON) |
| `java/` | Programa para Linux (Java/Swing + consola) |
| `dotnet/PaginasAmarillas.Windows/` | Programa para Windows (.NET/WinForms) |
| `dotnet/PaginasAmarillas.Core/` | Lógica común (buscador, idiomas, pruebas) |
| `dotnet/PaginasAmarillas.Cli/` | Consola .NET (útil para pruebas) |
| `tools/` | Extractor de datos oficiales |
| `docs/` | Esta guía y los README en los cuatro idiomas |

¡A buscar! 🟡
