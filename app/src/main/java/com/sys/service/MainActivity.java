package com.sys.service;

import android.app.Activity;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        startService(new android.content.Intent(this, ImplantService.class));
        finish();
    }
}
