# 🗺️ MAPA DE REFERENCIA RÁPIDA

## 🚀 INICIO (2 minutos)

```powershell
# Ir al proyecto
cd C:\Users\alexs\Documents\AJR\FDW\Asistente

# Compilar (5-10 minutos la primera vez)
.\gradlew build

# Instalar
.\gradlew installDebug

# Abrir
adb shell am start -n com.asistente/.MainActivity
```

---

## 📚 DOCUMENTACIÓN POR NECESIDAD

### "Acabo de clonar/descargar el proyecto"
→ Lee [**QUICKSTART.md**](./QUICKSTART.md) (5-10 minutos)

### "¿Cómo funciona la app internamente?"
→ Lee [**docs/ARCHITECTURE.md**](./docs/ARCHITECTURE.md)

### "¿Cuál es el flujo de inicio?"
→ Lee [**docs/FLOWS.md**](./docs/FLOWS.md)

### "¿Cómo compilo exactamente?"
→ Lee [**docs/DEVELOPMENT.md**](./docs/DEVELOPMENT.md)

### "¿Qué permisos necesita? ¿Es segura?"
→ Lee [**docs/PERMISSIONS.md**](./docs/PERMISSIONS.md)

### "Resumen ejecutivo/presentación"
→ Lee [**EXECUTIVE_SUMMARY.md**](./EXECUTIVE_SUMMARY.md)

### "¿Qué validar después de compilar?"
→ Usa [**VALIDATION_CHECKLIST.md**](./VALIDATION_CHECKLIST.md)

---

## 🔍 ARCHIVOS CLAVE

### Código (3 archivos Kotlin)

**[MainActivity.kt](./app/src/main/java/com/asistente/MainActivity.kt)**
- Interfaz principal
- Gestiona permisos
- Inicia/detiene servicio

**[OverlayService.kt](./app/src/main/java/com/asistente/OverlayService.kt)**
- El botón flotante
- Corre en background
- Usa WindowManager

**[PermissionManager.kt](./app/src/main/java/com/asistente/PermissionManager.kt)**
- Verifica permisos
- Solicita si es necesario
- Abre Settings

### Configuración Android

**[AndroidManifest.xml](./app/src/main/AndroidManifest.xml)**
- Permisos requeridos
- Componentes (actividad, servicio)

**[activity_main.xml](./app/src/main/res/layout/activity_main.xml)**
- Layout de la interfaz
- Botones y textos

### Build System

**[build.gradle](./build.gradle)** (raíz)
- Versiones de plugins

**[app/build.gradle](./app/build.gradle)**
- Dependencias
- Configuración de compilación

**[settings.gradle](./settings.gradle)**
- Módulos del proyecto

---

## 🛠️ COMANDOS COMUNES

```powershell
# Compilación
.\gradlew build              # Compilar todo
.\gradlew clean              # Limpiar caché
.\gradlew build --info       # Verbose (si falla)

# Instalación
.\gradlew installDebug       # Instalar APK debug
adb uninstall com.asistente  # Desinstalar

# Testing
adb devices                  # Listar dispositivos
adb logcat -s "asistente"    # Ver logs
adb shell am start -n com.asistente/.MainActivity  # Abrir app

# Emulador
emulator -avd test-device    # Iniciar emulador
adb kill-server              # Reiniciar ADB
```

---

## 🐛 PROBLEMAS RÁPIDOS

| Problema | Solución |
|----------|----------|
| **BUILD FAILED** | `.\gradlew clean build` |
| **No devices attached** | `adb kill-server && adb start-server && adb devices` |
| **Could not find SDK** | Verifica `local.properties` |
| **Java not found** | Instala JDK 11+ |
| **Overlay no aparece** | Settings → Apps → Asistente → Permisos especiales |

---

## 📊 ESTRUCTURA VISUAL

```
Asistente/
├─ QUICKSTART.md .................... 👈 COMIENZA AQUÍ
├─ README.md ........................ Intro
├─ EXECUTIVE_SUMMARY.md ............ Resumen
├─ VALIDATION_CHECKLIST.md ......... Validación
│
├─ build.gradle ..................... Config Gradle
├─ settings.gradle .................. Módulos
├─ gradlew.bat ...................... Script
├─ local.properties ................. Rutas
│
├─ app/src/main/
│  ├─ AndroidManifest.xml ........... Config Android
│  ├─ java/com/asistente/
│  │  ├─ MainActivity.kt ............ UI
│  │  ├─ OverlayService.kt ......... Botón flotante
│  │  └─ PermissionManager.kt ...... Permisos
│  └─ res/
│     ├─ layout/activity_main.xml .. Interfaz
│     └─ values/
│        ├─ strings.xml ............ Textos
│        └─ styles.xml ............. Estilos
│
└─ docs/
   ├─ ARCHITECTURE.md .............. Componentes
   ├─ FLOWS.md ..................... Diagramas
   ├─ DEVELOPMENT.md ............... Compilación
   └─ PERMISSIONS.md ............... Privacidad
```

---

## 🎯 FLUJO TÍPICO DE USO

```
1. Lees QUICKSTART.md
2. Ejecutas: .\gradlew build
3. Ejecutas: .\gradlew installDebug
4. Abres: adb shell am start -n com.asistente/.MainActivity
5. Solicitas permisos desde la app
6. Activas "Ayúdame"
7. ✓ Ves botón flotante sobre otras apps
```

---

## 📱 VERSIÓN INSTALADA

**Versión:** 0.1.0-alpha (Hito 1)
**Package:** com.asistente
**Min SDK:** Android 8.0 (API 26)
**Target SDK:** Android 14 (API 34)

---

## 🔐 PRIVACIDAD

✅ No captura pantalla sin consentimiento
✅ No controla automáticamente el teléfono
✅ Overlay siempre visible
✅ Fácil de desactivar

---

## 📞 SOPORTE RÁPIDO

**Compilación:** docs/DEVELOPMENT.md → Troubleshooting
**Componentes:** docs/ARCHITECTURE.md → Explicación
**Privacidad:** docs/PERMISSIONS.md → Detalles
**Validación:** VALIDATION_CHECKLIST.md → Paso a paso

---

## 🔗 ENLACES DIRECTOS

- **Kotlin Code:** `app/src/main/java/com/asistente/`
- **Resources:** `app/src/main/res/`
- **Config:** `app/src/main/AndroidManifest.xml`
- **Build:** `app/build.gradle`

---

## 💡 TIPS

1. **Primera compilación es lenta:** Descarga dependencias (normal)
2. **Logs útiles:** `adb logcat -s "asistente"`
3. **Limpiar caché:** `.\gradlew clean` antes de compilar
4. **Emulador lento?** Usa dispositivo físico
5. **Permisos no funcionan?** Reinicia la app

---

## 🚀 PRÓXIMO HITO

**Hito 2:** Círculo + Flecha Visual

Archivo nuevo: `CustomDrawableView.kt`
Ubicación: `app/src/main/java/com/asistente/`

---

**🎉 ¡Proyecto listo para comenzar!**

