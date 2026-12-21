package com.gamebooster.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(8, 8, 11);
    private final int PANEL = Color.rgb(24, 24, 30);
    private final int RED = Color.rgb(255, 40, 55);
    private final int WHITE = Color.WHITE;
    private final int MUTED = Color.rgb(165, 165, 175);

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        showHome();
    }

    private GradientDrawable shape(int color, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(18));
        if (strokeColor != 0) d.setStroke(dp(1), strokeColor);
        return d;
    }

    private int dp(int v) {
        return (int)(v * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout vertical() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private void showHome() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);
        LinearLayout page = vertical();
        page.setPadding(dp(18), dp(28), dp(18), dp(24));
        scroll.addView(page);

        TextView top = text("GAME BOOSTER", 23, WHITE, true);
        top.setGravity(Gravity.CENTER);
        page.addView(top);

        TextView brand = text("♛  RHST", 13, Color.rgb(255, 202, 55), true);
        brand.setGravity(Gravity.CENTER);
        brand.setPadding(0, dp(5), 0, dp(18));
        page.addView(brand);

        LinearLayout hero = vertical();
        hero.setGravity(Gravity.CENTER);
        hero.setPadding(dp(16), dp(20), dp(16), dp(20));
        hero.setBackground(shape(Color.rgb(30, 12, 17), RED));
        page.addView(hero, matchWrap());

        TextView mark = text("🎮", 42, WHITE, true);
        mark.setGravity(Gravity.CENTER);
        hero.addView(mark);
        TextView title = text("Game Booster", 25, WHITE, true);
        title.setGravity(Gravity.CENTER);
        hero.addView(title);
        TextView sub = text("Play Smooth • Win More", 13, MUTED, false);
        sub.setGravity(Gravity.CENTER);
        hero.addView(sub);

        TextView ready = text("GAME TOOLS", 15, WHITE, true);
        ready.setPadding(0, dp(22), 0, dp(10));
        page.addView(ready);

        LinearLayout stats = new LinearLayout(this);
        stats.setOrientation(LinearLayout.HORIZONTAL);
        page.addView(stats, matchWrap());
        addStat(stats, "FPS", "—", "Device support needed");
        addStat(stats, "RAM", "—", "Live data later");
        addStat(stats, "PING", "—", "Network test later");

        Button launch = button("OPEN GAME TOOLS");
        LinearLayout.LayoutParams bp = matchWrap();
        bp.topMargin = dp(18);
        page.addView(launch, bp);
        launch.setOnClickListener(v -> showTools());

        Button panel = button("SIDE MENU PREVIEW");
        LinearLayout.LayoutParams p2 = matchWrap();
        p2.topMargin = dp(10);
        page.addView(panel, p2);
        panel.setOnClickListener(v -> showSidePanelPreview());

        TextView note = text("RHST logo: small brand mark placeholder. Replace with your original logo asset in the next step.", 11, MUTED, false);
        note.setPadding(dp(4), dp(18), dp(4), 0);
        note.setGravity(Gravity.CENTER);
        page.addView(note);

        setContentView(scroll);
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(WHITE);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setBackground(shape(Color.rgb(120, 12, 25), RED));
        return b;
    }

    private void addStat(LinearLayout parent, String name, String value, String hint) {
        LinearLayout card = vertical();
        card.setPadding(dp(9), dp(12), dp(9), dp(12));
        card.setBackground(shape(PANEL, Color.rgb(65, 65, 75)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(105), 1);
        lp.setMargins(dp(3), 0, dp(3), 0);
        parent.addView(card, lp);
        TextView a = text(name, 12, MUTED, true);
        a.setGravity(Gravity.CENTER);
        card.addView(a);
        TextView b = text(value, 22, RED, true);
        b.setGravity(Gravity.CENTER);
        card.addView(b);
        TextView c = text(hint, 9, MUTED, false);
        c.setGravity(Gravity.CENTER);
        card.addView(c);
    }

    private void showTools() {
        String[] items = {"Performance Monitor", "Network Optimizer", "Display & Vibration", "Screenshot / Recording", "Floating Apps"};
        new AlertDialog.Builder(this)
            .setTitle("Game Tools")
            .setItems(items, (dialog, which) ->
                Toast.makeText(this, items[which] + " — next development step", Toast.LENGTH_SHORT).show())
            .setNegativeButton("Close", null)
            .show();
    }

    private void showSidePanelPreview() {
        LinearLayout panel = vertical();
        panel.setPadding(dp(18), dp(14), dp(18), dp(14));
        panel.setBackground(shape(Color.rgb(15, 15, 20), RED));
        TextView heading = text("GAME BOOSTER  •  RHST", 16, WHITE, true);
        panel.addView(heading);
        String[] rows = {
            "Performance     FPS —",
            "Network          Ping —",
            "Display Filter   Natural",
            "Vibration        Settings",
            "Screenshot",
            "Screen Record",
            "Floating Apps",
            "Settings"
        };
        for (String row : rows) {
            TextView item = text("   " + row, 14, WHITE, false);
            item.setPadding(0, dp(11), 0, dp(11));
            panel.addView(item);
        }
        new AlertDialog.Builder(this)
            .setView(panel)
            .setPositiveButton("Close", null)
            .show();
    }
}
