package com.rawasem.corehrmobile

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.ImageView

class SplashActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK
        val root = FrameLayout(this).apply { setBackgroundColor(Color.BLACK) }
        val mark = ImageView(this).apply {
            setImageResource(R.drawable.ic_velo_arrow)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }
        root.addView(mark, FrameLayout.LayoutParams(dp(20), dp(20), android.view.Gravity.CENTER))
        setContentView(root)
        root.postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }, 450L)
    }
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
