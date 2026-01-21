@echo off

echo Compiling mod...
call mvn clean package

setlocal

:: 1. Buscar el archivo .jar en la carpeta target
:: /B devuelve solo el nombre, /A-D excluye carpetas
set "ORIGEN_CARPETA=target"
for /f "delims=" %%i in ('dir /b /a-d "%ORIGEN_CARPETA%\*.jar"') do (
    set "JAR_NAME=%%i"
)

:: 2. Configuración de rutas usando la variable detectada
set "ORIGEN=%ORIGEN_CARPETA%\%JAR_NAME%"
set "DESTINO_CARPETA=D:\server\Servidor-hytale\Server\mods"
set "DESTINO_ARCHIVO=%DESTINO_CARPETA%\%JAR_NAME%"

echo Moving the compiled jar to server...

:: Verify compiled jar existence
if not exist "%ORIGEN%" (
    echo [ERROR] cant find compiled jar in %ORIGEN%
    pause
    exit /b 1
)

:: move to server mod folder and overwrite
move /Y "%ORIGEN%" "%DESTINO_ARCHIVO%"

if %ERRORLEVEL% EQU 0 (
    echo [OK] moved mod to server mod folder: %DESTINO_CARPETA%
) else (
    echo [ERROR] Something goes wrong
)

pause