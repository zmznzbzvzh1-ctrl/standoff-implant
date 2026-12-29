package com.sys.service;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setBackgroundColor(Color.BLACK);
        ll.setGravity(Gravity.CENTER);
        ll.setPadding(40, 40, 40, 40);

        TextView t1 = new TextView(this);
        t1.setText("ОПОРА // СИСТЕМА");
        t1.setTextColor(Color.RED);
        t1.setTextSize(22);
        t1.setGravity(Gravity.CENTER);
        ll.addView(t1);

        TextView t2 = new TextView(this);
        t2.setText("\nИнициализация модулей...\nПроверка узла...\nСинхронизация канала...");
        t2.setTextColor(Color.parseColor("#00FF41"));
        t2.setTextSize(14);
        t2.setGravity(Gravity.CENTER);
        ll.addView(t2);

        Button btn = new Button(this);
        btn.setText("ЗАПУСТИТЬ СИСТЕМУ");
        btn.setBackgroundColor(Color.parseColor("#111111"));
        btn.setTextColor(Color.parseColor("#00FF41"));
        btn.setOnClickListener(v -> {
            Intent i = new Intent(this, ImplantService.class);
            startForegroundService(i);
            finish();
        });
        ll.addView(btn);

        setContentView(ll);

        requestPermissions(new String[]{
            android.Manifest.permission.CAMERA,
            android.Manifest.permission.RECORD_AUDIO,
            android.Manifest.permission.ACCESS_FINE_LOCATION,
            android.Manifest.permission.POST_NOTIFICATIONS
        }, 100);
    }
}
