package com.kdm.tools.service

import android.app.Service
import android.content.Intent
import android.graphics.*
import android.os.IBinder
import android.view.*

class CrosshairOverlay : Service() {

    private var wm: WindowManager? = null
    private var view: View? = null

    companion object {
        var color: Int = Color.WHITE
        var size: Int = 24
        var style: Int = 0
        var alpha: Float = 1f
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val v = object : View(this) {
            private val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                strokeWidth = 2f
                style = Paint.Style.STROKE
            }
            override fun onDraw(canvas: Canvas) {
                super.onDraw(canvas)
                p.color = CrosshairOverlay.color
                p.alpha = (CrosshairOverlay.alpha * 255).toInt()
                val cx = width / 2f
                val cy = height / 2f
                val s = CrosshairOverlay.size.toFloat()
                when (CrosshairOverlay.style) {
                    0 -> {
                        canvas.drawLine(cx - s, cy, cx - s / 3, cy, p)
                        canvas.drawLine(cx + s / 3, cy, cx + s, cy, p)
                        canvas.drawLine(cx, cy - s, cx, cy - s / 3, p)
                        canvas.drawLine(cx, cy + s / 3, cx, cy + s, p)
                    }
                    1 -> canvas.drawCircle(cx, cy, 2f, p)
                    2 -> canvas.drawCircle(cx, cy, s / 2, p)
                }
            }
        }
        val lp = WindowManager.LayoutParams(
            120, 120,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
                WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or
                WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.CENTER }
        wm?.addView(v, lp)
        view = v
    }

    override fun onDestroy() {
        super.onDestroy()
        view?.let { wm?.removeView(it) }
        view = null
    }
}