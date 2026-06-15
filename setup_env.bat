@echo off
set JAVA_HOME=%USERPROFILE%\jdk8\jdk8u492-b09
set PATH=%JAVA_HOME%\bin;%USERPROFILE%\apache-maven\apache-maven-3.9.6\bin;%PATH%
echo ========================================
echo   FengBujueMod Build + Deploy
echo ========================================
cd /d "%~dp0"
echo.
echo [1/2] mvn package...
call mvn clean package -DskipTests
if %ERRORLEVEL% NEQ 0 (
    echo BUILD FAILED!
    pause
    exit /b 1
)
echo.
echo [2/2] Deploying to mods folder...
copy /Y "target\FengBujueMod.jar" "C:\Steam\steamapps\common\SlayTheSpire\mods\FengBujueMod.jar"
if %ERRORLEVEL% EQU 0 (
    echo Done! Mod deployed successfully.
) else (
    echo Copy failed - check Steam path.
)
pause