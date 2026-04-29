package com.google.android.material.internal;

import androidx.annotation.FloatRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class FadeThroughUtils {
    static final float THRESHOLD_ALPHA = 0.5f;

    public static void calculateFadeOutAndInAlphas(@FloatRange(from = 0.0d, m969to = 1.0d) float f11, float[] fArr) {
        if (f11 <= 0.5f) {
            fArr[0] = 1.0f - (f11 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f11 * 2.0f) - 1.0f;
        }
    }

    private FadeThroughUtils() {
    }
}
