package com.example.doggo

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnStart = findViewById<Button>(R.id.btn_start)

        btnStart.setOnClickListener {
            // Check permission and start service
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                val svc = Intent(this, OverlayService::class.java)
                startService(svc)
                finish() // close activity to let doggo roam
            }
        }

        // Auto-start: if permission already granted, start immediately
        if (Settings.canDrawOverlays(this)) {
            val svc = Intent(this, OverlayService::class.java)
            startService(svc)
            finish()
        }
    }
}
