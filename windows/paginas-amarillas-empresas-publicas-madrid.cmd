@echo off
rem Lanzador Windows para Páginas Amarillas de las Empresas Públicas de Madrid (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-empresas-publicas-madrid.ps1" %*
exit /b %ERRORLEVEL%
