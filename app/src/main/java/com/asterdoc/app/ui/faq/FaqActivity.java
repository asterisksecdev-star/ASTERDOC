package com.asterdoc.app.ui.faq;

import android.content.Context;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.asterdoc.app.R;
import com.asterdoc.app.ads.AdManager;
import com.asterdoc.app.util.LocaleHelper;
import com.google.android.gms.ads.AdView;
import com.google.android.material.appbar.MaterialToolbar;

public class FaqActivity extends AppCompatActivity {

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }

    private AdView bannerAdView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        androidx.activity.EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_faq);

        android.view.View rootView = findViewById(R.id.layoutFaqRoot);
        if (rootView != null) {
            androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(rootView, (v, windowInsets) -> {
                androidx.core.graphics.Insets insets = windowInsets.getInsets(androidx.core.view.WindowInsetsCompat.Type.systemBars());
                v.setPadding(insets.left, insets.top, insets.right, insets.bottom);
                return windowInsets;
            });
        }

        MaterialToolbar toolbar = findViewById(R.id.toolbarFaq);
        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(v -> finish());
        }

        bannerAdView = AdManager.loadBannerAd(this, findViewById(R.id.adContainer));
    }

    @Override
    protected void onPause() {
        super.onPause();
        AdManager.pauseAd(bannerAdView);
    }

    @Override
    protected void onResume() {
        super.onResume();
        AdManager.resumeAd(bannerAdView);
    }

    @Override
    protected void onDestroy() {
        if (bannerAdView != null) {
            AdManager.destroyAd(bannerAdView);
            bannerAdView = null;
        }
        super.onDestroy();
    }
}

