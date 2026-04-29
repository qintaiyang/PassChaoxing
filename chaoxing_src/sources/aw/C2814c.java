package aw;

import android.annotation.TargetApi;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: aw.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2814c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(11)
    /* renamed from: aw.c$a */
    public static class a {
        /* renamed from: a */
        public static void m2956a(View view, int layerType) {
            view.setLayerType(layerType, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(16)
    /* renamed from: aw.c$b */
    public static class b {
        /* renamed from: a */
        public static void m2957a(View view, Runnable runnable) {
            view.postOnAnimation(runnable);
        }

        /* renamed from: b */
        public static void m2958b(View view, Drawable background) {
            view.setBackground(background);
        }
    }

    /* renamed from: a */
    public static void m2953a(View view, Runnable runnable) {
        b.m2957a(view, runnable);
    }

    /* renamed from: b */
    public static void m2954b(View view, Drawable background) {
        b.m2958b(view, background);
    }

    /* renamed from: c */
    public static void m2955c(View view, int layerType) {
        a.m2956a(view, layerType);
    }
}
