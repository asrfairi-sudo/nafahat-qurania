package com.nafahat.qurania

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val green = Color.rgb(9, 43, 34)
    private val gold = Color.rgb(212, 175, 55)
    private val cream = Color.rgb(248, 245, 232)
    private var tasbeehCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun baseColumn(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(22, 24, 22, 24)
        setBackgroundColor(green)
        layoutParams = ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
    }

    private fun title(text: String, size: Float = 25f): TextView = TextView(this).apply {
        this.text = text
        textSize = size
        setTextColor(gold)
        gravity = Gravity.CENTER
        setPadding(8, 14, 8, 14)
    }

    private fun actionButton(text: String, action: () -> Unit): Button = Button(this).apply {
        this.text = text
        setTextColor(green)
        setBackgroundColor(gold)
        textSize = 17f
        isAllCaps = false
        setOnClickListener { action() }
        val p = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        p.setMargins(0, 8, 0, 8)
        layoutParams = p
    }

    private fun showHome() {
        val column = baseColumn()
        column.addView(title("نفحات قرآنية", 30f))
        column.addView(title("رفيقك للقرآن والذكر", 16f).apply { setTextColor(cream) })
        column.addView(actionButton("القرآن الكريم") { showQuranInfo() })
        column.addView(actionButton("أذكار مختارة") { showAdhkar() })
        column.addView(actionButton("السبحة الإلكترونية") { showTasbeeh() })
        column.addView(actionButton("مواقيت الصلاة") {
            Toast.makeText(this, "سيتم إضافة المواقيت حسب موقعك وطريقة الحساب في تحديث قادم", Toast.LENGTH_LONG).show()
        })
        column.addView(actionButton("اتجاه القبلة") {
            Toast.makeText(this, "ميزة القبلة قيد التجهيز", Toast.LENGTH_SHORT).show()
        })
        column.addView(title("الإصدار التأسيسي 1.0.0", 13f).apply { setTextColor(cream) })
        setContentView(ScrollView(this).apply { addView(column) })
    }

    private fun showQuranInfo() {
        val column = baseColumn()
        column.addView(title("القرآن الكريم"))
        column.addView(title("قائمة السور تحتاج اتصالًا بالإنترنت في هذه النسخة التأسيسية.", 17f).apply { setTextColor(cream) })
        column.addView(actionButton("رجوع") { showHome() })
        setContentView(ScrollView(this).apply { addView(column) })
    }

    private fun showAdhkar() {
        val column = baseColumn()
        column.addView(title("أذكار مختارة"))
        val items = listOf(
            "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
            "أستغفر الله وأتوب إليه",
            "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير",
            "اللهم صل وسلم على نبينا محمد"
        )
        items.forEach { item -> column.addView(title(item, 19f).apply { setTextColor(cream) }) }
        column.addView(actionButton("رجوع") { showHome() })
        setContentView(ScrollView(this).apply { addView(column) })
    }

    private fun showTasbeeh() {
        val column = baseColumn()
        val counter = title("$tasbeehCount", 42f)
        column.addView(title("السبحة الإلكترونية"))
        column.addView(counter)
        column.addView(actionButton("تسبيح") { tasbeehCount++; counter.text = tasbeehCount.toString() })
        column.addView(actionButton("تصفير العداد") { tasbeehCount = 0; counter.text = "0" })
        column.addView(actionButton("رجوع") { showHome() })
        setContentView(ScrollView(this).apply { addView(column) })
    }
}
