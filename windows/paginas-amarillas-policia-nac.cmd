@echo off
rem Lanzador Windows para paginas amarillas policia nac (delega en el .ps1 de esta carpeta)
setlocal
powershell -ExecutionPolicy Bypass -File "%~dp0paginas-amarillas-policia-nac.ps1" %*
exit /b %ERRORLEVEL%
