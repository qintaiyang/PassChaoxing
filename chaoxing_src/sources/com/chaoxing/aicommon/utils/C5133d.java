package com.chaoxing.aicommon.utils;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5133d {
    /* renamed from: a */
    public static float m15540a(@NonNull Context context, float dp) {
        return dp * context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public static float m15541b(@NonNull Context context, int px) {
        return px / context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public static float m15542c(@NonNull Context context, int px) {
        return px / context.getResources().getDisplayMetrics().scaledDensity;
    }

    /* renamed from: d */
    public static float m15543d(@NonNull Context context, float sp) {
        return sp * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
