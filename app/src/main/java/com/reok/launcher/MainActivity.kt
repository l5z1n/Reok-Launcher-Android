
package com.reok.launcher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(9, 11, 15)
    private val surface = Color.rgb(21, 25, 34)
    private val blue = Color.rgb(39, 135, 245)
    private val white = Color.WHITE
    private val muted = Color.rgb(145, 155, 172)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(30))
        }

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)

        // Header
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "REOK"
            textSize = 27f
            setTextColor(blue)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "  LAUNCHER"
            textSize = 11f
            setTextColor(muted)
            typeface = Typeface.DEFAULT_BOLD
        }

        header.addView(logo)
        header.addView(subtitle)
        content.addView(header)

        addSpace(content, 30)

        // Welcome
        addText(content, "YOUR GAME. YOUR RULES.", 12f, blue, true)
        addSpace(content, 8)
        addText(content, "Minecraft Java", 30f, white, true)
        addText(content, "A better way to play.", 15f, muted, false)

        addSpace(content, 26)

        // Version card
        val versionCard = card()
        val versionLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
        }

        addText(versionLayout, "GAME VERSION", 11f, muted, true)
        addSpace(versionLayout, 12)

        val versions = arrayOf(
            "1.21.11",
            "1.21.10",
            "1.21.4",
            "1.20.1",
            "1.19.4",
            "1.18.2"
        )

        val versionPicker = Spinner(this)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            versions
        )
        versionPicker.adapter = adapter
        versionPicker.setSelection(0)
        versionLayout.addView(versionPicker)

        versionCard.addView(versionLayout)
        content.addView(versionCard)

        addSpace(content, 18)

        // Play button
        val play = TextView(this).apply {
            text = "PLAY  →"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(white)
            typeface = Typeface.DEFAULT_BOLD
            background = rounded(blue, 16)
            setPadding(0, dp(17), 0, dp(17))
        }

        content.addView(play)
        addSpace(content, 28)

        // Performance section
        addText(content, "PERFORMANCE", 18f, white, true)
        addSpace(content, 12)

        val performance = card()
        val perfLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
        }

        addText(perfLayout, "RAM ALLOCATION", 11f, muted, true)
        addSpace(perfLayout, 8)
        addText(perfLayout, "2048 MB", 23f, blue, true)

        val ram = SeekBar(this).apply {
            max = 6144
            progress = 2048
            progressTintList =
                android.content.res.ColorStateList.valueOf(blue)
            thumbTintList =
                android.content.res.ColorStateList.valueOf(blue)
        }
        perfLayout.addView(ram)

        addSpace(perfLayout, 18)
        addText(perfLayout, "Performance settings coming soon", 13f, muted, false)

        performance.addView(perfLayout)
        content.addView(performance)

        addSpace(content, 24)

        // Tools
        addText(content, "YOUR LIBRARY", 18f, white, true)
        addSpace(content, 12)

        val tools = arrayOf(
            "MODS" to "Manage your modifications",
            "ACCOUNTS" to "Manage your game accounts",
            "SERVERS" to "Play with your friends",
            "CONTROLS" to "Customize touch controls"
        )

        for ((title, description) in tools) {
            val item = card()
            val box = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(18), dp(16), dp(18), dp(16))
            }
            addText(box, title, 14f, white, true)
            addSpace(box, 5)
            addText(box, description, 12f, muted, false)
            item.addView(box)
            content.addView(item)
            addSpace(content, 10)
        }

        addSpace(content, 20)
        addText(content, "REOK LAUNCHER  •  VERSION 1.0", 10f, muted, true)
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(surface, 18)
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun addText(
        parent: LinearLayout,
        value: String,
        size: Float,
        color: Int,
        bold: Boolean
    ) {
        val text = TextView(this).apply {
            this.text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }
        parent.addView(text)
    }

    private fun addSpace(parent: LinearLayout, height: Int) {
        parent.addView(View(this), LinearLayout.LayoutParams(
            1, dp(height)
        ))
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
