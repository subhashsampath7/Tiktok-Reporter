package com.blacka.subhash.reportassistant

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(15, 18, 27)
    private val panel = Color.rgb(27, 32, 45)
    private val white = Color.rgb(245, 247, 250)
    private val muted = Color.rgb(166, 177, 196)
    private val accent = Color.rgb(99, 102, 241)
    private lateinit var urlInput: EditText
    private lateinit var evidenceInput: EditText
    private lateinit var reasonPicker: Spinner
    private lateinit var status: TextView
    private lateinit var draftView: TextView
    private lateinit var start: Button
    private lateinit var stop: Button
    private lateinit var copy: Button
    private lateinit var openProfile: Button
    private lateinit var markSubmitted: Button
    private var profileUrl: String? = null
    private var reportDraft: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this).apply { setBackgroundColor(bg) }
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(26), dp(22), dp(24))
        }
        scroll.addView(page)
        page.addView(label("BLACKA + SUBHASH", 13f, Color.rgb(129, 140, 248), true))
        page.addView(label("OFFICIAL REPORT ASSISTANT", 24f, white, true))
        page.addView(label("Guided TikTok reporting · Version 3.2", 13f, muted))
        page.addView(label(
            "QUICK REPORT WORKFLOW — START validates the profile, prepares and copies your report draft, then opens the TikTok profile. Review and submit the report yourself in TikTok. No reports are auto-submitted.",
            13f, Color.rgb(253, 186, 116)
        ).apply { setPadding(dp(12), dp(12), dp(12), dp(12)); setBackgroundColor(panel) })

        page.addView(section("TIKTOK PROFILE LINK"))
        urlInput = EditText(this).apply {
            hint = "https://www.tiktok.com/@username"
            setHintTextColor(muted); setTextColor(white); textSize = 14f
            isSingleLine = true; setPadding(dp(14), dp(12), dp(14), dp(12)); setBackgroundColor(panel)
        }
        page.addView(urlInput, match())

        page.addView(section("REPORT REASON"))
        val reasons = listOf("Select a reason…", "Impersonation", "Harassment or bullying", "Hate speech", "Scam or fraud", "Spam", "Violence or threats", "Self-harm or dangerous activities", "Other")
        reasonPicker = Spinner(this).apply {
            adapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_dropdown_item, reasons)
        }
        page.addView(reasonPicker, match())

        page.addView(section("FACTUAL EVIDENCE / DETAILS"))
        evidenceInput = EditText(this).apply {
            hint = "Describe what happened, where it appears, and why it may violate TikTok rules. Include specific examples; do not guess."
            setHintTextColor(muted); setTextColor(white); textSize = 14f
            minLines = 4; gravity = android.view.Gravity.TOP
            setPadding(dp(14), dp(12), dp(14), dp(12)); setBackgroundColor(panel)
        }
        page.addView(evidenceInput, match())

        start = actionButton("START — PREPARE REPORT", accent) { prepareReport() }
        page.addView(start, fullButton())
        status = label("● Ready — enter a profile and reviewable evidence", 14f, Color.rgb(74, 222, 128)).apply {
            setPadding(dp(12), dp(14), dp(12), dp(14)); setBackgroundColor(panel)
        }
        page.addView(status, match())

        page.addView(section("PREPARED REPORT DRAFT"))
        draftView = label("Your factual report draft will appear here.", 13f, muted).apply {
            setPadding(dp(12), dp(12), dp(12), dp(12)); setBackgroundColor(panel)
        }
        page.addView(draftView, match())

        copy = actionButton("COPY REPORT DRAFT", Color.rgb(55, 65, 81)) { copyDraft() }
        openProfile = actionButton("OPEN TIKTOK PROFILE", Color.rgb(55, 65, 81)) { openProfile() }
        markSubmitted = actionButton("I SUBMITTED THE REPORT", Color.rgb(22, 101, 52)) { markSubmitted() }
        stop = actionButton("STOP / CLEAR", Color.rgb(127, 29, 29)) { clearProcess() }
        listOf(copy, openProfile, markSubmitted, stop).forEach { it.isEnabled = false; page.addView(it, fullButton()) }

        page.addView(section("HOW TO SUBMIT IN TIKTOK"))
        page.addView(label(
            "1. Enter the profile, choose a reason, and describe specific evidence.\n2. Tap START — the app prepares and copies your draft, then opens the profile.\n3. In TikTok, open the profile menu (⋯ or Share) and choose Report.\n4. Select the matching reason, paste the copied draft where appropriate, review it, and submit only if accurate.\n5. Return here and tap I SUBMITTED THE REPORT to update the local status.\n\nThe final Submit action remains in TikTok and must be performed by you. TikTok decides whether its rules were violated.",
            13f, muted
        ).apply { setPadding(dp(12), dp(12), dp(12), dp(12)); setBackgroundColor(panel) })
        setContentView(scroll)
    }

    private fun prepareReport() {
        val raw = urlInput.text.toString().trim()
        val normalized = normalizeProfile(raw)
        if (normalized == null) { setStatus("● Invalid TikTok profile URL. Use https://www.tiktok.com/@username", true); return }
        val reason = reasonPicker.selectedItem?.toString().orEmpty()
        if (reason == "Select a reason…") { setStatus("● Select the most accurate report reason", true); return }
        val evidence = evidenceInput.text.toString().trim()
        if (evidence.length < 20) { setStatus("● Add at least 20 characters of specific, factual evidence", true); return }
        profileUrl = normalized
        reportDraft = "TikTok profile: $normalized\nReason: $reason\n\nEvidence / details:\n$evidence\n\nI am submitting this report because the content described above may violate TikTok's Community Guidelines. Please review the specific content and take any action you consider appropriate."
        draftView.text = reportDraft
        draftView.setTextColor(white)
        copy.isEnabled = true; openProfile.isEnabled = true; markSubmitted.isEnabled = true; stop.isEnabled = true
        // Convenience automation: copy the prepared draft and open the profile.
        // The app intentionally leaves TikTok's final Submit action to the user.
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("TikTok report draft", reportDraft))
        setStatus("● Draft copied automatically — opening TikTok profile", false)
        openProfile()
    }

    private fun copyDraft() {
        val draft = reportDraft ?: return
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("TikTok report draft", draft))
        setStatus("● Draft copied. Paste it into TikTok's report form.", false)
    }

    private fun openProfile() {
        val url = profileUrl ?: return
        try { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
        catch (_: Exception) { setStatus("● Could not open a browser for this profile", true) }
    }

    private fun markSubmitted() {
        if (reportDraft == null) return
        android.app.AlertDialog.Builder(this)
            .setTitle("Confirm report status")
            .setMessage("Did you submit this report in TikTok? This only updates the status shown in this app.")
            .setNegativeButton("Not yet", null)
            .setPositiveButton("Yes, I submitted it") { _, _ ->
                setStatus("● Marked submitted by you — local status only", false)
            }
            .show()
    }

    private fun clearProcess() {
        profileUrl = null; reportDraft = null
        urlInput.text.clear(); evidenceInput.text.clear(); reasonPicker.setSelection(0)
        draftView.text = "Your factual report draft will appear here."; draftView.setTextColor(muted)
        copy.isEnabled = false; openProfile.isEnabled = false; markSubmitted.isEnabled = false; stop.isEnabled = false
        setStatus("● Stopped — draft and current process cleared", false)
    }

    private fun normalizeProfile(value: String): String? {
        return try {
            val candidate = if (value.startsWith("http://") || value.startsWith("https://")) value else "https://$value"
            val uri = Uri.parse(candidate)
            val host = uri.host?.lowercase() ?: return null
            val path = uri.path.orEmpty()
            if (host in listOf("tiktok.com", "www.tiktok.com", "m.tiktok.com") && path.startsWith("/@") && path.length > 2) {
                "https://www.tiktok.com$path"
            } else null
        } catch (_: Exception) { null }
    }

    private fun setStatus(message: String, error: Boolean) {
        status.text = message
        status.setTextColor(if (error) Color.rgb(248, 113, 113) else Color.rgb(74, 222, 128))
    }
    private fun actionButton(textValue: String, color: Int, action: () -> Unit) = Button(this).apply {
        text = textValue; isAllCaps = false; setTextColor(white); setBackgroundColor(color); setOnClickListener { action() }
    }
    private fun fullButton() = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(50)).apply { topMargin = dp(8) }
    private fun section(text: String) = label(text, 11f, muted, true).apply { setPadding(0, dp(20), 0, dp(8)) }
    private fun label(text: String, size: Float, color: Int, bold: Boolean = false) = TextView(this).apply {
        this.text = text; textSize = size; setTextColor(color)
        if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
        setLineSpacing(dp(3).toFloat(), 1f)
    }
    private fun match() = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
