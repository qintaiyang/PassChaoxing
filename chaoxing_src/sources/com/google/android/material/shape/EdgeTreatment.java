package com.google.android.material.shape;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EdgeTreatment {
    public boolean forceIntersection() {
        return false;
    }

    @Deprecated
    public void getEdgePath(float f11, float f12, @NonNull ShapePath shapePath) {
        getEdgePath(f11, f11 / 2.0f, f12, shapePath);
    }

    public void getEdgePath(float f11, float f12, float f13, @NonNull ShapePath shapePath) {
        shapePath.lineTo(f11, 0.0f);
    }
}
