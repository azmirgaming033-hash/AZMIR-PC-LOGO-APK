package com.azmir.pclogo

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.io.File

class MainActivity : Activity() {
    private val validKey = "AE1122"
    private lateinit var root: LinearLayout
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    private fun showLogin() {
        root = page()
        val title = text("AZMIR PC LOGO", 28, Color.WHITE)
        root.addView(title)
        root.addView(text("VERSION 4.0 FREE", 13, Color.CYAN))

        val keyInput = EditText(this).apply {
            hint = "Enter Login Key"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setPadding(28, 18, 28, 18)
            setBackgroundColor(Color.rgb(35, 43, 75))
        }
        root.addView(keyInput, params())

        val login = button("LOGIN")
        root.addView(login, params())
        login.setOnClickListener {
            if (keyInput.text.toString().trim() == validKey) {
                showDashboard()
            } else {
                Toast.makeText(this, "Invalid Login Key", Toast.LENGTH_SHORT).show()
            }
        }
        root.addView(text("Enter the key provided by the app owner.", 13, Color.LTGRAY))
        setContentView(root)
    }

    private fun showDashboard() {
        root = page()
        root.addView(text("AZMIR PC LOGO", 27, Color.WHITE))
        root.addView(text("CONTROL PANEL  •  VERSION 4.0 FREE", 12, Color.CYAN))

        statusText = text("", 15, Color.WHITE)
        root.addView(statusText, params())
        refreshStatus()

        val permission = button("GRANT OVERLAY PERMISSION")
        root.addView(permission, params())
        permission.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                Toast.makeText(this, "Overlay permission already granted", Toast.LENGTH_SHORT).show()
            }
        }

        val on = button("PC LOGO ON")
        root.addView(on, params())
        on.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "আগে Overlay Permission দিন", Toast.LENGTH_LONG).show()
            } else {
                startService(Intent(this, LogoService::class.java))
                Toast.makeText(this, "Floating logo started", Toast.LENGTH_SHORT).show()
            }
            refreshStatus()
        }

        val off = button("PC LOGO OFF")
        root.addView(off, params())
        off.setOnClickListener {
            stopService(Intent(this, LogoService::class.java))
            Toast.makeText(this, "Floating logo stopped", Toast.LENGTH_SHORT).show()
            refreshStatus()
        }

        root.addView(text("ROOT STATUS: ${if (isRootLikely()) "POSSIBLY ROOTED" else "NOT DETECTED"}", 14, Color.YELLOW), params())
        root.addView(text("SERVER: LOCAL MODE (no online server connected)", 13, Color.LTGRAY), params())
        root.addView(text("Note: This floating logo is an overlay. It does not change Free Fire's official platform badge.", 12, Color.LTGRAY), params())
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()
        if (::statusText.isInitialized && ::root.isInitialized && root.childCount > 0) refreshStatus()
    }

    private fun refreshStatus() {
        if (!::statusText.isInitialized) return
        val permission = if (Settings.canDrawOverlays(this)) "GRANTED" else "NOT GRANTED"
        statusText.text = "OVERLAY PERMISSION: $permission\nLOGO SERVICE: ${if (LogoService.isRunning) "ON" else "OFF"}"
    }

    private fun isRootLikely(): Boolean {
        val paths = arrayOf(
            "/system/bin/su", "/system/xbin/su", "/sbin/su",
            "/system/app/Superuser.apk", "/system/bin/.ext/.su"
        )
        return paths.any { File(it).exists() }
    }

    private fun page(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(28, 32, 28, 32)
        setBackgroundColor(Color.rgb(8, 11, 32))
    }

    private fun text(value: String, size: Float, color: Int) = TextView(this).apply {
        text = value
        textSize = size
        setTextColor(color)
        gravity = Gravity.CENTER
        setPadding(8, 12, 8, 12)
    }

    private fun button(value: String) = Button(this).apply {
        text = value
        isAllCaps = false
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.rgb(40, 104, 239))
    }

    private fun params() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { setMargins(0, 10, 0, 10) }
}
