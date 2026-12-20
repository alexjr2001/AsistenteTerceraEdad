# 📋 INFORMACIÓN DEL PROYECTO

## Detalles del Proyecto

**Nombre:** Asistente Digital para Personas Mayores
**Descripción:** Aplicación Android que ayuda a personas mayores a usar smartphones de forma autónoma y segura
**Versión:** 0.1.0-alpha
**Hito:** 1 de 6

---

## Información de Compilación

### Versiones de Herramientas

```
Kotlin:         1.9.0
Gradle:         8.5
Java:           11+ (requerido)
Android API:    26-34 (min-target)
Android SDK:    Latest tools
```

### Dependencias

```gradle
// Android Core
androidx.core:core-ktx:1.12.0
androidx.appcompat:appcompat:1.6.1
com.google.android.material:material:1.10.0
androidx.constraintlayout:constraintlayout:2.1.4

// Testing
junit:junit:4.13.2
androidx.test.ext:junit:1.1.5
androidx.test.espresso:espresso-core:3.5.1
```

### Requisitos Mínimos

- **JDK:** 11 o superior
- **Android SDK:** API 26+ (Android 8.0)
- **RAM:** 2GB+ para desarrollo
- **Espacio:** 50MB mínimo para aplicación
- **Storage:** 500MB para herramientas de desarrollo

---

## Información del Proyecto

### Estructura

```
Asistente/
├── app/                               (Módulo principal)
│   ├── src/main/
│   │   ├── AndroidManifest.xml       (1,500 bytes)
│   │   ├── java/com/asistente/
│   │   │   ├── MainActivity.kt        (~100 líneas)
│   │   │   ├── OverlayService.kt      (~80 líneas)
│   │   │   └── PermissionManager.kt   (~60 líneas)
│   │   └── res/
│   │       ├── layout/
│   │       │   └── activity_main.xml  (~40 líneas)
│   │       ├── values/
│   │       │   ├── strings.xml
│   │       │   └── styles.xml
│   │       └── xml/
│   │           ├── backup_rules.xml
│   │           └── data_extraction_rules.xml
│   ├── build.gradle                  (~50 líneas)
│   └── proguard-rules.pro            (~10 líneas)
│
├── gradle/wrapper/                   (Gradle wrapper)
│   └── gradle-wrapper.properties
│
├── Documentación/                    (8 archivos)
│   ├── README.md
│   ├── QUICKSTART.md
│   ├── EXECUTIVE_SUMMARY.md
│   ├── QUICK_REFERENCE.md
│   ├── VALIDATION_CHECKLIST.md
│   └── docs/
│       ├── ARCHITECTURE.md
│       ├── FLOWS.md
│       ├── DEVELOPMENT.md
│       └── PERMISSIONS.md
│
└── Configuración/
    ├── build.gradle
    ├── settings.gradle
    ├── gradlew.bat
    └── local.properties
```

### Estadísticas de Código

```
Archivos Kotlin:          3
Líneas de Kotlin:         ~240
Archivos XML:             7
Líneas XML:               ~150
Archivos Markdown:        9
Total de archivos:        ~25
```

---

## Capacidades del Hito 1

### Implementado

✅ Botón flotante sobre cualquier aplicación
✅ Gestión de permisos SYSTEM_ALERT_WINDOW
✅ Interfaz de usuario accesible
✅ Servicio en background
✅ Control de inicio/parada
✅ Verificación de permisos en runtime

### No Implementado (Próximos Hitos)

❌ Dibujo de formas (círculo, flecha)
❌ Detección de interacción del usuario
❌ Captura de pantalla
❌ Integración IA (OpenAI)
❌ Análisis de fraude
❌ Grabación de audio

---

## Permisos Declarados

```xml
<uses-permission android:name="android.permission.SYSTEM_ALERT_WINDOW" />
```

### Otros Permisos (Futuro)

```xml
<!-- Para captura de pantalla en Hito 4 -->
<uses-permission android:name="android.permission.CAPTURE_AUDIO_OUTPUT" />

<!-- Para accesibilidad en Hito 4+ -->
<uses-permission android:name="android.permission.BIND_ACCESSIBILITY_SERVICE" />
```

---

## Configuración de Compilación

### App Package

```gradle
applicationId = "com.asistente"
versionCode = 1
versionName = "0.1.0-alpha"
minSdk = 26
targetSdk = 34
compileSdk = 34
```

### Opciones de Compilación

```gradle
compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

kotlinOptions {
    jvmTarget = "11"
}
```

---

## Configuración de Producción (Futuro)

Para publicar en Google Play Store:

1. Firmar APK con certificado
2. Configurar variantes de compilación (debug/release)
3. Ofuscación con ProGuard (incluida: `proguard-rules.pro`)
4. Testing en múltiples dispositivos
5. Cumplir políticas de Play Store

**Nota:** Hito 1 es solo para desarrollo local.

---

## Requisitos de Sistema Operativo

### Windows

- Windows 10 o superior
- PowerShell o CMD
- Rutas con espacios: requieren comillas
- Path variables configurables

### macOS

- macOS 10.15 o superior
- Terminal o iTerm2
- Gradle wrapper descargable

### Linux

- Ubuntu 18.04 o superior
- Bash/Zsh
- OpenJDK 11

---

## Notas de Compatibilidad

### Android

| Versión | Compatibilidad | Notas |
|---------|----------------|-------|
| 8.0 (API 26) | ✅ Soportada | Versión mínima |
| 11.0 (API 30) | ✅ Soportada | Cambios en background |
| 12.0 (API 31) | ✅ Soportada | Cambios en aproximacy |
| 13.0 (API 33) | ✅ Soportada | Per-app language |
| 14.0 (API 34) | ✅ Soportada | Versión objetivo |

### Kotlin

```
Kotlin 1.9.0 → Compatible con Gradle 8.5
Android Gradle Plugin 8.1.0 → Compatible con Kotlin 1.9
```

---

## Problemas Conocidos

### Ninguno en Hito 1 ✅

Proyecto nuevo sin historial de issues.

---

## Mejora Continua

### Hito 2 (Próximo)

- [ ] Crear `CustomDrawableView.kt`
- [ ] Implementar dibujo de círculo
- [ ] Implementar dibujo de flecha
- [ ] Detectar posición de dedo
- [ ] Mover overlay dinámicamente

### Hito 3

- [ ] Detectar interacción del usuario
- [ ] Validar si se completó la acción
- [ ] Dar feedback visual

### Hito 4

- [ ] Integrar MediaProjection
- [ ] Capturar pantalla con consentimiento
- [ ] Enviar a servidor

### Hito 5

- [ ] Integrar OpenAI API
- [ ] Análisis visual multimodal
- [ ] Generación de instrucciones

### Hito 6

- [ ] Análisis de mensajes
- [ ] Detección de fraude
- [ ] Sistema de alertas

---

## Contribuidores

**Creado por:** Copilot
**Fecha de creación:** 2026-12-19
**Para:** Personas mayores de 55+ años

---

## Licencia

MIT License - Libre para usar, modificar y distribuir

---

## Recursos Externos

### Documentación Oficial

- [Android Developers](https://developer.android.com/)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Gradle Documentation](https://docs.gradle.org/)
- [Android API Reference](https://developer.android.com/reference)

### Tutoriales Recomendados

- Android Overlay Permission
- Kotlin Coroutines
- Material Design Guidelines
- Android Services

---

## Notas Técnicas

### WindowManager Flags Utilizados

```kotlin
TYPE_APPLICATION_OVERLAY  // Overlay sobre apps (Android 8+)
FLAG_NOT_FOCUSABLE        // No captura eventos de toque
FLAG_NOT_TOUCHABLE        // No interfiere con navegación
FLAG_LAYOUT_NO_LIMITS     // Puede estar parcialmente fuera de pantalla
```

### Próximos Cambios para Hito 2

```kotlin
FLAG_TOUCHABLE            // Permitirá detección de toques
// Reemplazará FLAG_NOT_TOUCHABLE
```

---

## Checklist de Publicación (Futuro)

Antes de subir a Google Play:

- [ ] Cambiar versionCode a 1 (si es primera versión)
- [ ] Configurar buildTypes.release
- [ ] Firmar APK con keystore
- [ ] Testear en 5+ dispositivos
- [ ] Incluir screenshots en Play Store
- [ ] Escribir descripción clara
- [ ] Especificar permisos requeridos
- [ ] Incluir política de privacidad

---

## Versión Final: Hito 1

**Estado:** ✅ COMPLETADO
**Fecha:** 2026-12-19
**Próximo:** Hito 2 (Círculo + Flecha)

