package com.layar.kecerahan;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root, panel;
    TextView label;
    int warna = Color.WHITE;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);

        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.CENTER);
        panel.setPadding(48, 48, 48, 48);

        label = new TextView(this);
        label.setTextSize(20);
        label.setGravity(Gravity.CENTER);

        SeekBar bar = new SeekBar(this);
        bar.setMax(100);
        bar.setProgress(100);
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) { setKecerahan(p); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });

        Button putih = new Button(this);
        putih.setText("Layar Putih");
        putih.setOnClickListener(v -> setWarna(Color.WHITE));

        Button coklat = new Button(this);
        coklat.setText("Layar Coklat");
        coklat.setOnClickListener(v -> setWarna(0xFF5D4037));

        Button sembunyi = new Button(this);
        sembunyi.setText("Sembunyikan panel (ketuk layar untuk muncul)");
        sembunyi.setOnClickListener(v -> panel.setVisibility(View.GONE));

        root.setOnClickListener(v -> panel.setVisibility(View.VISIBLE));

        panel.addView(label);
        panel.addView(bar, new LinearLayout.LayoutParams(-1, -2));
        panel.addView(putih);
        panel.addView(coklat);
        panel.addView(sembunyi);
        root.addView(panel, new LinearLayout.LayoutParams(-1, -2));
        setContentView(root);

        setWarna(Color.WHITE);
        setKecerahan(100);
    }

    void setKecerahan(int p) {
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.screenBrightness = Math.max(0.01f, p / 100f);
        getWindow().setAttributes(lp);
        label.setText("Kecerahan: " + p + "%");
    }

    void setWarna(int c) {
        warna = c;
        root.setBackgroundColor(c);
        label.setTextColor(c == Color.WHITE ? Color.BLACK : Color.WHITE);
    }
}
