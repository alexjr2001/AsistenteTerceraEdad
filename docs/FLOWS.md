# Flujos de la Aplicación

## 1. Flujo de Inicio de Sesión (Hito 1)

```
┌─────────────────────────────────────────┐
│   Usuario abre "Asistente Digital"      │
└──────────────┬──────────────────────────┘
               │
               ▼
         ┌──────────────┐
         │  MainActivity│
         │   onCreate() │
         └──────┬───────┘
                │
                ▼
      ┌─────────────────────┐
      │ PermissionManager   │
      │ hasOverlayPermission│
      └─────────┬───────────┘
                │
        ┌───────┴────────┐
        │                │
   ✓ SÍ │                │ ✗ NO
       │                │
       ▼                ▼
   [Permisos      [Botón "Solicitar
    listos]       Permisos" habilitado]
       │                │
       └────────┬───────┘
                │
                ▼
    ┌──────────────────────────┐
    │ Mostrar UI principal      │
    │ - Estado de permisos      │
    │ - Botón "Activar Ayúdame" │
    └──────────────────────────┘
```

---

## 2. Flujo de Solicitar Permisos

```
┌──────────────────────────────────┐
│ Usuario toca:                    │
│ "Solicitar Permisos de Overlay"  │
└──────────────┬───────────────────┘
               │
               ▼
    ┌────────────────────────────┐
    │ PermissionManager           │
    │ requestOverlayPermission()  │
    └───────────┬────────────────┘
                │
                ▼
        ┌──────────────────┐
        │ Abre Settings    │
        │ ACTION_MANAGE_   │
        │ OVERLAY_PERMISSION
        └──────────┬───────┘
                   │
            ┌──────┴──────┐
            │             │
      ✓ SÍ  │             │ ✗ NO (Usuario rechaza)
           │             │
           ▼             ▼
    [Permite acceso] [Sin cambios]
           │             │
           └──────┬──────┘
                  │
                  ▼
        ┌────────────────────┐
        │ Usuario vuelve a   │
        │ la app             │
        │ onResume() verifica│
        │ permisos de nuevo  │
        └────────────────────┘
```

---

## 3. Flujo de Activar Overlay

```
┌──────────────────────────────┐
│ Usuario toca:                │
│ "Activar Ayúdame"            │
└──────────────┬────────────────┘
               │
               ▼
    ┌────────────────────────┐
    │ MainActivity           │
    │ startOverlay()         │
    └───────────┬────────────┘
                │
                ▼
        ┌──────────────────────┐
        │ Verificar permisos   │
        │ hasOverlayPermission │
        └────────┬─────────────┘
                 │
         ┌───────┴────────┐
         │                │
    ✓ SÍ │                │ ✗ NO
        │                │
        ▼                ▼
    [Iniciar     [Pedir permisos
     servicio]    nuevamente]
        │                │
        └────────┬───────┘
                 │
                 ▼
    ┌──────────────────────────┐
    │ startForegroundService() │
    │ OverlayService           │
    └───────────┬──────────────┘
                │
                ▼
    ┌──────────────────────────┐
    │ OverlayService           │
    │ onStartCommand()         │
    └───────────┬──────────────┘
                │
                ▼
    ┌──────────────────────────┐
    │ showOverlay()            │
    │                          │
    │ 1. Obtener WindowManager │
    │ 2. Crear ImageButton     │
    │ 3. Configurar Layout     │
    │ 4. Agregar a pantalla    │
    └───────────┬──────────────┘
                │
                ▼
    ┌──────────────────────────┐
    │ ✓ Botón flotante visible │
    │   sobre cualquier app    │
    └──────────────────────────┘
```

---

## 4. Flujo de Desactivar Overlay

```
┌──────────────────────────────┐
│ Usuario toca:                │
│ "Desactivar Ayúdame"         │
└──────────────┬────────────────┘
               │
               ▼
    ┌────────────────────────┐
    │ MainActivity           │
    │ stopOverlay()          │
    └───────────┬────────────┘
                │
                ▼
    ┌────────────────────────┐
    │ stopService()          │
    │ OverlayService         │
    └───────────┬────────────┘
                │
                ▼
    ┌────────────────────────┐
    │ OverlayService         │
    │ onDestroy()            │
    └───────────┬────────────┘
                │
                ▼
    ┌────────────────────────┐
    │ WindowManager.removeView│
    │ Eliminar floatingButton │
    └───────────┬────────────┘
                │
                ▼
    ┌────────────────────────┐
    │ ✓ Overlay desaparecido │
    └────────────────────────┘
```

---

## 5. Componentes y Responsabilidades

```
┌─────────────────────────────────────────────────────────┐
│                   APLICACIÓN COMPLETA                   │
└─────────────────────────────────────────────────────────┘
              ▲                              ▲
              │                              │
              │                              │
    ┌─────────┴──────────┐        ┌──────────┴─────────┐
    │  MainActivity      │        │  OverlayService    │
    │  (UI Principal)    │        │  (Servicio)        │
    │                    │        │                    │
    │ Responsable de:    │        │ Responsable de:    │
    │ ✓ Mostrar UI       │        │ ✓ Crear overlay    │
    │ ✓ Iniciar servicio │        │ ✓ Mantener en mem  │
    │ ✓ Detener servicio │        │ ✓ Renderizar botón │
    │ ✓ Verificar estado │        │ ✓ Limpiar en exit  │
    │                    │        │                    │
    └─────────┬──────────┘        └──────────┬─────────┘
              │                              │
              └──────────────┬───────────────┘
                             │
                             ▼
                ┌────────────────────────────┐
                │  PermissionManager         │
                │  (Gestión de permisos)     │
                │                            │
                │ Responsable de:            │
                │ ✓ Verificar permisos       │
                │ ✓ Solicitar si no hay      │
                │ ✓ Abrir Settings           │
                │ ✓ Mantener estado actual   │
                └────────────────────────────┘
```

---

## 6. Ciclo de Vida de la App

```
                    USER ACTION
                         │
                         ▼
    ┌────────────────────────────────────┐
    │          MAIN PROCESS              │
    │                                    │
    │  MainActivity: Create             │
    │      ↓                             │
    │  onCreate()                       │
    │      ↓                             │
    │  onStart()                        │
    │      ↓                             │
    │  onResume()  ← [APP VISIBLE]      │
    │      ↓                             │
    │  [USER INTERACTIONS]              │
    │      ↓                             │
    │  onPause()   ← [APP NOT VISIBLE]  │
    │      ↓                             │
    │  onStop()    ← [CAN BE DESTROYED] │
    │      ↓                             │
    │  onDestroy() ← [CLEANUP]          │
    │                                    │
    └────────────────────────────────────┘

NOTA: OverlayService corre independiente
      del ciclo de MainActivity
```

---

## 7. Interacción User - Sistema (Hito 1)

```
USER                          APP                    SISTEMA

[Abre app]
  │
  ├──────────► MainActivity    
  │            onCreate()      
  │                │
  │                └──────────► Verificar permisos
  │                             │
  │                             └──► Leer SYSTEM_ALERT_WINDOW
  │                             
  │            Mostrar UI
  │◄──────────────────────────
  │
  │ [Si falta permiso]
  │ Toca botón rojo
  │
  ├──────────► PermissionManager
  │            requestOverlayPermission()
  │                │
  │                └──────────► Intent a Settings
  │
  │ [Usuario permite acceso en Settings]
  │
  │ [Vuelve a app]
  │                 onResume()
  │◄──────────────────────────
  │
  │ [Ahora el botón azul está habilitado]
  │ Toca "Activar Ayúdame"
  │
  ├──────────► startOverlay()
  │                │
  │                └──────────► startForegroundService()
  │                                     │
  │                                     └──► OverlayService
  │                                          onStartCommand()
  │                                               │
  │                                               └──► showOverlay()
  │                                                    WindowManager.addView()
  │
  │ [Flotante aparece sobre ANY APP]
  │◄──────────────────────────────
  │
  │ [Usuario abre otra app]
  │ [El botón flotante SIGUE VISIBLE]
  │
  │ [Vuelve a Asistente, toca Desactivar]
  │
  ├──────────► stopOverlay()
  │                │
  │                └──────────► stopService()
  │                                     │
  │                                     └──► OverlayService.onDestroy()
  │                                          WindowManager.removeView()
  │
  │ [Flotante desaparece]
  │◄──────────────────────────
  │

```

---

## Notas de Diseño

1. **OverlayService es independiente:** Continúa corriendo aunque MainActivity se destruya
2. **WindowManager.TYPE_APPLICATION_OVERLAY:** Permite overlay sobre otras apps
3. **FLAG_NOT_FOCUSABLE:** No captura eventos de toque (futuro: cambiar a FLAG_TOUCHABLE)
4. **FLAG_NOT_TOUCHABLE:** No interfiere con interacciones del usuario
5. **Permisos en Settings:** SYSTEM_ALERT_WINDOW se gestiona vía Settings, no requestPermissions()

