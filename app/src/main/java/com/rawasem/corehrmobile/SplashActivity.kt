package com.rawasem.corehrmobile

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.FrameLayout
import android.widget.ImageView

class SplashActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private val openApp = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setBackgroundDrawableResource(android.R.color.black)

        val root = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
        }
        val logo = ImageView(this).apply {
            setImageResource(R.drawable.ic_wasla_splash)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }
        val params = FrameLayout.LayoutParams(dp(20), dp(20))
        params.gravity = android.view.Gravity.CENTER
        root.addView(logo, params)
        setContentView(root)

        handler.postDelayed(openApp, 450L)
    }

    override fun onDestroy() {
        handler.removeCallbacks(openApp)
        super.onDestroy()
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
