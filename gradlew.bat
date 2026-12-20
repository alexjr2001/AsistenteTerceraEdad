@echo off
REM Gradle Wrapper Script for Windows
REM This script will download Gradle automatically on first run

setlocal enabledelayedexpansion

set GRADLE_WRAPPER_JAR=%~dp0gradle\wrapper\gradle-wrapper.jar
set GRADLE_WRAPPER_PROPS=%~dp0gradle\wrapper\gradle-wrapper.properties

if not exist "%GRADLE_WRAPPER_JAR%" (
    echo Descargando Gradle wrapper...
    echo Espera, esto puede tomar un minuto...
)

REM Ejecutar gradle con los argumentos pasados
java -cp "%GRADLE_WRAPPER_JAR%" org.gradle.wrapper.GradleWrapperMain %*

endlocal
