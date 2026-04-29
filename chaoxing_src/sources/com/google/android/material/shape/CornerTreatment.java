package com.google.android.material.shape;

import android.graphics.RectF;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CornerTreatment {
    @Deprecated
    public void getCornerPath(float f11, float f12, @NonNull ShapePath shapePath) {
    }

    public void getCornerPath(@NonNull ShapePath shapePath, float f11, float f12, float f13) {
        getCornerPath(f11, f12, shapePath);
    }

    public void getCornerPath(@NonNull ShapePath shapePath, float f11, float f12, @NonNull RectF rectF, @NonNull CornerSize cornerSize) {
        getCornerPath(shapePath, f11, f12, cornerSize.getCornerSize(rectF));
    }
}
