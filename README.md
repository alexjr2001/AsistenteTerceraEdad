# 🚀 Asistente Digital para Personas Mayores

**Versión:** 0.1.0-alpha (Prototipo - Hito 1)

Una aplicación Android que ayuda a personas mayores a utilizar sus smartphones de forma autónoma y segura mediante un asistente visual inteligente.

---

## 📋 Características (Fase 1 - Hito 1)

✅ **Botón flotante "Ayúdame"**
- Aparece sobre cualquier aplicación
- Fácil de activar/desactivar desde la app principal
- No interfiere con la navegación normal

✅ **Gestión de permisos**
- Solicita SYSTEM_ALERT_WINDOW de forma segura
- Avisos claros al usuario
- Control total del usuario

---

## 🛠️ Tecnología

- **Lenguaje:** Kotlin
- **Build System:** Gradle
- **API mínima:** Android 8.0 (API 26)
- **API objetivo:** Android 14 (API 34)
- **IDE:** VS Code + Terminal
- **Dependencias:** Mínimas (AppCompat, Material Design)

---

## 🚀 Inicio Rápido

### 1. Verificar Requisitos

```powershell
java -version          # JDK 11+
$env:ANDROID_HOME     # Debe estar definido
adb --version         # Android SDK Platform Tools
```

### 2. Compilar

```powershell
cd C:\Users\alexs\Documents\AJR\FDW\Asistente
.\gradlew build
```

### 3. Instalar y Ejecutar

**En emulador:**
```powershell
emulator -avd test-device    # Iniciar emulador (en otra terminal)
.\gradlew installDebug
adb shell am start -n com.asistente/.MainActivity
```

**En dispositivo físico (con USB Debug activo):**
```powershell
.\gradlew installDebug
adb shell am start -n com.asistente/.MainActivity
```

### 4. Usar la App

1. Abre **Asistente Digital**
2. Si es primera vez, toca **"Solicitar Permisos de Overlay"**
3. Activa el permiso en Settings
4. Toca **"Activar Ayúdame"**
5. Abre otra aplicación (Chrome, WhatsApp, etc.)
6. Verás un botón azul flotante en la esquina superior izquierda ✓

---

## 📁 Estructura del Proyecto

```
Asistente/
├── app/                          # Código principal
│   ├── src/main/
│   │   ├── AndroidManifest.xml   # Permisos y componentes
│   │   ├── java/com/asistente/
│   │   │   ├── MainActivity.kt         # Interfaz principal
│   │   │   ├── OverlayService.kt       # Servicio de overlay
│   │   │   └── PermissionManager.kt    # Gestión de permisos
│   │   └── res/
│   │       ├── layout/           # Interfaces XML
│   │       ├── values/           # Strings, colores, estilos
│   │       └── xml/              # Configuración de backup
│   ├── build.gradle              # Configuración de Gradle
│   └── proguard-rules.pro        # Reglas de ofuscación
│
├── build.gradle                  # Config global de Gradle
├── settings.gradle               # Configuración de módulos
│
└── docs/                         # Documentación
    ├── ARCHITECTURE.md           # Diseño técnico
    ├── DEVELOPMENT.md            # Guía de compilación
    └── PERMISSIONS.md            # Permisos y privacidad
```

---

## 📚 Documentación

- **[ARCHITECTURE.md](./docs/ARCHITECTURE.md):** Diseño de componentes
- **[DEVELOPMENT.md](./docs/DEVELOPMENT.md):** Cómo compilar y testear
- **[PERMISSIONS.md](./docs/PERMISSIONS.md):** Permisos y privacidad

---

## 🎯 Hitos Futuros

| Hito | Objetivo | Estado |
|------|----------|--------|
| **1** | Botón flotante + Permisos | ✅ Completado |
| **2** | Círculo y flecha visual | ⏳ Próximo |
| **3** | Control de posición | ⏳ Planeado |
| **4** | Captura de pantalla | ⏳ Planeado |
| **5** | Integración OpenAI | ⏳ Planeado |
| **6** | Protección contra estafas | ⏳ Planeado |

---

## 🔒 Privacidad y Seguridad

✓ **Transparente:** El overlay es siempre visible  
✓ **Controlado:** El usuario controla todos los clicks  
✓ **Sin tracking:** No guardamos datos sin consentimiento  
✓ **Encriptado:** Comunicaciones TLS con servidores  

Ver [PERMISSIONS.md](./docs/PERMISSIONS.md) para detalles.

---

## 🐛 Troubleshooting

### "Could not find SDK location"
```powershell
"sdk.dir=C:\\Users\\alexs\\AppData\\Local\\Android\\Sdk" | Out-File -FilePath "local.properties"
```

### "No connected devices"
```powershell
adb kill-server
adb start-server
adb devices
```

### El overlay no aparece
1. Ve a Configuración → Apps → Asistente Digital → Permisos especiales
2. Activa "Permitir mostrar sobre otras aplicaciones"
3. Vuelve a la app

---

## 👥 Contribuciones

Este proyecto es de código abierto. Para contribuir:

1. Crea una rama desde `main`
2. Realiza tus cambios
3. Verifica con `.\gradlew build`
4. Envía un pull request

---

## 📄 Licencia

MIT License - Libre para usar, modificar y distribuir.

---

## 📞 Soporte

¿Problemas? Revisa:
1. [DEVELOPMENT.md](./docs/DEVELOPMENT.md) - Troubleshooting
2. [ARCHITECTURE.md](./docs/ARCHITECTURE.md) - Diseño técnico
3. `adb logcat -s "asistente"` - Logs de la app

---

**Hecho con ❤️ para ayudar a personas mayores a usar la tecnología con confianza.**
