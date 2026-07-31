@echo off
REM Copy this file into the Forge server folder on the hosting PC, next to run.bat.
REM %~dp0 is the folder this file lives in, drive included.
cd /d "%~dp0"

echo ==================================
echo   Cute Dyeable Mobs - server
echo ==================================
echo.

REM --- Check Java is installed and reachable ---
java -version >nul 2>&1
if errorlevel 1 (
    echo Java was not found.
    echo.
    echo The server needs a real Java install. The one inside the Minecraft
    echo launcher does not count. Install Java 17 from:
    echo     https://adoptium.net/temurin/releases/?version=17
    echo.
    pause
    exit /b 1
)

REM --- Check the Forge installer has been run ---
if not exist "run.bat" (
    echo This folder has not had the Forge server installed into it yet.
    echo.
    echo Open a Command Prompt here and run:
    echo     java -jar forge-1.20.1-47.4.10-installer.jar --installServer
    echo.
    echo See SERVER-SETUP.md, step 3.
    echo.
    pause
    exit /b 1
)

REM --- Warn if the mod is missing, but let the server start anyway ---
if not exist "mods\*.jar" (
    echo WARNING: no mod found in the mods folder.
    echo The server will run, but it will be plain Minecraft with no cute mobs.
    echo Put dyeableanimals-0.3.0.jar into the mods folder to fix this.
    echo.
)

echo Starting. This takes a minute or two the first time.
echo When you see "Done", the kids can connect.
echo Type  stop  and press Enter to shut down safely.
echo.

call "%~dp0run.bat"
set SERVER_RESULT=%ERRORLEVEL%

echo.
if not "%SERVER_RESULT%"=="0" (
    echo The server stopped with an error. Scroll up to see what happened.
) else (
    echo The server has stopped.
)
pause
