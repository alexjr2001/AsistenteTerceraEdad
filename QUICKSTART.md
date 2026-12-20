# 🚀 GUÍA DE INICIO RÁPIDO - Hito 1

**Objetivo:** Compilar y ejecutar el botón flotante "Ayúdame"

## ⚡ 3 Pasos para Comenzar

### Paso 1️⃣: Verificar Requisitos

Abre PowerShell y verifica:

```powershell
# 1. Java
java -version

# 2. Android SDK
$env:ANDROID_HOME

# 3. Android Debug Bridge
adb --version
```

**Si Java no está instalado:**
- Descarga JDK 11+ desde: https://www.oracle.com/java/technologies/downloads/
- Instala y luego reinicia PowerShell

**Si ANDROID_HOME no está configurado:**
```powershell
# El proyecto lo asume en:
# C:\Users\alexs\AppData\Local\Android\Sdk

# Si está en otro lugar, ejecuta:
[Environment]::SetEnvironmentVariable("ANDROID_HOME", "TU_RUTA", "User")
```

---

### Paso 2️⃣: Compilar el Proyecto

En PowerShell, navega al proyecto:

```powershell
cd C:\Users\alexs\Documents\AJR\FDW\Asistente

# Primera compilación (descargará dependencias)
.\gradlew build

# Espera 2-5 minutos. Cuando termines, verás:
# "BUILD SUCCESSFUL"
```

**Si la compilación falla:**
```powershell
# Modo verbose para ver errores
.\gradlew build --info

# Limpiar caché
.\gradlew clean build
```

---

### Paso 3️⃣: Ejecutar en Emulador o Dispositivo

#### **Opción A: En Emulador (Recomendado para comenzar)**

```powershell
# 1. Crear emulador (solo la primera vez)
avdmanager create avd -n "test-device" -k "system-images;android-34;google_apis;x86_64" -d "Nexus 5"

# 2. Iniciar emulador (en otra terminal)
emulator -avd test-device

# 3. Espera a que inicie (2-3 minutos), luego instala la app
.\gradlew installDebug

# 4. Inicia la app
adb shell am start -n com.asistente/.MainActivity
```

#### **Opción B: En Dispositivo Físico**

1. Activa USB Debugging:
   - Ve a Configuración → Acerca del teléfono
   - Toca "Número de compilación" 7 veces
   - Ve a Configuración → Opciones de desarrollador
   - Activa "Depuración por USB"

2. Conecta por USB y ejecuta:
```powershell
adb devices                # Verifica que tu dispositivo aparezca
.\gradlew installDebug     # Instala la app
adb shell am start -n com.asistente/.MainActivity  # Abre la app
```

---

## ✅ Validar que Funciona

Cuando la app abra, verás:

1. **Pantalla principal** con 3 elementos:
   - Título: "Asistente Digital"
   - Botón rojo: "Solicitar Permisos de Overlay"
   - Botón azul: "Activar Ayúdame" (deshabilitado)

2. **Solicitar permisos:**
   - Toca el botón rojo
   - Se abrirá Settings
   - Busca "Asistente Digital"
   - Activa "Permitir mostrar sobre otras aplicaciones"
   - Vuelve a la app

3. **Activar overlay:**
   - Ahora el botón azul estará habilitado
   - Toca "Activar Ayúdame"
   - Verás: "Estado: Overlay activado ✓"

4. **Ver el botón flotante:**
   - Abre otra app (Chrome, WhatsApp, etc.)
   - Deberías ver un **botón azul circular** en la esquina superior izquierda
   - Ese es nuestro botón "Ayúdame"

5. **Desactivar:**
   - Vuelve a la app Asistente Digital
   - Toca "Desactivar Ayúdame"
   - El botón flotante desaparece

---

## 🐛 Problemas Comunes

### "BUILD FAILED"
```powershell
# Limpiar y reintentar
.\gradlew clean
.\gradlew build --info  # Ver errores detallados
```

### "No devices attached"
```powershell
adb kill-server
adb start-server
adb devices
```

### "El overlay no aparece"
1. Verifica que diste permisos (Settings → Apps → Asistente Digital → Permisos especiales)
2. Revisa logs: `adb logcat -s "asistente"`
3. Reinicia la app

### "Cannot find symbol: 'R'"
El archivo R.java se genera automáticamente. Reinicia la compilación:
```powershell
.\gradlew clean build
```

---

## 📚 Siguiente: Hito 2

Una vez que el botón flotante funcione:

1. Extenderemos OverlayService para dibujar formas
2. Crearemos CustomDrawableView para círculos y flechas
3. Permitiremos detectar movimiento del dedo

Ver [docs/ARCHITECTURE.md](./docs/ARCHITECTURE.md) para detalles técnicos.

---

## 🔗 Referencia Rápida de Comandos

```powershell
# Compilar
.\gradlew build

# Instalar en emulador/dispositivo
.\gradlew installDebug

# Ver logs
adb logcat -s "asistente"

# Reiniciar ADB
adb kill-server
adb start-server

# Ver dispositivos conectados
adb devices

# Desinstalar la app
adb uninstall com.asistente

# Limpiar caché de Gradle
.\gradlew clean

# Ver ayuda de Gradle
.\gradlew tasks
```

---

## ❓ ¿Preguntas?

Revisa la documentación:
- **ARCHITECTURE.md:** Cómo funcionan los componentes
- **DEVELOPMENT.md:** Guía técnica completa
- **PERMISSIONS.md:** Privacidad y permisos

**Hecho con ❤️ para personas mayores.** 🧓👵
