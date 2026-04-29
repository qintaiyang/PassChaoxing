package com.fanzhou.loader;

import android.view.View;
import com.nostra13.universalimageloader.core.display.FadeInBitmapDisplayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FadeInImageDisplayer implements ImageDisplayer {
    private int durationMillis;

    public int getDurationMillis() {
        return this.durationMillis;
    }

    public void setDurationMillis(int durationMillis) {
        this.durationMillis = durationMillis;
    }

    public FadeInImageDisplayer(int durationMillis) {
        this.durationMillis = durationMillis;
    }

    public static void animate(View imageView, int durationMillis) {
        FadeInBitmapDisplayer.animate(imageView, durationMillis);
    }
}
