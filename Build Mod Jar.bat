@echo off
REM %~dp0 is the folder this file lives in, drive included, so this works
REM no matter where it is launched from. Calling gradlew by its full path
REM avoids depending on cmd searching the current folder.
cd /d "%~dp0"

REM Minecraft 26.1 needs Java 25, which lives in the toolchain folder next to this
REM project. Setting it here means the system JAVA_HOME can stay on whatever it was.
set "JAVA_HOME=D:\MinecraftMods\toolchain\jdk-25.0.4+7"
if not exist "%JAVA_HOME%\bin\java.exe" (
    echo Java 25 was not found at:
    echo     %JAVA_HOME%
    echo.
    echo Download the Temurin JDK 25 zip from adoptium.net and extract it there,
    echo then update this path if the folder name differs.
    echo.
    pause
    exit /b 1
)

echo ====================================
echo   Building Cute Dyeable Mobs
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
