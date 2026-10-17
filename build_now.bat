@echo off
title Clutch Build

:: Try common Java 21 locations
set JAVA21=
if exist "C:\Program Files\Eclipse Adoptium\jdk-21.0.5.11-hotspot\bin\java.exe" set JAVA21=C:\Program Files\Eclipse Adoptium\jdk-21.0.5.11-hotspot
if exist "C:\Program Files\Microsoft\jdk-21.0.5.11-hotspot\bin\java.exe" set JAVA21=C:\Program Files\Microsoft\jdk-21.0.5.11-hotspot
if exist "C:\Program Files\Java\jdk-21\bin\java.exe" set JAVA21=C:\Program Files\Java\jdk-21
if exist "C:\Program Files\Java\jdk-21.0.5\bin\java.exe" set JAVA21=C:\Program Files\Java\jdk-21.0.5

:: Try Minecraft bundled JRE (Java 21 runtime shipped with MC 1.21+)
for /d %%i in ("%APPDATA%\.minecraft\runtime\java-runtime-delta\windows-x64\java-runtime-delta") do (
   if exist "%%i\bin\java.exe" set JAVA21=%%i
)
for /d %%i in ("%APPDATA%\.minecraft\runtime\java-runtime-gamma\windows-x64\java-runtime-gamma") do (
   if exist "%%i\bin\java.exe" set JAVA21=%%i
)

if "%JAVA21%"=="" (
   echo Could not find Java 21 automatically.
   echo Please install Java 21 from: https://adoptium.net/
   echo Or set JAVA_HOME manually and run: gradlew build
   pause
   exit /b 1
)

echo Using Java 21: %JAVA21%
set JAVA_HOME=%JAVA21%
set PATH=%JAVA21%\bin;%PATH%

cd /d "%~dp0"
call gradlew.bat build --no-daemon

if %ERRORLEVEL% EQU 0 (
   echo.
   echo BUILD SUCCESS! Jar is in build\libs\
   echo Copy to your mods folder to test.
) else (
   echo.
   echo BUILD FAILED - check errors above
)
pause
