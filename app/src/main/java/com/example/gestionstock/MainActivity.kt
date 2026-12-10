package com.gestionstock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(24, 24, 24, 24)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "GESTION STOCK & PÉREMPTIONS PRO"
        title.textSize = 24f
        title.setTextColor(Color.rgb(20, 90, 50))
        title.gravity = Gravity.CENTER

        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Bienvenue dans votre application de gestion."
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.BLACK)
        subtitle.gravity = Gravity.CENTER

        layout.addView(subtitle)

        setContentView(layout)
    }
}
