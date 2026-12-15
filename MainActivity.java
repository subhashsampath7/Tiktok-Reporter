package com.blacka.reportassistant;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.content.Context;
import android.widget.*;

public class MainActivity extends Activity {
    private EditText urlInput;
    private TextView status, history;
    private Button start, stop;
    private boolean running = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(12,12,16));
        getWindow().setNavigationBarColor(Color.rgb(12,12,16));
        getWindow().getDecorView().setSystemUiVisibility(0);
        buildUi();
    }

    private int dp(float v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        return t;
    }

    private void buildUi() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(24), dp(30), dp(24), dp(24));
        root.setBackgroundColor(Color.rgb(12,12,16));
        scroll.addView(root);
        setContentView(scroll);

        TextView brand = text("BLACKA", 30, Color.WHITE);
        brand.setTypeface(null, Typeface.BOLD);
        root.addView(brand);
        TextView sub = text("TIKTOK REPORT ASSISTANT", 12, Color.rgb(165,165,180));
        sub.setLetterSpacing(0.12f);
        root.addView(sub);

        TextView intro = text("Report responsibly", 23, Color.WHITE);
        intro.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams introLp = new LinearLayout.LayoutParams(-1, -2);
        introLp.topMargin = dp(36);
        root.addView(intro, introLp);
        TextView desc = text("Paste a TikTok profile link, open the profile, and follow TikTok's official reporting steps. This app does not send automated or mass reports.", 14, Color.rgb(185,185,195));
        desc.setLineSpacing(dp(4), 1f);
        LinearLayout.LayoutParams descLp = new LinearLayout.LayoutParams(-1, -2);
        descLp.topMargin = dp(8);
        root.addView(desc, descLp);

        TextView label = text("TIKTOK PROFILE URL", 12, Color.rgb(190,190,205));
        label.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(-1, -2);
        labelLp.topMargin = dp(28);
        root.addView(label, labelLp);

        urlInput = new EditText(this);
        urlInput.setSingleLine(true);
        urlInput.setTextSize(14);
        urlInput.setHint("https://www.tiktok.com/@username");
        urlInput.setHintTextColor(Color.rgb(120,120,132));
        urlInput.setTextColor(Color.WHITE);
        urlInput.setPadding(dp(14), 0, dp(14), 0);
        urlInput.setBackground(roundBg(Color.rgb(30,30,38), dp(12)));
        LinearLayout.LayoutParams inputLp = new LinearLayout.LayoutParams(-1, dp(54));
        inputLp.topMargin = dp(10);
        root.addView(urlInput, inputLp);

        start = button("START", Color.rgb(230,35,80));
        LinearLayout.LayoutParams startLp = new LinearLayout.LayoutParams(-1, dp(52));
        startLp.topMargin = dp(18);
        root.addView(start, startLp);

        stop = button("STOP", Color.rgb(45,45,55));
        stop.setEnabled(false);
        LinearLayout.LayoutParams stopLp = new LinearLayout.LayoutParams(-1, dp(52));
        stopLp.topMargin = dp(10);
        root.addView(stop, stopLp);

        TextView statusTitle = text("PROCESS STATUS", 12, Color.rgb(190,190,205));
        statusTitle.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams stLp = new LinearLayout.LayoutParams(-1, -2);
        stLp.topMargin = dp(28);
        root.addView(statusTitle, stLp);

        status = text("●  Ready — waiting to start", 14, Color.rgb(105,210,150));
        status.setPadding(dp(14), dp(16), dp(14), dp(16));
        status.setBackground(roundBg(Color.rgb(25,38,32), dp(12)));
        LinearLayout.LayoutParams statusLp = new LinearLayout.LayoutParams(-1, -2);
        statusLp.topMargin = dp(10);
        root.addView(status, statusLp);

        TextView note = text("HOW IT WORKS", 12, Color.rgb(190,190,205));
        note.setTypeface(null, Typeface.BOLD);
        LinearLayout.LayoutParams noteLp = new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(26);
        root.addView(note, noteLp);

        history = text("1. Paste a public TikTok profile URL.\n2. Press START to open the profile.\n3. Use TikTok's in-app Report option only when you believe a rule was violated.\n4. Press STOP to end this session.", 14, Color.rgb(185,185,195));
        history.setLineSpacing(dp(7), 1f);
        LinearLayout.LayoutParams histLp = new LinearLayout.LayoutParams(-1, -2);
        histLp.topMargin = dp(10);
        root.addView(history, histLp);

        TextView footer = text("Developed by Blacka  •  Version 1.0", 12, Color.rgb(110,110,125));
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footLp = new LinearLayout.LayoutParams(-1, -2);
        footLp.topMargin = dp(36);
        root.addView(footer, footLp);

        start.setOnClickListener(v -> begin());
        stop.setOnClickListener(v -> end());
    }

    private android.graphics.drawable.GradientDrawable roundBg(int color, int radius) {
        android.graphics.drawable.GradientDrawable d = new android.graphics.drawable.GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius); return d;
    }

    private Button button(String value, int color) {
        Button b = new Button(this);
        b.setText(value); b.setTextColor(Color.WHITE);
        b.setTextSize(14); b.setTypeface(null, Typeface.BOLD);
        b.setAllCaps(false);
        b.setBackground(roundBg(color, dp(12)));
        return b;
    }

    private void begin() {
        String link = urlInput.getText().toString().trim();
        Uri uri = Uri.parse(link);
        if (!(link.startsWith("https://www.tiktok.com/") || link.startsWith("https://vm.tiktok.com/") || link.startsWith("https://vt.tiktok.com/"))) {
            status.setText("●  Please enter a valid TikTok profile link");
            status.setTextColor(Color.rgb(255,170,100));
            return;
        }
        running = true;
        start.setEnabled(false); stop.setEnabled(true);
        status.setText("●  Opening TikTok profile…");
        status.setTextColor(Color.rgb(105,210,150));
        ((InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE))
                .hideSoftInputFromWindow(urlInput.getWindowToken(), 0);
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(intent);
            status.setText("●  Session active — complete any report manually in TikTok");
        } catch (Exception e) {
            status.setText("●  Could not open TikTok link. Check the URL or install TikTok.");
            status.setTextColor(Color.rgb(255,170,100));
            end();
        }
    }

    private void end() {
        running = false;
        start.setEnabled(true); stop.setEnabled(false);
        status.setText("●  Stopped — ready for another session");
        status.setTextColor(Color.rgb(105,210,150));
    }
}
