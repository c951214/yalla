package com.c9voiceparty.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val gold = Color.rgb(214, 173, 85)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 42, 28, 28)
            setBackgroundColor(Color.rgb(23, 19, 33))
        }
        fun heading(text: String, size: Float, color: Int = Color.WHITE) {
            root.addView(TextView(this).apply { this.text = text; textSize = size; setTextColor(color); gravity = Gravity.CENTER; setPadding(0, 12, 0, 12) })
        }
        fun section(label: String) {
            root.addView(Button(this).apply {
                text = label
                textSize = 16f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(64, 48, 83))
                isAllCaps = false
                setOnClickListener { heading("$label\nاس ماڈیول کے لیے backend اور مکمل implementation درکار ہے۔", 15f, gold) }
                val p = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 58)
                p.setMargins(0, 7, 0, 7)
                layoutParams = p
            })
        }
        heading("C9 VOICE PARTY", 28f, gold)
        heading("Online Games • Voice Rooms • Friends", 14f)
        heading("شروع کریں", 19f, gold)
        listOf("Voice Rooms", "Friends & Private Chat", "Ludo Games", "Domino & Jackaroo", "Gifts & Store", "Royal & VIP", "Recharge & Purchases", "Daily Rewards", "My Profile", "Settings & Help").forEach(::section)
        heading("Prototype build — online services ابھی connect نہیں ہیں", 12f, gold)
        scroll.addView(root)
        setContentView(scroll)
    }
}
