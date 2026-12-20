# Instrucciones para descargar Gradle Wrapper JAR

La primera vez que ejecutes `gradlew build`, se descargará automáticamente:
1. gradle-wrapper.jar
2. Gradle 8.5

Este proceso es normal y sucede una sola vez.

Si prefieres descargar manualmente:
1. Ve a https://gradle.org/releases/
2. Descarga gradle-8.5-all.zip
3. Extrae en %GRADLE_USER_HOME%\wrapper\dists\

Alternativamente, ejecuta en PowerShell:
```powershell
cd C:\Users\alexs\Documents\AJR\FDW\Asistente
Invoke-WebRequest -Uri "https://services.gradle.org/distributions/gradle-8.5-bin.zip" -OutFile "gradle-8.5.zip"
Expand-Archive gradle-8.5.zip -DestinationPath .
.\gradle-8.5\bin\gradle.bat --version
```
