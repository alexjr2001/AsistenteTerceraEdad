package com.asistente

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.ImageButton

/**
 * Servicio que muestra un botón flotante "Ayúdame" sobre otras aplicaciones.
 * 
 * Este servicio:
 * - Se ejecuta en background
 * - Muestra un botón flotante independiente de la app actual
 * - Permite al usuario interactuar sin que la app esté activa
 * - Será la puerta de entrada para el asistente visual
 */
class OverlayService : Service() {

    private var windowManager: WindowManager? = null
    private var floatingButton: ImageButton? = null
    private var params: WindowManager.LayoutParams? = null

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        showOverlay()
        return START_STICKY
    }

    private fun showOverlay() {
        if (floatingButton != null) return  // Ya está visible

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        // Crear el botón flotante
        floatingButton = ImageButton(this).apply {
            setBackgroundColor(0xFF2196F3.toInt())  // Color azul
            setImageResource(android.R.drawable.ic_dialog_info)
            scaleType = ImageButton.ScaleType.CENTER_INSIDE
        }

        // Configurar parámetros del layout
        params = WindowManager.LayoutParams().apply {
            type = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            } else {
                @Suppress("DEPRECATION")
                WindowManager.LayoutParams.TYPE_PHONE
            }

            format = PixelFormat.TRANSLUCENT
            flags = WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS

            width = 100
            height = 100
            gravity = Gravity.TOP or Gravity.START
            x = 0
            y = 100
        }

        windowManager?.addView(floatingButton, params)
    }

    override fun onDestroy() {
        super.onDestroy()
        if (floatingButton != null) {
            windowManager?.removeView(floatingButton)
            floatingButton = null
        }
    }
}
