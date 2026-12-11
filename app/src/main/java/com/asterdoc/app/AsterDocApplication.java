package com.asterdoc.app;

import android.app.Application;
import androidx.appcompat.app.AppCompatDelegate;
import com.asterdoc.app.ads.AdManager;

public class AsterDocApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        // Initialize AdMob Mobile Ads SDK asynchronously
        AdManager.init(this);
    }
}
