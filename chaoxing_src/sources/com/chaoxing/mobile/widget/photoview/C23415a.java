package com.chaoxing.mobile.widget.photoview;

import android.annotation.TargetApi;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.widget.photoview.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23415a {

    /* renamed from: a */
    public static final int f86628a = 16;

    /* renamed from: a */
    public static int m93968a(int action) {
        return m93970c(action);
    }

    @TargetApi(5)
    /* renamed from: b */
    public static int m93969b(int action) {
        return (action & 65280) >> 8;
    }

    @TargetApi(11)
    /* renamed from: c */
    public static int m93970c(int action) {
        return (action & 65280) >> 8;
    }

    /* renamed from: d */
    public static void m93971d(View view, Runnable runnable) {
        m93972e(view, runnable);
    }

    @TargetApi(16)
    /* renamed from: e */
    public static void m93972e(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
