package cn.fly.mgs;

import cn.fly.mgs.p084a.C3420b;
import cn.fly.mgs.p084a.C3425g;
import cn.fly.tools.proguard.EverythingKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyMGS implements EverythingKeeper {
    public static final String MGS_TAG = "MGS";

    public static void setOnAppActiveListener(OnAppActiveListener onAppActiveListener) {
        if (onAppActiveListener != null) {
            C3425g.m7256a(onAppActiveListener);
        }
    }

    public static boolean getDS() {
        return C3420b.m7197b();
    }

    public static void setDS(boolean z11) {
        C3420b.m7195a(z11);
    }
}
