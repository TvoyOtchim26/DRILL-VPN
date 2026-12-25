package com.drillvpn

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private var connected = false
    private lateinit var status: TextView
    private lateinit var connectButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(9, 8, 24)
        window.navigationBarColor = Color.rgb(9, 8, 24)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 35)
            setBackgroundColor(Color.rgb(9, 8, 24))
        }

        fun text(value: String, size: Float, color: Int): TextView {
            return TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
            }
        }

        root.addView(text("DRILL VPN", 34f, Color.WHITE))
        root.addView(text("ROW! ROW! FIGHT THE POWER!", 12f, Color.GREEN))

        val drill = text("✥", 100f, Color.rgb(80, 255, 100))
        root.addView(drill)

        root.addView(text("GIGA DRILL", 25f, Color.rgb(80, 255, 100)))
        root.addView(text("Выбери регион подключения", 16f, Color.LTGRAY))

        val regions = Spinner(this)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("Автоматически", "Германия", "Нидерланды",
                "Финляндия", "США", "Япония")
        )
        regions.adapter = adapter
        root.addView(regions)

        status = text("● НЕ ПОДКЛЮЧЕНО", 16f, Color.RED)
        root.addView(status)

        connectButton = Button(this).apply {
            text = "ПОДКЛЮЧИТЬСЯ"
            textSize = 18f
            setOnClickListener {
                connected = !connected
                updateStatus(drill)
            }
        }

        root.addView(connectButton)
        root.addView(text("DRILL VPN • VERSION 0.1.0", 11f, Color.GRAY))

        setContentView(root)
    }

    private fun updateStatus(drill: TextView) {
        if (connected) {
            status.text = "● DEMO MODE"
            status.setTextColor(Color.YELLOW)
            connectButton.text = "DISCONNECT"
            drill.animate().rotationBy(1080f).setDuration(1200).start()
        } else {
            status.text = "● НЕ ПОДКЛЮЧЕНО"
            status.setTextColor(Color.RED)
            connectButton.text = "ПОДКЛЮЧИТЬСЯ"
            drill.animate().cancel()
            drill.rotation = 0f
        }
    }
}
