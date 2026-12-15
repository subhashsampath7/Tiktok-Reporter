package com.blacka.subhash.reportassistant

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.net.Uri
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private val bg = Color.rgb(15, 18, 27)
    private val panel = Color.rgb(27, 32, 45)
    private val white = Color.rgb(245, 247, 250)
    private val muted = Color.rgb(166, 177, 196)
    private val accent = Color.rgb(99, 102, 241)
    private lateinit var urlInput: EditText
    private lateinit var status: TextView
    private lateinit var counter: TextView
    private lateinit var progress: ProgressBar
    private lateinit var start: Button
    private lateinit var stop: Button
    private lateinit var log: TextView

    private var running = false
    private var step = 0
    private val totalSteps = 5

    private val task = object : Runnable {
        override fun run() {
            if (!running) return
            step++
            counter.text = "Test events: $step / $totalSteps"
            progress.progress = step * 100 / totalSteps
            appendLog("Test event $step generated locally (simulation only).")
            if (step >= totalSteps) {
                running = false
                status.text = "● Completed — simulation finished"
                status.setTextColor(Color.rgb(74, 222, 128))
                start.isEnabled = true
                stop.isEnabled = false
                appendLog("Completed. No report was sent to TikTok.")
            } else {
                status.text = "● Running — test simulation"
                handler.postDelayed(this, 1200)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(26), dp(22), dp(24))
        }
        scroll.addView(page)

        page.addView(label("BLACKA + SUBHASH", 13f, Color.rgb(129, 140, 248), true))
        page.addView(label("REPORT AUTOMATION LAB", 25f, white, true))
        page.addView(label("Android automation learning project · Version 2.0", 13f, muted))
        page.addView(label("SAFE TEST MODE — this app simulates report workflow locally. It does not access TikTok reporting systems or submit reports.", 13f, Color.rgb(253, 186, 116)).apply {
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setBackgroundColor(panel)
        })

        page.addView(section("TIKTOK PROFILE LINK"))
        urlInput = EditText(this).apply {
            hint = "https://www.tiktok.com/@username"
            setHintTextColor(muted)
            setTextColor(white)
            textSize = 14f
            isSingleLine = true
            setPadding(dp(14), dp(12), dp(14), dp(12))
            setBackgroundColor(panel)
        }
        page.addView(urlInput, match())

        val buttons = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, dp(18), 0, dp(6))
        }
        start = Button(this).apply {
            text = "START"
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(accent)
            setOnClickListener { startSimulation() }
        }
        stop = Button(this).apply {
            text = "STOP"
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(Color.rgb(65, 72, 89))
            isEnabled = false
            setOnClickListener { stopSimulation() }
        }
        buttons.addView(start, LinearLayout.LayoutParams(0, dp(50), 1f).apply { marginEnd = dp(7) })
        buttons.addView(stop, LinearLayout.LayoutParams(0, dp(50), 1f).apply { marginStart = dp(7) })
        page.addView(buttons)

        page.addView(section("PROCESS STATUS"))
        status = label("● Ready — waiting to start", 15f, Color.rgb(74, 222, 128)).apply {
            setPadding(dp(12), dp(14), dp(12), dp(14))
            setBackgroundColor(panel)
        }
        page.addView(status, match())

        progress = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            progress = 0
        }
        page.addView(progress, match())
        counter = label("Test events: 0 / $totalSteps", 13f, muted)
        page.addView(counter)

        page.addView(section("ACTIVITY LOG"))
        log = label("No activity yet.", 13f, muted).apply {
            setPadding(dp(12), dp(12), dp(12), dp(12))
            setBackgroundColor(panel)
        }
        page.addView(log, match())

        page.addView(label(
            "Learning note: START runs five timed, local simulation events. STOP cancels the simulation. The profile URL is only validated and displayed in this test app; no account is reported, contacted, or acted upon.",
            12f, muted
        ).apply { setPadding(0, dp(18), 0, dp(8)) })

        setContentView(scroll)
    }

    private fun startSimulation() {
        val value = urlInput.text.toString().trim()
        if (!isTikTokProfile(value)) {
            status.text = "● Invalid TikTok profile URL"
            status.setTextColor(Color.rgb(248, 113, 113))
            return
        }
        if (running) return
        step = 0
        running = true
        progress.progress = 0
        counter.text = "Test events: 0 / $totalSteps"
        log.text = "Simulation started for $value\\n"
        status.text = "● Running — test simulation"
        status.setTextColor(Color.rgb(74, 222, 128))
        start.isEnabled = false
        stop.isEnabled = true
        appendLog("Profile URL format validated.")
        appendLog("Starting local test sequence.")
        handler.postDelayed(task, 1200)
    }

    private fun stopSimulation() {
        if (!running) return
        running = false
        handler.removeCallbacks(task)
        status.text = "● Stopped by user"
        status.setTextColor(muted)
        start.isEnabled = true
        stop.isEnabled = false
        appendLog("Simulation stopped. No report was sent to TikTok.")
    }

    private fun appendLog(message: String) {
        log.text = (log.text.toString() + "\\n" + message).takeLast(1800)
    }

    private fun isTikTokProfile(value: String): Boolean {
        return try {
            val uri = Uri.parse(value)
            val host = uri.host?.lowercase() ?: return false
            (host == "tiktok.com" || host == "www.tiktok.com" || host == "m.tiktok.com") &&
                uri.path.orEmpty().startsWith("/@") && uri.path.orEmpty().length > 2
        } catch (_: Exception) { false }
    }

    private fun section(text: String) = label(text, 11f, muted, true).apply {
        setPadding(0, dp(20), 0, dp(8))
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
            setLineSpacing(dp(3).toFloat(), 1f)
        }

    private fun match() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()

    override fun onDestroy() {
        running = false
        handler.removeCallbacks(task)
        super.onDestroy()
    }
}
