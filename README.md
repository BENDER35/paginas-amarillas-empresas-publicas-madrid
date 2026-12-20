# Páginas Amarillas de las Empresas Públicas de Madrid

> Buscador de **datos de contacto** (teléfono, correo, dirección, web) y **personas de referencia** (titular, presidente/a, consejero/a delegado/a) de las empresas y entidades públicas de Madrid.
>
> 🌐 GitHub: [BENDER35/paginas-amarillas-empresas-publicas-madrid](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid) ·
> 🦊 GitLab (espejo): [BENDER_5000/paginas-amarillas-empresas-publicas-madrid](https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid) ·
> 📦 Release con ZIP: [v1.0.0](https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid/releases/tag/v1.0.0)

📖 **Idiomas / Languages / Hizkuntzak / Idiomes:** [English](docs/README.en.md) · [Euskara](docs/README.eu.md) · [Asturianu (bable)](docs/README.ast.md)

🪜 **Guía didáctica:** [Español](docs/GUIA-DIDACTICA-es.md) · [English](docs/GUIA-DIDACTICA-en.md) · [Euskara](docs/GUIA-DIDACTICA-eu.md) · [Asturianu](docs/GUIA-DIDACTICA-ast.md) — pensada para aprender paso a paso, con ejemplos y ejercicios.

---

## ¿Qué es?

Una «páginas amarillas» de las **92 empresas y entidades públicas de Madrid** (Comunidad de Madrid y Ayuntamiento de Madrid) con datos obtenidos el **2026-12-11** del [Portal de Transparencia de la Comunidad de Madrid (Sector Público Autonómico, Ley de Presupuestos 2026)](https://www.comunidad.madrid/transparencia/organizacion-recursos/sector-publico-autonomico) y de las webs oficiales municipales.

Incluye, por entidad: nombre, tipo jurídico (sociedad mercantil pública, ente público/agencia, consorcio, fundación, universidad pública…), ámbito, sector de actividad, consejería de adscripción, dirección, teléfono, correo, web, **persona de referencia** cuando la ficha oficial la nombra (titular/responsable, presidente/a o consejero/a delegado/a), estado, URL de la fuente oficial y fecha de verificación. Cuando un dato no consta en la ficha, el programa lo indica y enlaza a la fuente para consultarlo allí.

## Versiones

| Plataforma | Tecnología | Cómo se ejecuta |
|---|---|---|
| 🐧 **Linux** (también macOS/Windows) | **Java 17+** (Swing + consola, sin dependencias externas) | `java -jar paginas-amarillas-empresas-publicas-madrid-1.0.0-jar-with-dependencies.jar` |
| 🪟 **Windows** | **.NET 10 / WinForms** (`.exe` único autónomo en la release) | Doble clic en `PaginasAmarillas-EmpresasPublicasMadrid.exe` |
| Consola .NET (pruebas y automatización) | .NET 10 | `dotnet run --project dotnet/PaginasAmarillas.Cli -- --buscar "metro"` |

Ambas interfaces son **idénticas en funciones** y comparten la misma base de datos: [`data/empresas_publicas_madrid.csv`](data/empresas_publicas_madrid.csv) (y su versión JSON).

## Uso rápido

### Ventana gráfica (por defecto, sin argumentos)
```bash
java -jar paginas.jar                                # Linux/Java: abre la ventana
./PaginasAmarillas-EmpresasPublicasMadrid.exe        # Windows/.NET: doble clic
```
Escribe una palabra (p. ej. `metro`, `agua`, `television` — **no importa que pongas acentos**), filtra por tipo/ámbito si quieres, pulsa una empresa de la lista y verás su ficha completa (teléfono, correo, persona de referencia, fuente oficial…). Puedes **exportar** los resultados a CSV/JSON.

### Consola
```bash
java -jar paginas.jar --buscar "canal agua" --detalle     # varias palabras = todas deben coincidir
java -jar paginas.jar --persona "Jorge Rodrigo"           # busca solo entre personas de referencia
java -jar paginas.jar --listar --tipo "Fundación" --idioma eu
java -jar paginas.jar --buscar metro --exportar resultados.csv
java -jar paginas.jar --self-test                         # pruebas automáticas
# Consola interactiva (comandos: buscar <texto>, listar, ayuda, salir):
java -jar paginas.jar --cli
```
En .NET los comandos son los mismos (`PaginasAmarillas.Cli --buscar "canal agua" --detalle`).

🌍 La interfaz está en **español, inglés, euskera y asturiano (bable)** (`--idioma es|en|eu|ast` o el selector de la ventana).

## Datos y cómo actualizarlos

- Fuente principal: Portal de Transparencia de la Comunidad de Madrid (fecha de verificación en cada fila).
- Entidades municipales añadidas: EMT Madrid, Madrid Destino, EMVS Madrid, Mercamadrid, IFEMA Madrid, Consorcio Regional de Transportes y Madrid Espacios y Congresos.
- Para regenerar la base desde la fuente oficial:
  ```bash
  python3 tools/extraer_datos_oficiales.py
  ```
- ⚠️ Los cargos y teléfonos cambian: **verifica siempre el dato en la web/fuente oficial enlazada** antes de un uso profesional o jurídico. Las personas citadas son responsables públicos según su ficha oficial a la fecha indicada.

## Compilar desde el código

```bash
# Java (Linux)
cd java && mvn package        # genera target/*-jar-with-dependencies.jar y ejecuta los tests JUnit

# .NET (Windows) — sin dependencias más allá del SDK de .NET 10
cd dotnet && dotnet build PaginasAmarillasEmpresasPublicasMadrid.slnx
dotnet publish PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true -p:PublishSingleFile=true
```

## Estructura del proyecto

```
├── data/                     # Base de datos (CSV + JSON, 92 entidades) — única fuente, compartida
├── java/                     # Versión Java/Linux (Swing + CLI, Maven)
├── dotnet/
│   ├── PaginasAmarillas.Core/    # Lógica común: modelo, buscador, CSV, idiomas, pruebas
│   ├── PaginasAmarillas.Windows/ # Ventana para Windows (WinForms)
│   └── PaginasAmarillas.Cli/     # Consola .NET (misma lógica; permite probar en cualquier SO)
├── tools/                    # Extractor de datos oficiales (Python, solo stdlib)
├── scripts/                  # Compilación de la release en ZIP
└── docs/                     # README y guía didáctica en es/en/eu/ast + espejo GitHub↔GitLab
```

## Pruebas

Ambas versiones incluyen `--self-test` (carga de datos, búsquedas con/sin acentos, multi-palabra, por persona, filtros, exportación CSV/JSON e idiomas). La versión Java además tiene tests JUnit 5 (`mvn test`). En GitHub Actions y GitLab CI se recompilan ambas versiones en cada push.

## Espejo GitHub ↔ GitLab

El repositorio vive en GitHub y se **espeja automáticamente en GitLab en ambas direcciones** (GitLab tira de GitHub y GitLab empuja a GitHub, con el job de CI de respaldo). Detalles y rotación de tokens en [`docs/MIRROR.md`](docs/MIRROR.md).

## Licencia y datos

Código bajo licencia **MIT** (ver [`LICENSE`](LICENSE)). Los datos proceden de portales oficiales de transparencia y webs públicas de las entidades; úsalos verificando la fuente enlazada en la ficha de cada empresa.

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`dotnet/PaginasAmarillas.Cli/PaginasAmarillas.Cli.csproj`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-empresas-publicas-madrid.cmd` / `windows/paginas-amarillas-empresas-publicas-madrid.ps1`, o el proyecto .NET: `dotnet/PaginasAmarillas.Cli/PaginasAmarillas.Cli.csproj`, `dotnet/PaginasAmarillas.Core/PaginasAmarillas.Core.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-empresas-publicas-madrid.ps1 --list` · `windows\paginas-amarillas-empresas-publicas-madrid.cmd` |
| Android (APK) | `android/paginas-amarillas-empresas-publicas-madrid.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-empresas-publicas-madrid.sh` | `bash termux/paginas-amarillas-empresas-publicas-madrid.sh --install` · `bash termux/paginas-amarillas-empresas-publicas-madrid.sh --list` · `bash termux/paginas-amarillas-empresas-publicas-madrid.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-empresas-publicas-madrid · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-empresas-publicas-madrid
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
