package com.chaoxing.mobile.study.home.mainpage.view.banner.transformer;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AlphaPageTransformer implements ViewPager2.PageTransformer {

    /* renamed from: a */
    public float f82329a;

    @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
    public void transformPage(@NonNull View view, float position) {
        float f11;
        float f12;
        if (position < -1.0f) {
            view.setAlpha(this.f82329a);
            return;
        }
        if (position > 1.0f) {
            view.setAlpha(this.f82329a);
            return;
        }
        if (position < 0.0f) {
            f11 = this.f82329a;
            f12 = (1.0f - f11) * (position + 1.0f);
        } else {
            f11 = this.f82329a;
            f12 = (1.0f - f11) * (1.0f - position);
        }
        view.setAlpha(f11 + f12);
    }

    public AlphaPageTransformer(float minAlpha) {
        this.f82329a = minAlpha;
    }
}
