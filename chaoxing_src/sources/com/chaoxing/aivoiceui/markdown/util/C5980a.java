package com.chaoxing.aivoiceui.markdown.util;

import android.content.Context;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.markdown.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5980a {
    /* renamed from: a */
    public static float m20511a(@NonNull Context context, float f11) {
        return f11 * context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public static float m20512b(@NonNull Context context, int i11) {
        return i11 / context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: c */
    public static float m20513c(@NonNull Context context, int i11) {
        return i11 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    /* renamed from: d */
    public static float m20514d(@NonNull Context context, float f11) {
        return f11 * context.getResources().getDisplayMetrics().scaledDensity;
    }
}
