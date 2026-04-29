package com.google.android.material.transition;

import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
interface FitModeEvaluator {
    void applyMask(RectF rectF, float f11, FitModeResult fitModeResult);

    FitModeResult evaluate(float f11, float f12, float f13, float f14, float f15, float f16, float f17);

    boolean shouldMaskStartBounds(FitModeResult fitModeResult);
}
