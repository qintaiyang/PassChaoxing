package g90;

import androidx.camera.view.C0764k;
import f90.C5874c;
import f90.C5877f;
import f90.C5878g;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.internal.schedulers.C7084c;
import p336rx.internal.schedulers.C7085d;
import p336rx.internal.schedulers.C7086e;
import p336rx.internal.schedulers.C7092k;
import p336rx.internal.schedulers.InterfaceC7090i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C5930c {

    /* renamed from: d */
    public static final AtomicReference<C5930c> f18564d = new AtomicReference<>();

    /* renamed from: a */
    public final AbstractC6889h f18565a;

    /* renamed from: b */
    public final AbstractC6889h f18566b;

    /* renamed from: c */
    public final AbstractC6889h f18567c;

    /* renamed from: i */
    public synchronized void m19991i() {
        try {
            Object obj = this.f18565a;
            if (obj instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj).shutdown();
            }
            Object obj2 = this.f18566b;
            if (obj2 instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj2).shutdown();
            }
            Object obj3 = this.f18567c;
            if (obj3 instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj3).shutdown();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: k */
    public synchronized void m19992k() {
        try {
            Object obj = this.f18565a;
            if (obj instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj).start();
            }
            Object obj2 = this.f18566b;
            if (obj2 instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj2).start();
            }
            Object obj3 = this.f18567c;
            if (obj3 instanceof InterfaceC7090i) {
                ((InterfaceC7090i) obj3).start();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: b */
    public static AbstractC6889h m19981b(Executor executor) {
        return new C7084c(executor);
    }

    /* renamed from: c */
    public static C5930c m19982c() {
        while (true) {
            AtomicReference<C5930c> atomicReference = f18564d;
            C5930c c5930c = atomicReference.get();
            if (c5930c != null) {
                return c5930c;
            }
            C5930c c5930c2 = new C5930c();
            if (C0764k.m594a(atomicReference, null, c5930c2)) {
                return c5930c2;
            }
            c5930c2.m19991i();
        }
    }

    /* renamed from: d */
    public static AbstractC6889h m19983d() {
        return C7086e.f22214a;
    }

    /* renamed from: g */
    public static void m19986g() {
        C5930c andSet = f18564d.getAndSet(null);
        if (andSet != null) {
            andSet.m19991i();
        }
    }

    /* renamed from: l */
    public static C5931d m19989l() {
        return new C5931d();
    }

    /* renamed from: m */
    public static AbstractC6889h m19990m() {
        return C7092k.f22243a;
    }

    public C5930c() {
        C5878g c5878gM19848f = C5877f.m19842c().m19848f();
        AbstractC6889h abstractC6889hM19863g = c5878gM19848f.m19863g();
        if (abstractC6889hM19863g != null) {
            this.f18565a = abstractC6889hM19863g;
        } else {
            this.f18565a = C5878g.m19856a();
        }
        AbstractC6889h abstractC6889hM19864i = c5878gM19848f.m19864i();
        if (abstractC6889hM19864i != null) {
            this.f18566b = abstractC6889hM19864i;
        } else {
            this.f18566b = C5878g.m19858c();
        }
        AbstractC6889h abstractC6889hM19865j = c5878gM19848f.m19865j();
        if (abstractC6889hM19865j != null) {
            this.f18567c = abstractC6889hM19865j;
        } else {
            this.f18567c = C5878g.m19860e();
        }
    }

    /* renamed from: a */
    public static AbstractC6889h m19980a() {
        return C5874c.m19751E(m19982c().f18565a);
    }

    /* renamed from: e */
    public static AbstractC6889h m19984e() {
        return C5874c.m19756J(m19982c().f18566b);
    }

    /* renamed from: f */
    public static AbstractC6889h m19985f() {
        return C5874c.m19757K(m19982c().f18567c);
    }

    /* renamed from: h */
    public static void m19987h() {
        C5930c c5930cM19982c = m19982c();
        c5930cM19982c.m19991i();
        synchronized (c5930cM19982c) {
            C7085d.f22211d.shutdown();
        }
    }

    /* renamed from: j */
    public static void m19988j() {
        C5930c c5930cM19982c = m19982c();
        c5930cM19982c.m19992k();
        synchronized (c5930cM19982c) {
            C7085d.f22211d.start();
        }
    }
}
