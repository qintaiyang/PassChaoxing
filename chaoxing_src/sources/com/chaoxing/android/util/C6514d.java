package com.chaoxing.android.util;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6514d {
    /* renamed from: a */
    public static float m23592a(@NonNull Context context, float dp2) {
        return dp2 * context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public static float m23593b(@NonNull Context context, int px2) {
        return px2 / context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public static float m23594c(@NonNull Context context, int px2) {
        return px2 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    /* renamed from: d */
    public static float m23595d(@NonNull Context context, float sp2) {
        return sp2 * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
