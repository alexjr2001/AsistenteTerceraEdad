# Asistente Digital - Guía de Compilación y Testing

## Requisitos Previos

Asegúrate de tener instalado:

```powershell
# 1. JDK 11+ (Kotlin requiere mínimo JDK 11)
java -version

# 2. Android SDK
# Descargar desde: https://developer.android.com/studio/command-line-tools
# Extraer en: C:\Users\alexs\AppData\Local\Android\Sdk (o similar)

# 3. Gradle (el proyecto usa gradle wrapper, se descarga automáticamente)
# O instala globalmente: https://gradle.org/install/
```

## Variables de Entorno (Windows)

Abre PowerShell como administrador:

```powershell
# 1. Establecer ANDROID_HOME
[Environment]::SetEnvironmentVariable("ANDROID_HOME", "C:\Users\alexs\AppData\Local\Android\Sdk", "User")

# 2. Agregar a PATH
$currentPath = [Environment]::GetEnvironmentVariable("Path", "User")
$newPath = "$currentPath;$env:ANDROID_HOME\tools;$env:ANDROID_HOME\tools\bin;$env:ANDROID_HOME\platform-tools"
[Environment]::SetEnvironmentVariable("Path", $newPath, "User")

# 3. Verificar
$env:ANDROID_HOME
```

## Compilar el Proyecto

```powershell
cd C:\Users\alexs\Documents\AJR\FDW\Asistente

# 1. Limpiar (opcional)
.\gradlew clean

# 2. Compilar
.\gradlew build

# 3. Ver si hay errores
.\gradlew build --info  # Modo verbose si falla
```

## Instalar en Emulador o Dispositivo

```powershell
# 1. Listar dispositivos conectados
adb devices

# 2. Compilar e instalar (debug)
.\gradlew installDebug

# 3. Iniciar la app
adb shell am start -n com.asistente/.MainActivity

# 4. Ver logs
adb logcat -s "asistente"
```

## Crear un Emulador (Opcional pero Recomendado)

```powershell
# 1. Listar imágenes de sistema disponibles
sdkmanager --list

# 2. Descargar una imagen (ejemplo: Android 14)
sdkmanager "system-images;android-34;google_apis;x86_64"

# 3. Crear AVD
avdmanager create avd -n "test-device" -k "system-images;android-34;google_apis;x86_64" -d "Nexus 5"

# 4. Iniciar emulador
emulator -avd test-device

# 5. Esperar a que inicie (2-3 minutos) y ejecutar
adb devices
.\gradlew installDebug
adb shell am start -n com.asistente/.MainActivity
```

## Troubleshooting

### Error: "Could not find SDK location"
```powershell
# Crear archivo local.properties
"sdk.dir=C:\\Users\\alexs\\AppData\\Local\\Android\\Sdk" | Out-File -FilePath "local.properties"
```

### Error: "No connected devices"
```powershell
# Verificar conexión USB
adb devices

# Reiniciar ADB
adb kill-server
adb start-server
adb devices
```

### Error: "Permission denied" en Linux/Mac
```bash
chmod +x ./gradlew
```

### El overlay no aparece
1. Verificar que has otorgado permisos en Settings → Apps → Asistente → Permisos especiales
2. Revisar logs: `adb logcat -s "asistente"`
3. Asegúrate que Android API 26+

## Testing Manual

### Hito 1: Botón Flotante

**Pasos:**
1. Abre la app "Asistente Digital"
2. Verás un botón "Solicitar Permisos de Overlay"
3. Tócalo → Te lleva a Settings
4. Busca "Asistente Digital" y activa "Permitir mostrar sobre otras aplicaciones"
5. Vuelve a la app
6. Toca "Activar Ayúdame"
7. Abre otra app (ej: Chrome, WhatsApp)
8. Deberías ver un botón azul flotante en la esquina superior izquierda
9. Toca el botón "Desactivar Ayúdame" en la app para ocultar el overlay

**Resultado esperado:**
✓ El botón aparece sobre cualquier aplicación
✓ El botón no interfiere con clicks normales
✓ Puedes desactivar desde la app principal

## Próximas Fases

Cuando completemos Hito 1 exitosamente, procederemos a:
- **Hito 2:** Dibujar círculo y flecha sobre elementos
- **Hito 3:** Detectar interacción del usuario
- **Hito 4:** Capturar pantalla e integrar IA
