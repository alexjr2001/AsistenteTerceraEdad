# Asistente Digital - Documentación de Arquitectura

## 1. Componentes Principales

### MainActivity.kt
**Responsabilidad:** Interfaz principal de la aplicación

- Verifica permisos necesarios al iniciar
- Proporciona UI para controlar el overlay
- Gestiona inicio/parada del servicio OverlayService

**Flujo:**
```
onCreate() → Verificar permisos → Mostrar UI
           ↓
Usuario toca "Solicitar Permisos" → Ir a Settings
           ↓
Usuario toca "Activar Ayúdame" → Iniciar OverlayService
```

### PermissionManager.kt
**Responsabilidad:** Gestión centralizada de permisos

Métodos:
- `hasOverlayPermission()`: Verifica si ya tiene permiso
- `requestOverlayPermission()`: Lanza Settings para solicitar
- `checkAllPermissions()`: Chequeo general

**Notas:**
- Android 6+: Permisos en runtime
- Android 11+: Restricciones adicionales
- El permiso SYSTEM_ALERT_WINDOW es especial: se solicita vía Settings, no via requestPermissions()

### OverlayService.kt
**Responsabilidad:** Mostrar y gestionar el botón flotante

- Corre en background como Service
- Usa WindowManager para agregar vistas sobre otras apps
- El botón es de 100x100px, posicionado en (0, 100)

**Propiedades del overlay:**
- TYPE_APPLICATION_OVERLAY (Android 8+) o TYPE_PHONE
- FLAG_NOT_FOCUSABLE: No interfiere con eventos del usuario
- FLAG_NOT_TOUCHABLE: Será modificado en Hito 2 para permitir toques
- FLAG_LAYOUT_NO_LIMITS: Puede estar parcialmente fuera de pantalla

## 2. Flujo de Inicialización

```
App abre
  ↓
MainActivity.onCreate()
  ├→ PermissionManager verifica SYSTEM_ALERT_WINDOW
  ├→ Si no tiene permisos: Mostrar botón "Solicitar Permisos"
  └→ Si tiene permisos: Permitir activar overlay
  
Usuario toca "Solicitar Permisos"
  ↓
PermissionManager.requestOverlayPermission()
  ↓
Abre Settings → Usuario permite acceso
  ↓
onResume() verifica de nuevo
  
Usuario toca "Activar Ayúdame"
  ↓
startForegroundService(OverlayService)
  ↓
OverlayService.onStartCommand()
  ↓
showOverlay() → WindowManager.addView() → Botón visible
```

## 3. Estructura de Archivos

```
Asistente/
├── app/
│   ├── build.gradle              # Config de Gradle
│   ├── src/main/
│   │   ├── AndroidManifest.xml   # Permisos y componentes
│   │   ├── java/com/asistente/
│   │   │   ├── MainActivity.kt
│   │   │   ├── OverlayService.kt
│   │   │   └── PermissionManager.kt
│   │   └── res/
│   │       ├── layout/
│   │       │   └── activity_main.xml
│   │       ├── values/
│   │       │   ├── strings.xml
│   │       │   └── styles.xml
│   │       └── xml/
│   │           ├── backup_rules.xml
│   │           └── data_extraction_rules.xml
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
└── docs/
    └── ARCHITECTURE.md
```

## 4. Próximos Pasos (Hito 2)

**Objetivo:** Dibujar círculo + flecha sobre la pantalla

Cambios requeridos:
1. Crear `CustomDrawableView` que dibuje formas
2. Cambiar FLAG_NOT_TOUCHABLE a FLAG_TOUCHABLE para permitir interacción
3. Implementar `OnTouchListener` para detectar movimientos
4. Cambiar color dinámicamente según estado

Ubicación:
```java
// Nuevo archivo
app/src/main/java/com/asistente/CustomDrawableView.kt
```

## 5. Consideraciones de Privacidad y Seguridad

✓ El overlay es visible: No hay captura oculta de pantalla
✓ El usuario controla todo: La app nunca toca botones por sí sola
✓ Permisos explícitos: Cada funcionalidad requiere permiso
✓ Sin almacenamiento de datos sensibles: Las capturas no se guardan

## 6. Referencias de Android

- [WindowManager.LayoutParams](https://developer.android.com/reference/android/view/WindowManager.LayoutParams)
- [SYSTEM_ALERT_WINDOW Permission](https://developer.android.com/reference/android/Manifest.permission#SYSTEM_ALERT_WINDOW)
- [Services](https://developer.android.com/guide/components/services)
