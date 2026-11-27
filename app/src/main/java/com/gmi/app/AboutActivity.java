package com.gmi.app;

import android.os.Bundle;

public class AboutActivity extends BaseActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        setTitle(R.string.menu_about);
    }

    @Override
    public boolean onSupportNavigateUp() { finish(); return true; }
}