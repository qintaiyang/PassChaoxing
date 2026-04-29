package com.github.chrisbanes.photoview;

import android.annotation.TargetApi;
import android.view.View;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.github.chrisbanes.photoview.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26172b {

    /* renamed from: a */
    public static final int f100761a = 16;

    /* renamed from: a */
    public static void m107300a(View view, Runnable runnable) {
        m107301b(view, runnable);
    }

    @TargetApi(16)
    /* renamed from: b */
    public static void m107301b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
