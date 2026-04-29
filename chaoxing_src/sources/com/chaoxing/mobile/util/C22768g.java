package com.chaoxing.mobile.util;

import android.annotation.TargetApi;
import android.view.View;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22768g {

    /* renamed from: a */
    public static final int f84145a = 16;

    /* renamed from: d */
    public static void m91343d(View view, Runnable runnable) {
        ViewCompat.postOnAnimationDelayed(view, runnable, 16L);
    }

    /* renamed from: a */
    public static int m91340a(int action) {
        return m91342c(action);
    }

    @TargetApi(5)
    /* renamed from: b */
    public static int m91341b(int action) {
        return (action & 65280) >> 8;
    }

    @TargetApi(11)
    /* renamed from: c */
    public static int m91342c(int action) {
        return (action & 65280) >> 8;
    }

    @TargetApi(16)
    /* renamed from: e */
    public static void m91344e(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
