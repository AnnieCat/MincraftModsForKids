@echo off
REM %~dp0 is the folder this file lives in, drive included, so this works
REM no matter where it is launched from. Calling gradlew by its full path
REM avoids depending on cmd searching the current folder.
cd /d "%~dp0"

echo ====================================
echo   Building the Dyeable Animals mod
echo ====================================
echo.

call "%~dp0gradlew.bat" build
set BUILD_RESULT=%ERRORLEVEL%

echo.
if not "%BUILD_RESULT%"=="0" (
    echo Build FAILED. Scroll up to see the reason.
    echo Any mod file listed in build\libs is left over from an earlier build,
    echo so do not use it.
    echo.
    pause
    exit /b %BUILD_RESULT%
)

echo Build succeeded. Copy this file into your mods folder:
echo.
for %%f in ("%~dp0build\libs\*.jar") do echo    %%~ff
echo.
pause
