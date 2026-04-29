package com.google.android.material.canvas;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CanvasCompat {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface CanvasOperation {
        void run(@NonNull Canvas canvas);
    }

    public static int saveLayerAlpha(@NonNull Canvas canvas, @Nullable RectF rectF, int i11) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(rectF, i11) : canvas.saveLayerAlpha(rectF, i11, 31);
    }

    private CanvasCompat() {
    }

    public static int saveLayerAlpha(@NonNull Canvas canvas, float f11, float f12, float f13, float f14, int i11) {
        if (Build.VERSION.SDK_INT > 21) {
            return canvas.saveLayerAlpha(f11, f12, f13, f14, i11);
        }
        return canvas.saveLayerAlpha(f11, f12, f13, f14, i11, 31);
    }
}
