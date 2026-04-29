package com.chaoxing.mobile.exam.live;

import android.os.Handler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.exam.live.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12204e {

    /* renamed from: a */
    public final Handler f42013a = new Handler();

    /* renamed from: b */
    public Runnable f42014b;

    /* renamed from: a */
    public void m47129a() {
        this.f42013a.removeCallbacks(this.f42014b);
    }

    /* renamed from: b */
    public void m47130b(Runnable timeTask) {
        this.f42014b = timeTask;
    }

    /* renamed from: c */
    public void m47131c() {
        this.f42013a.removeCallbacks(this.f42014b);
        this.f42013a.postDelayed(this.f42014b, 1000L);
    }
}
