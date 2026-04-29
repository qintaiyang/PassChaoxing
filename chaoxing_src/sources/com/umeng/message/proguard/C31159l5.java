package com.umeng.message.proguard;

import android.app.Activity;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.l5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31159l5 {

    /* renamed from: a */
    public final String f120056a;

    /* renamed from: b */
    public final String f120057b;

    /* renamed from: d */
    public final C31119h9 f120059d;

    /* renamed from: f */
    public boolean f120061f;

    /* renamed from: g */
    public boolean f120062g;

    /* renamed from: h */
    public long f120063h;

    /* renamed from: i */
    public boolean f120064i;

    /* renamed from: e */
    public final long f120060e = System.currentTimeMillis();

    /* renamed from: c */
    public final String f120058c = UUID.randomUUID().toString();

    /* renamed from: a */
    public final void m126770a() {
        if (!this.f120061f || !this.f120062g || this.f120064i || this.f120059d.f119945b.optBoolean("clk_forbid_h5", false)) {
            return;
        }
        if (this.f120063h - this.f120060e <= this.f120059d.f119945b.optLong("clk_pause", 1000L)) {
            AbstractC31172m7.m126776b(new RunnableC31158l4(this));
        }
    }

    public C31159l5(Activity activity, C31119h9 c31119h9) {
        this.f120059d = c31119h9;
        this.f120056a = activity.toString();
        this.f120057b = activity.getClass().getName();
    }
}
