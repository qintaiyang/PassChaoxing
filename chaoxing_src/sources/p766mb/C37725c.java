package p766mb;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mb.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37725c {
    /* renamed from: a */
    public static int m155202a(Context context, float f11) {
        return (int) Math.ceil(f11 * context.getResources().getDisplayMetrics().density);
    }

    /* renamed from: b */
    public static int m155203b(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: c */
    public static int m155204c(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }
}
