package com.drillvpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.animation.LinearInterpolator
import android.widget.*
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {

    private var connected = false
    private lateinit var status: TextView
    private lateinit var connectButton: TextView
    private lateinit var drill: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(8, 5, 25)
        window.navigationBarColor = Color.rgb(8, 5, 25)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 35)
            setBackgroundColor(Color.rgb(8, 5, 25))
        }

        fun addText(value: String, size: Float, color: Int): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
            }
        }

        root.addView(addText("DRILL VPN", 34f, Color.WHITE))

        root.addView(
            addText("ROW! ROW! FIGHT THE POWER!", 13f,
                Color.rgb(80, 255, 100))
        )

        val space = addText("✦  ✧  ★  ✧  ✦", 22f,
            Color.rgb(130, 100, 255))
        root.addView(space)

        drill = addText("✥", 115f, Color.rgb(80, 255, 80))
        root.addView(drill)

        root.addView(
            addText("GIGA DRILL", 29f,
                Color.rgb(80, 255, 100))
        )

        root.addView(
            addText("ПРОБУЙ СИЛУ БУРА!", 14f,
                Color.LTGRAY)
        )

        val regionLabel = addText(
            "ВЫБЕРИ РЕГИОН", 15f, Color.WHITE
        )
        root.addView(regionLabel)

        val regions = Spinner(this)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf(
                "Автоматически",
                "Германия",
                "Нидерланды",
                "Финляндия",
                "США",
                "Япония"
            )
        )

        regions.adapter = adapter
        root.addView(regions)

        status = addText(
            "● НЕ ПОДКЛЮЧЕНО", 16f, Color.RED
        )
        root.addView(status)

        connectButton = addText(
            "ПОДКЛЮЧИТЬСЯ", 19f, Color.BLACK
        ).apply {
            setPadding(35, 20, 35, 20)

            background = GradientDrawable().apply {
                setColor(Color.rgb(80, 255, 100))
                cornerRadius = 35f
            }

            setOnClickListener {
                connected = !connected
                updateStatus()
            }
        }

        val buttonParams = LinearLayout.LayoutParams(
            -1, -2
        )
        buttonParams.setMargins(0, 25, 0, 20)
        root.addView(connectButton, buttonParams)

        root.addView(
            addText("VERSION 0.2.0 • DRILL VPN",
                11f, Color.GRAY)
        )

        setContentView(root)
    }

    private fun updateStatus() {
        if (connected) {
            status.text = "● DEMO MODE"
            status.setTextColor(Color.YELLOW)
            connectButton.text = "ОТКЛЮЧИТЬСЯ"

            drill.animate()
                .rotationBy(1080f)
                .setDuration(1200)
                .setInterpolator(LinearInterpolator())
                .start()

        } else {
            status.text = "● НЕ ПОДКЛЮЧЕНО"
            status.setTextColor(Color.RED)
            connectButton.text = "ПОДКЛЮЧИТЬСЯ"

            drill.animate().cancel()
            drill.rotation = 0f
        }
    }
}