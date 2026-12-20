package com.asistente

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

/**
 * Actividad principal de la aplicación.
 * 
 * Responsabilidades:
 * - Verificar y solicitar permisos necesarios
 * - Proporcionar UI para controlar el overlay
 * - Iniciar/detener el servicio de overlay
 */
class MainActivity : AppCompatActivity() {

    private lateinit var permissionManager: PermissionManager
    private var isOverlayActive = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        permissionManager = PermissionManager(this)

        // Referencias a elementos de UI
        val statusText: TextView = findViewById(R.id.statusText)
        val toggleButton: Button = findViewById(R.id.toggleButton)
        val permissionButton: Button = findViewById(R.id.permissionButton)

        // Verificar estado inicial de permisos
        updatePermissionStatus(statusText)

        // Botón para solicitar permisos
        permissionButton.setOnClickListener {
            permissionManager.requestOverlayPermission(this)
        }

        // Botón para activar/desactivar overlay
        toggleButton.setOnClickListener {
            if (isOverlayActive) {
                stopOverlay()
                toggleButton.text = "Activar Ayúdame"
                statusText.text = "Estado: Overlay desactivado"
            } else {
                startOverlay()
                toggleButton.text = "Desactivar Ayúdame"
                statusText.text = "Estado: Overlay activado ✓"
            }
        }

        // Verificar permisos al iniciar
        if (!permissionManager.hasOverlayPermission()) {
            statusText.text = "Necesitas permisos de overlay"
            permissionButton.isEnabled = true
        }
    }

    override fun onResume() {
        super.onResume()
        val statusText: TextView = findViewById(R.id.statusText)
        updatePermissionStatus(statusText)
    }

    private fun updatePermissionStatus(statusText: TextView) {
        val hasPermission = permissionManager.hasOverlayPermission()
        statusText.text = if (hasPermission) {
            "Estado: Permisos ✓ (ready to overlay)"
        } else {
            "Estado: Permisos pendientes"
        }
    }

    private fun startOverlay() {
        if (!permissionManager.hasOverlayPermission()) {
            permissionManager.requestOverlayPermission(this)
            return
        }

        val serviceIntent = Intent(this, OverlayService::class.java)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent)
        } else {
            startService(serviceIntent)
        }
        isOverlayActive = true
    }

    private fun stopOverlay() {
        val serviceIntent = Intent(this, OverlayService::class.java)
        stopService(serviceIntent)
        isOverlayActive = false
    }

    override fun onDestroy() {
        super.onDestroy()
        if (isOverlayActive) {
            stopOverlay()
        }
    }
}
