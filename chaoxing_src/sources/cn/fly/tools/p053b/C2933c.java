package cn.fly.tools.p053b;

import android.content.Context;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.tools.b.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2933c {

    /* renamed from: a */
    private static C2933c f3946a = new C2933c();

    /* renamed from: b */
    private volatile Context f3947b;

    /* renamed from: c */
    private volatile InterfaceC2931a f3948c;

    /* renamed from: d */
    private volatile InterfaceC2931a f3949d;

    /* renamed from: e */
    private volatile InterfaceC2931a f3950e;

    /* renamed from: f */
    private final AtomicBoolean f3951f = new AtomicBoolean(false);

    /* renamed from: a */
    public static C2933c m4413a(Context context) {
        if (f3946a.f3947b == null && context != null) {
            f3946a.f3947b = context.getApplicationContext();
        }
        return f3946a;
    }

    /* renamed from: b */
    public void m4416b() {
        if (this.f3951f.compareAndSet(false, true)) {
            m4418d();
            m4417c();
            C2935e.m4454a(this.f3947b);
        }
    }

    /* renamed from: c */
    public InterfaceC2931a m4417c() {
        if (this.f3948c == null) {
            this.f3948c = new C2939i(this.f3947b);
        }
        return this.f3948c;
    }

    /* renamed from: d */
    public InterfaceC2931a m4418d() {
        if (this.f3949d == null) {
            this.f3949d = new C2937g(this.f3947b);
        }
        return this.f3949d;
    }

    /* renamed from: e */
    public InterfaceC2931a m4419e() {
        return this.f3950e == null ? m4417c() : this.f3950e;
    }

    /* renamed from: a */
    public CountDownLatch m4414a() {
        m4416b();
        return C2934d.m4421a(this.f3947b).m4449a();
    }

    /* renamed from: a */
    public boolean m4415a(InterfaceC2931a interfaceC2931a) {
        this.f3950e = interfaceC2931a;
        return true;
    }
}
