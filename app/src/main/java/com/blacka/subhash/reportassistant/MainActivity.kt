package com.blacka.subhash.reportassistant

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var profileInput: EditText
    private lateinit var evidenceInput: EditText
    private lateinit var statusText: TextView
    private lateinit var startButton: Button
    private lateinit var stopButton: Button
    private var running = false

    private val bg = Color.rgb(15, 18, 27)
    private val panel = Color.rgb(27, 32, 45)
    private val white = Color.rgb(245, 247, 250)
    private val muted = Color.rgb(166, 177, 196)
    private val accent = Color.rgb(99, 102, 241)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(24))
        }
        scroll.addView(content)

        content.addView(TextView(this).apply {
            text = "TIKTOK"
            textSize = 13f
            letterSpacing = 0.22f
            setTextColor(Color.rgb(129, 140, 248))
        })
        content.addView(TextView(this).apply {
            text = "REPORT ASSISTANT"
            textSize = 27f
            setTextColor(white)
            setPadding(0, dp(4), 0, dp(2))
            setTypeface(null, android.graphics.Typeface.BOLD)
        })
        content.addView(TextView(this).apply {
            text = "Developed by Blacka + Subhash"
            textSize = 14f
            setTextColor(muted)
        })

        content.addView(sectionLabel("TIKTOK PROFILE LINK"))
        profileInput = EditText(this).apply {
            hint = "https://www.tiktok.com/@username"
            setHintTextColor(muted)
            setTextColor(white)
            textSize = 14f
            isSingleLine = true
            setPadding(dp(14), dp(12), dp(14), dp(12))
            setBackgroundColor(panel)
        }
        content.addView(profileInput, matchWrap())

        content.addView(sectionLabel("EVIDENCE / REASON (OPTIONAL)"))
        evidenceInput = EditText(this).apply {
            hint = "Describe the specific content or behavior that may violate TikTok rules."
            setHintTextColor(muted)
            setTextColor(white)
            textSize = 14f
            minLines = 3
            gravity = Gravity.TOP
            setPadding(dp(14), dp(12), dp(14), dp(12))
            setBackgroundColor(panel)
        }
        content.addView(evidenceInput, matchWrap())

        val buttons = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, dp(6))
        }
        startButton = Button(this).apply {
            text = "START"
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(accent)
            setOnClickListener { startReview() }
        }
        stopButton = Button(this).apply {
            text = "STOP"
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(Color.rgb(65, 72, 89))
            isEnabled = false
            setOnClickListener { stopReview() }
        }
        buttons.addView(startButton, LinearLayout.LayoutParams(0, dp(50), 1f).apply {
            marginEnd = dp(8)
        })
        buttons.addView(stopButton, LinearLayout.LayoutParams(0, dp(50), 1f).apply {
            marginStart = dp(8)
        })
        content.addView(buttons)

        content.addView(sectionLabel("PROCESS STATUS"))
        statusText = TextView(this).apply {
            text = "●  Ready — waiting to start"
            textSize = 15f
            setTextColor(Color.rgb(74, 222, 128))
            setPadding(dp(14), dp(16), dp(14), dp(16))
            setBackgroundColor(panel)
        }
        content.addView(statusText, matchWrap())

        val info = TextView(this).apply {
            text = "How it works\nStart validates the profile link and opens the profile for your review. You decide whether the account or content genuinely violates TikTok's rules, then submit a report yourself in TikTok. This app does not send automated, repeated, or bulk reports and cannot guarantee an account action."
            textSize = 13f
            setTextColor(muted)
            setLineSpacing(dp(4).toFloat(), 1f)
            setPadding(0, dp(18), 0, dp(10))
        }
        content.addView(info)

        val help = Button(this).apply {
            text = "OPEN TIKTOK REPORTING HELP"
            isAllCaps = false
            setTextColor(white)
            setBackgroundColor(panel)
            setOnClickListener {
                openUrl("https://support.tiktok.com/en/safety-hc/report-a-problem/report-a-user")
            }
        }
        content.addView(help, matchWrap())

        setContentView(scroll)
    }

    private fun startReview() {
        val url = profileInput.text.toString().trim()
        if (!isTikTokProfile(url)) {
            statusText.text = "●  Invalid link — paste a valid TikTok profile URL"
            statusText.setTextColor(Color.rgb(248, 113, 113))
            return
        }
        running = true
        startButton.isEnabled = false
        stopButton.isEnabled = true
        statusText.text = "●  Review started — opening TikTok profile"
        statusText.setTextColor(Color.rgb(74, 222, 128))

        AlertDialog.Builder(this)
            .setTitle("Review this account")
            .setMessage("Check the profile and relevant content. Only report specific, genuine violations. Reports must be submitted manually in TikTok.")
            .setNegativeButton("CANCEL") { _, _ -> stopReview() }
            .setPositiveButton("OPEN PROFILE") { _, _ ->
                openUrl(url)
                statusText.text = "●  In progress — review in TikTok; submit any report manually"
            }
            .show()
    }

    private fun stopReview() {
        running = false
        startButton.isEnabled = true
        stopButton.isEnabled = false
        statusText.text = "●  Stopped"
        statusText.setTextColor(muted)
    }

    private fun isTikTokProfile(value: String): Boolean {
        return try {
            val uri = Uri.parse(value)
            val host = uri.host?.lowercase() ?: return false
            (host == "tiktok.com" || host == "www.tiktok.com" || host == "m.tiktok.com") &&
                uri.path.orEmpty().startsWith("/@") &&
                uri.path.orEmpty().length > 2
        } catch (_: Exception) {
            false
        }
    }

    private fun openUrl(url: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (_: Exception) {
            statusText.text = "●  Could not open link on this device"
            statusText.setTextColor(Color.rgb(248, 113, 113))
        }
    }

    private fun sectionLabel(label: String): TextView = TextView(this).apply {
        text = label
        textSize = 11f
        letterSpacing = 0.08f
        setTextColor(muted)
        setPadding(0, dp(22), 0, dp(8))
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
