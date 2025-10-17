package com.example.doggo

import android.app.*
import android.content.*
import android.graphics.PixelFormat
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import androidx.core.app.NotificationCompat

class OverlayService : Service() {
    private lateinit var windowManager: WindowManager
    private lateinit var petView: View
    private lateinit var params: WindowManager.LayoutParams
    private val handler = Handler(Looper.getMainLooper())
    private var vx = 8 // velocidade horizontal
    private var posX = 200
    private var posY = 300

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        petView = LayoutInflater.from(this).inflate(R.layout.overlay_pet, null)

        params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.START
        params.x = posX
        params.y = posY

        startForegroundServiceWithNotification()

        windowManager.addView(petView, params)

        val petImage = petView.findViewById<ImageView>(R.id.pet_image)
        val closeBtn = petView.findViewById<ImageView>(R.id.btn_close)

        closeBtn.setOnClickListener {
            stopSelf()
        }

        petImage.setOnTouchListener(object : View.OnTouchListener {
            private var initialX = 0
            private var initialY = 0
            private var touchX = 0f
            private var touchY = 0f
            override fun onTouch(v: View, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        initialX = params.x
                        initialY = params.y
                        touchX = event.rawX
                        touchY = event.rawY
                        return true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        val dx = (event.rawX - touchX).toInt()
                        val dy = (event.rawY - touchY).toInt()
                        params.x = initialX + dx
                        params.y = initialY + dy
                        windowManager.updateViewLayout(petView, params)
                        return true
                    }
                }
                return false
            }
        })

        handler.post(moveRunnable)
    }

    private val moveRunnable = object : Runnable {
        override fun run() {
            try {
                posX += vx
                val metrics = resources.displayMetrics
                val screenW = metrics.widthPixels

                val w = petView.width.takeIf { it > 0 } ?: 120
                if (posX < 0) {
                    posX = 0
                    vx = -vx
                    petView.scaleX = 1f
                } else if (posX + w > screenW) {
                    posX = screenW - w
                    vx = -vx
                    petView.scaleX = -1f
                }

                params.x = posX
                windowManager.updateViewLayout(petView, params)
            } catch (e: Exception) { }

            handler.postDelayed(this, 40)
        }
    }

    private fun startForegroundServiceWithNotification() {
        val chanId = "doggo_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val chan = NotificationChannel(chanId, "Doggo", NotificationManager.IMPORTANCE_LOW)
            (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager).createNotificationChannel(chan)
        }
        val builder = NotificationCompat.Builder(this, chanId)
            .setContentTitle("Doggo ativo")
            .setContentText("Toque para configurações")
            .setSmallIcon(R.drawable.ic_pet)
            .setOngoing(true)

        val notifyIntent = Intent(this, MainActivity::class.java)
        val pi = PendingIntent.getActivity(this, 0, notifyIntent, PendingIntent.FLAG_IMMUTABLE)
        builder.setContentIntent(pi)

        startForeground(1337, builder.build())
    }

    override fun onDestroy() {
        super.onDestroy()
        try {
            handler.removeCallbacksAndMessages(null)
            windowManager.removeView(petView)
        } catch (_: Exception) {}
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
