package com.google.android.material.color;

import android.os.Build;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.android.material.color.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final /* synthetic */ class C26308i {
    @Nullable
    /* renamed from: a */
    public static ColorResourcesOverride m107628a() {
        int i11 = Build.VERSION.SDK_INT;
        if (30 <= i11 && i11 <= 33) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        if (i11 >= 34) {
            return ResourcesLoaderColorResourcesOverride.getInstance();
        }
        return null;
    }
}
