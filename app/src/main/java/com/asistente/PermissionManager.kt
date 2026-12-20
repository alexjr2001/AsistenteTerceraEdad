package com.asistente

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.core.content.ContextCompat
import android.Manifest

/**
 * Gestiona permisos necesarios para:
 * - Mostrar overlay (SYSTEM_ALERT_WINDOW)
 * - Captura de pantalla futura
 */
class PermissionManager(private val context: Context) {

    companion object {
        const val PERMISSION_REQUEST_CODE = 1001
    }

    /**
     * Verifica si la app tiene permiso para mostrar overlay
     */
    fun hasOverlayPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Settings.canDrawOverlays(context)
        } else {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.SYSTEM_ALERT_WINDOW
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
        }
    }

    /**
     * Solicita permiso para mostrar overlay
     */
    fun requestOverlayPermission(activity: Activity) {
        if (!hasOverlayPermission()) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                android.net.Uri.parse("package:${context.packageName}")
            )
            activity.startActivity(intent)
        }
    }

    /**
     * Verifica permisos requeridos
     */
    fun checkAllPermissions(): Boolean {
        return hasOverlayPermission()
    }
}
