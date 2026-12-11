# Registro de cambios

## [1.0.0] - 2026-12-11

Primera versión pública.

- Base de datos de **92 empresas y entidades públicas de Madrid** (Comunidad de Madrid y Ayuntamiento de Madrid) extraída del Portal de Transparencia (Sector Público Autonómico, Ley de Presupuestos 2026), verificada el 2026-12-11, con teléfono, correo, dirección, web, consejería y persona de referencia cuando la ficha oficial la publica.
- **Versión Java/Linux** (Swing + consola, Maven, Java 17+, sin dependencias externas en tiempo de ejecución) con tests JUnit 5 y `--self-test`.
- **Versión Windows .NET** (WinForms, núcleo compartido en `PaginasAmarillas.Core`, CLI .NET con `--self-test`) y publicación autocontenida para `win-x64`.
- Interfaz en **español, inglés, euskera y asturiano (bable)** en ambas versiones.
- Búsqueda insensible a acentos/mayúsculas, multi-palabra, por persona de referencia, filtros por tipo/ámbito y exportación CSV/JSON.
- README y guía didáctica en los cuatro idiomas.
- Espejo automático y bidireccional GitHub ↔ GitLab (ver `docs/MIRROR.md`).
- Release con ZIP que contiene ejecutables de ambas plataformas, código fuente, datos y documentación.
