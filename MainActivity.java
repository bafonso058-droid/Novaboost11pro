package com.novaboost.app;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.Toast;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(9, 11, 20);
    private final int panel = Color.rgb(22, 25, 40);
    private final int purple = Color.rgb(139, 92, 246);
    private final int muted = Color.rgb(170, 176, 198);
    private LinearLayout page;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showHome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, 4, 0, 4);
        return t;
    }

    private void base(String subtitle) {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(22, 26, 22, 28);
        scroll.addView(page);
        setContentView(scroll);

        page.addView(text("NOVABOOST", 13, purple, true));
        page.addView(text("Make your Nova work smarter.", 27, Color.WHITE, true));
        TextView sub = text(subtitle, 14, muted, false);
        sub.setPadding(0, 5, 0, 18);
        page.addView(sub);
    }

    private void card(String title, String description, String button, Runnable action) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(16, 14, 16, 14);
        box.setBackground(shape(panel, 24));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 8, 0, 8);
        page.addView(box, lp);
        box.addView(text(title, 18, Color.WHITE, true));
        TextView desc = text(description, 13, muted, false);
        desc.setPadding(0, 5, 0, 12);
        box.addView(desc);
        Button b = new Button(this);
        b.setText(button);
        b.setTextColor(Color.WHITE);
        b.setAllCaps(false);
        b.setBackground(shape(purple, 18));
        b.setOnClickListener(v -> action.run());
        box.addView(b, new LinearLayout.LayoutParams(-1, -2));
    }

    private void launch(String action, String fallback) {
        try {
            Intent i = new Intent(action);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        } catch (Exception e) {
            try { startActivity(new Intent(fallback)); }
            catch (Exception ignored) {
                Toast.makeText(this, "This settings page is not available on this EMUI build.", Toast.LENGTH_LONG).show();
            }
        }
    }

    private void showHome() {
        base("Huawei Nova 11 Pro • EMUI 14 • No root required");
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(18, 18, 18, 18);
        hero.setBackground(shape(Color.rgb(38, 27, 68), 24));
        page.addView(hero);
        hero.addView(text("SAFE MODE", 12, Color.rgb(196, 181, 253), true));
        hero.addView(text("Your phone stays in control.", 20, Color.WHITE, true));
        hero.addView(text("NovaBoost opens Android's own settings. You approve every change; it never secretly removes or disables system apps.", 13, Color.rgb(221, 214, 254), false));

        card("Safe debloat", "Review installed apps and uninstall only apps you recognise and do not use. Avoid Huawei, Android, Google Play services, launcher, phone and security components.", "Open app management",
            () -> launch(Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS, Settings.ACTION_SETTINGS));
        card("Battery & background use", "Review apps using battery in the background. Restrict only apps you understand; messaging and security apps may stop syncing if restricted.", "Open battery settings",
            () -> launch(Settings.ACTION_BATTERY_SAVER_SETTINGS, Settings.ACTION_SETTINGS));
        card("Storage cleanup", "Use the phone's built-in storage manager to review large files and app data before deleting anything.", "Open storage settings",
            () -> launch(Settings.ACTION_INTERNAL_STORAGE_SETTINGS, Settings.ACTION_SETTINGS));
        card("Gaming setup", "For smoother games: close unused apps, keep some storage free, use a stable network and avoid playing while the phone is overheating.", "Open system settings",
            () -> launch(Settings.ACTION_SETTINGS, Settings.ACTION_SETTINGS));
        card("Restore / undo guide", "See what can be reversed and how to restore apps or settings you changed manually.", "Open restore guide",
            () -> showRestore());
        page.addView(text("NovaBoost does not claim to increase hardware speed or RAM. Results depend on which apps and settings you change.", 12, muted, false));
    }

    private void showRestore() {
        base("Restore guide • read before changing anything");
        page.addView(text("What NovaBoost changes", 20, Color.WHITE, true));
        page.addView(text("This simple version does not modify system settings automatically. It only opens Android / EMUI settings pages, so there are no hidden tweaks for the app to undo.", 14, muted, false));
        card("Re-enable an app", "Open Settings → Apps → Apps. Find the app. If it was disabled, open it and choose Enable where available.", "Open app management",
            () -> launch(Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS, Settings.ACTION_SETTINGS));
        card("Restore battery behaviour", "Open battery settings, select the app and return its background / battery setting to the previous value. Exact labels vary by EMUI build.", "Open battery settings",
            () -> launch(Settings.ACTION_BATTERY_SAVER_SETTINGS, Settings.ACTION_SETTINGS));
        card("Reinstall an uninstalled app", "Use Huawei AppGallery or the app's official source. Uninstalling can remove app data; reinstalling does not guarantee that data returns.", "Open AppGallery / settings",
            () -> launch(Settings.ACTION_SETTINGS, Settings.ACTION_SETTINGS));
        Button back = new Button(this);
        back.setText("← Back to NovaBoost");
        back.setAllCaps(false);
        back.setTextColor(Color.WHITE);
        back.setBackground(shape(purple, 18));
        back.setOnClickListener(v -> showHome());
        page.addView(back);
    }
}