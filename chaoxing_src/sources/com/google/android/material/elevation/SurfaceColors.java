package com.google.android.material.elevation;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import com.google.android.material.C26201R;
import com.google.android.material.color.MaterialColors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum SurfaceColors {
    SURFACE_0(C26201R.dimen.m3_sys_elevation_level0),
    SURFACE_1(C26201R.dimen.m3_sys_elevation_level1),
    SURFACE_2(C26201R.dimen.m3_sys_elevation_level2),
    SURFACE_3(C26201R.dimen.m3_sys_elevation_level3),
    SURFACE_4(C26201R.dimen.m3_sys_elevation_level4),
    SURFACE_5(C26201R.dimen.m3_sys_elevation_level5);

    private final int elevationResId;

    @ColorInt
    public static int getColorForElevation(@NonNull Context context, @Dimension float f11) {
        return new ElevationOverlayProvider(context).compositeOverlay(MaterialColors.getColor(context, C26201R.attr.colorSurface, 0), f11);
    }

    SurfaceColors(@DimenRes int i11) {
        this.elevationResId = i11;
    }

    @ColorInt
    public int getColor(@NonNull Context context) {
        return getColorForElevation(context, context.getResources().getDimension(this.elevationResId));
    }
}
