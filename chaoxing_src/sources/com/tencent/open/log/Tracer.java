package com.tencent.open.log;

import com.tencent.open.log.C30407d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class Tracer {

    /* renamed from: a */
    private volatile int f115736a;

    /* renamed from: b */
    private volatile boolean f115737b;

    /* renamed from: c */
    private C30410g f115738c;

    public Tracer() {
        this(C30406c.f115759a, true, C30410g.f115777a);
    }

    /* renamed from: a */
    public void m123130a(int i11, Thread thread, long j11, String str, String str2, Throwable th2) {
        if (m123133d() && C30407d.a.m123164a(this.f115736a, i11)) {
            doTrace(i11, thread, j11, str, str2, th2);
        }
    }

    public abstract void doTrace(int i11, Thread thread, long j11, String str, String str2, Throwable th2);

    public Tracer(int i11, boolean z11, C30410g c30410g) {
        this.f115736a = C30406c.f115759a;
        this.f115737b = true;
        this.f115738c = C30410g.f115777a;
        m123129a(i11);
        m123132a(z11);
        m123131a(c30410g);
    }

    /* renamed from: d */
    public boolean m123133d() {
        return this.f115737b;
    }

    /* renamed from: e */
    public C30410g m123134e() {
        return this.f115738c;
    }

    /* renamed from: a */
    public void m123129a(int i11) {
        this.f115736a = i11;
    }

    /* renamed from: a */
    public void m123132a(boolean z11) {
        this.f115737b = z11;
    }

    /* renamed from: a */
    public void m123131a(C30410g c30410g) {
        this.f115738c = c30410g;
    }
}
