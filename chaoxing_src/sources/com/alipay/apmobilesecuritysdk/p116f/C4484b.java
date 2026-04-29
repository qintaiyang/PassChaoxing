package com.alipay.apmobilesecuritysdk.p116f;

import java.util.LinkedList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4484b {

    /* renamed from: a */
    public static C4484b f9622a = new C4484b();

    /* renamed from: b */
    public Thread f9623b = null;

    /* renamed from: c */
    public LinkedList<Runnable> f9624c = new LinkedList<>();

    /* renamed from: a */
    public static C4484b m11965a() {
        return f9622a;
    }

    /* renamed from: b */
    public static /* synthetic */ Thread m11967b(C4484b c4484b) {
        c4484b.f9623b = null;
        return null;
    }

    /* renamed from: a */
    public final synchronized void m11968a(Runnable runnable) {
        this.f9624c.add(runnable);
        if (this.f9623b == null) {
            Thread thread = new Thread(new RunnableC4485c(this));
            this.f9623b = thread;
            thread.start();
        }
    }
}
