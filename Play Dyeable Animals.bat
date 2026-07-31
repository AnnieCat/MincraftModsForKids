@echo off
REM %~dp0 is the folder this file lives in, drive included, so this works
REM no matter where it is launched from. Calling gradlew by its full path
REM avoids depending on cmd searching the current folder.
cd /d "%~dp0"

echo ============================================
echo   Starting Minecraft with Dyeable Animals
echo ============================================
echo.
echo This opens a test copy of Minecraft with the mod already loaded.
echo The first launch takes a few minutes. Later ones are much quicker.
echo.

call "%~dp0gradlew.bat" runClient
set RUN_RESULT=%ERRORLEVEL%

echo.
if not "%RUN_RESULT%"=="0" (
    echo Minecraft exited with an error. Scroll up to see what happened.
) else (
    echo Minecraft has closed.
)
pause
