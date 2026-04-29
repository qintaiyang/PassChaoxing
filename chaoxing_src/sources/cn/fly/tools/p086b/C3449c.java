package cn.fly.tools.p086b;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3449c {

    /* renamed from: a */
    private static C3449c f5653a = new C3449c();

    /* renamed from: b */
    private volatile Context f5654b;

    /* renamed from: c */
    private volatile InterfaceC3447a f5655c;

    /* renamed from: d */
    private volatile InterfaceC3447a f5656d;

    /* renamed from: e */
    private volatile InterfaceC3447a f5657e;

    /* renamed from: f */
    private final AtomicBoolean f5658f = new AtomicBoolean(false);

    /* renamed from: a */
    public static C3449c m7704a(Context context) {
        if (f5653a.f5654b == null && context != null) {
            f5653a.f5654b = context.getApplicationContext();
        }
        return f5653a;
    }

    /* renamed from: b */
    public void m7707b() {
        if (this.f5658f.compareAndSet(false, true)) {
            m7709d();
            m7708c();
            C3451e.m7745a(this.f5654b);
        }
    }

    /* renamed from: c */
    public InterfaceC3447a m7708c() {
        if (this.f5655c == null) {
            this.f5655c = new C3455i(this.f5654b);
        }
        return this.f5655c;
    }

    /* renamed from: d */
    public InterfaceC3447a m7709d() {
        if (this.f5656d == null) {
            this.f5656d = new C3453g(this.f5654b);
        }
        return this.f5656d;
    }

    /* renamed from: e */
    public InterfaceC3447a m7710e() {
        return this.f5657e == null ? m7708c() : this.f5657e;
    }

    /* renamed from: a */
    public CountDownLatch m7705a() {
        m7707b();
        return C3450d.m7712a(this.f5654b).m7740a();
    }

    /* renamed from: a */
    public boolean m7706a(InterfaceC3447a interfaceC3447a) {
        this.f5657e = interfaceC3447a;
        return true;
    }
}
