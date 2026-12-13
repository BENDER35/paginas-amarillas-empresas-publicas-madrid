# Páxines Amarilles de les Empreses Públiques de Madrid

> Buscador de los **datos de contautu** (teléfonu, corréu, direición, web) y **persones de referencia** (titular, presidente, conseyeru delegáu) de les empreses y entidaes públiques de Madrid.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid) · 🦊 Espeyu en GitLab: [BENDER_5000/paginas-amarillas-empresas-publicas-madrid](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid) · 📦 ZIP de la release: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid/releases/tag/v1.0.0)
>
> 🌍 [Español](../README.md) · [English](README.en.md) · [Euskara](README.eu.md) — 🪜 Guía didáutica: [Asturianu](GUIA-DIDACTICA-ast.md)

## ¿Qué ye?

Unes «páxines amarilles» de les **92 empreses y entidaes públiques de Madrid** (Comunidá de Madrid y Conceyu de Madrid), con datos tomaos el **2026-12-11** del [Portal de Tresparencia de la Comunidá de Madrid (Sector Públicu Autonómicu, Ley de Presupuestos 2026)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y de les webs oficiales municipales.

Por entidá: nome, tipu xurídicu (sociedá mercantil pública, ente públicu/axencia, consorciu, fundación, universidá pública…), ámbitu, sector d'actividá, conseyera d'adscripción, direición, teléfonu, corréu, web, **persona de referencia** cuando la ficha oficial la noma (titular/responsable, presidente o conseyeru delegáu), estáu, URL de la fonte oficial y fecha de verificación. Cuando un datu nun consta na ficha, el programa dilo y enllaza a la fonte pa consultalu ellí.

## Versiones

| Plataforma | Teunoloxía | Cómo executalu |
|---|---|---|
| 🐧 **Linux** (tamién macOS/Windows) | **Java 17+** (Swing + consola, ensin dependencias esternes) | `java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` únicu autónomu na release) | Doble clic en `PaginasAmarillas-EmpresasPublicasMadrid.exe` |
| Consola .NET (pruebes y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --buscar "metro"` |

Dambes versiones comparten la mesma base de datos: [`data/empresas_publicas_madrid.csv`](../data/empresas_publicas_madrid.csv) (y la so versión JSON).

## Usu rápidu

Ventana gráfica (por defeutu, ensin argumentos): escribi una pallabra (`metro`, `agua`, `television` — **nun importa que pongas acentos**), filtra por tipu/ámbitu si quies, calca nuna empresa de la llista y vas ver la so ficha completa (teléfonu, corréu, persona de referencia, fonte oficial…). Puedes **esportar** los resultaos a CSV/JSON.

En consola:
```bash
java -jar paginas.jar --buscar "canal agua" --detalle   # toes les pallabres han coincidir
java -jar paginas.jar --persona "Jorge Rodrigo"         # busca solo ente persones de referencia
java -jar paginas.jar --listar --tipo "Fundación" --idioma ast
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                       # pruebes automátiques
java -jar paginas.jar --cli                             # consola interactiva: buscar <testu>, llistar, ayuda, salir
```
La consola .NET usa les mesmes opciones.

🌍 La interfaz ta en **español, inglés, euskera y asturianu (bable)** (`--idioma es|en|eu|ast` o'l selector de la ventana).

## Datos y cómo anovalos

Fonte principal: Portal de Tresparencia de la Comunidá de Madrid (fecha de verificación en cada fila). Entidaes municipales añedíes: EMT Madrid, Madrid Destino, EMVS Madrid, Mercamadrid, IFEMA Madrid, Consorciu Rexonal de Tresportes y Madrid Espacios y Congresos.

```bash
python3 tools/extraer_datos_oficiales.py   # rexenera la base de datos dende la fonte oficial
```
⚠️ Los cargos y teléfonu camuden: **verifica siempres el datu na fonte oficial enllazada** enantes d'un usu profesional o xurídicu. Les persones citaes son responsables públicos según la so ficha oficial na fecha indicada.

## Compilar dende'l códigu

```bash
cd java && mvn package
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadrid.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Pruebes y espeyu

Dambes versiones traen `--self-test` (carga, busca ensin acentos y multipallabra, por persona, filtros, esportación CSV/JSON, idiomes); Java tamién tien pruebes JUnit 5. Dambes se recompilen en CI con cada push.

El repositorio vive en GitHub y **espéyase automáticamente en GitLab en dambes direiciones**. Detalles en [`MIRROR.md`](MIRROR.md).

## Llicencia

Códigu baxo llicencia **MIT** ([LICENSE](../LICENSE)). Los datos vienen de portales oficiales de tresparencia y webs públiques de les entidaes; verifícalos ena fonte enllazada.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
