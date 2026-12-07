package com.tiktokbubs;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;

/**
 * Intentionally blank installable activity.
 * The app renders no controls, text, bubbles, or visible UI.
 */
public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);

        View blank = new View(this);
        blank.setBackgroundColor(Color.BLACK);
        setContentView(blank);
    }
}
