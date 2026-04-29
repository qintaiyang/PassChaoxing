package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {
    S spec;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ActiveIndicator {

        @ColorInt
        int color;

        @FloatRange(from = 0.0d, m969to = 1.0d)
        float endFraction;

        @Px
        int gapSize;

        @FloatRange(from = 0.0d, m969to = 1.0d)
        float startFraction;
    }

    public abstract void adjustCanvas(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = -1.0d, m969to = 1.0d) float f11, boolean z11, boolean z12);

    public abstract void drawStopIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12);

    public abstract void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull ActiveIndicator activeIndicator, @IntRange(from = 0, m970to = 255) int i11);

    public abstract void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, m969to = 1.0d) float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12, @ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12, @Px int i13);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();

    public void validateSpecAndAdjustCanvas(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = 0.0d, m969to = 1.0d) float f11, boolean z11, boolean z12) {
        this.spec.validateSpec();
        adjustCanvas(canvas, rect, f11, z11, z12);
    }

    public DrawingDelegate(S s11) {
        this.spec = s11;
    }
}
