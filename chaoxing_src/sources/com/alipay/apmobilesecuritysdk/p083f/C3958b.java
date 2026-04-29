package com.alipay.apmobilesecuritysdk.p083f;

import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3958b {

    /* renamed from: a */
    public static C3958b f7895a = new C3958b();

    /* renamed from: b */
    public Thread f7896b = null;

    /* renamed from: c */
    public LinkedList<Runnable> f7897c = new LinkedList<>();

    /* renamed from: a */
    public static C3958b m8683a() {
        return f7895a;
    }

    /* renamed from: b */
    public static /* synthetic */ Thread m8685b(C3958b c3958b) {
        c3958b.f7896b = null;
        return null;
    }

    /* renamed from: a */
    public final synchronized void m8686a(Runnable runnable) {
        this.f7897c.add(runnable);
        if (this.f7896b == null) {
            Thread thread = new Thread(new RunnableC3959c(this));
            this.f7896b = thread;
            thread.start();
        }
    }
}
