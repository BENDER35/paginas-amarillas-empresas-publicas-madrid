# Windows — Páginas Amarillas de las Empresas Públicas de Madrid

Versión Windows de este repo.

- Proyecto .NET (Windows): `dotnet/PaginasAmarillas.Cli/PaginasAmarillas.Cli.csproj`, `dotnet/PaginasAmarillas.Core/PaginasAmarillas.Core.csproj`, `dotnet/PaginasAmarillas.Windows/PaginasAmarillas.Windows.csproj`

Uso:

```powershell
 powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-empresas-publicas-madrid.ps1 --list
 windows\paginas-amarillas-empresas-publicas-madrid.cmd
```

El lanzador detecta .exe publicado, proyecto .NET, lanzador PowerShell/CMD de la raíz, Python, Java o shell vía WSL (ver PLATAFORMAS.md).
