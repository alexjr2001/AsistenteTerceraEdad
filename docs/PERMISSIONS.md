# Asistente Digital - Permisos y Privacidad

## Permisos Declarados

### SYSTEM_ALERT_WINDOW (Critical)
- **Uso:** Mostrar el botón flotante "Ayúdame" sobre otras aplicaciones
- **Comportamiento:** 
  - Android 6+: Usuario debe otorgar manualmente en Settings
  - No es un permiso "peligroso" tradicional
  - Se solicita via `Settings.ACTION_MANAGE_OVERLAY_PERMISSION`
- **Privacidad:** No captura datos, solo muestra una vista

### CAPTURE_AUDIO_OUTPUT (Futuro)
- **Uso:** Registrar audio si implementamos interacción por voz
- **Requisito:** Android 10+
- **Estado actual:** Declarado pero no usado

### BIND_ACCESSIBILITY_SERVICE (Futuro)
- **Uso:** Para detectar cambios en interfaz de otras apps
- **Riesgo:** Alto acceso a datos sensibles
- **Decisión:** Implementar solo si es necesario, con avisos claros

---

## Restricciones de Google Play Store

### Política de SYSTEM_ALERT_WINDOW
❌ **No permitido:** Usar overlay para:
- Publicidad no intrusiva
- Spyware o tracking
- Bloquear funcionalidad de otras apps

✅ **Permitido:**
- Asistencia visual (nuestro caso)
- Accesibilidad
- Herramientas de desarrollo

### Recomendaciones
1. Incluir en descripción: "Esta app muestra un asistente flotante para ayudarte a usar otras aplicaciones"
2. Avisos claros al usuario
3. Opción fácil para desactivar/desinstalar

---

## Mejores Prácticas Implementadas

| Práctica | Estado | Detalles |
|----------|--------|----------|
| **Permiso explícito** | ✅ | Usuario debe activar manualmente |
| **Sin captura oculta** | ✅ | Overlay es visible |
| **Sin almacenamiento automático** | ✅ | No guardamos pantallas sin consentimiento |
| **Control del usuario** | ✅ | App nunca toca botones por sí sola |
| **Fácil desactivación** | ✅ | Botón en la app + Settings |
| **Logs y debugging** | ✅ | Documentado en código |

---

## Futuro: Captura de Pantalla

Cuando implementemos análisis IA de pantalla:

1. **Consentimiento explícito:**
   - Usuario ve preview de lo que se capturará
   - Opción para no guardar la captura

2. **Almacenamiento seguro:**
   - Encriptación (si se guarda)
   - Borrado automático tras X segundos
   - No sincronizar sin permiso

3. **Privacidad de datos sensibles:**
   - No enviar a servidores sin encriptación TLS
   - Avisar si contiene números de tarjeta, contraseñas, etc.
   - Opción para ocultar antes de capturar

---

## Referencias Legales

- [Google Play - Policy on Exploitative Behavior](https://support.google.com/googleplay/answer/9888379)
- [Google Play - Permissions Policy](https://support.google.com/googleplay/android-developer/answer/9047303)
- [Android Accessibility API Restrictions](https://support.google.com/accessibility/android/answer/6283677)

