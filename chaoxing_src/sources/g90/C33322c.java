package g90;

import androidx.camera.view.C0959k;
import f90.C33015c;
import f90.C33018f;
import f90.C33019g;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.internal.schedulers.C39867c;
import p933rx.internal.schedulers.C39868d;
import p933rx.internal.schedulers.C39869e;
import p933rx.internal.schedulers.C39875k;
import p933rx.internal.schedulers.InterfaceC39873i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g90.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C33322c {

    /* renamed from: d */
    public static final AtomicReference<C33322c> f127796d = new AtomicReference<>();

    /* renamed from: a */
    public final AbstractC39672h f127797a;

    /* renamed from: b */
    public final AbstractC39672h f127798b;

    /* renamed from: c */
    public final AbstractC39672h f127799c;

    /* renamed from: i */
    public synchronized void m135086i() {
        try {
            Object obj = this.f127797a;
            if (obj instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj).shutdown();
            }
            Object obj2 = this.f127798b;
            if (obj2 instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj2).shutdown();
            }
            Object obj3 = this.f127799c;
            if (obj3 instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj3).shutdown();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: k */
    public synchronized void m135087k() {
        try {
            Object obj = this.f127797a;
            if (obj instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj).start();
            }
            Object obj2 = this.f127798b;
            if (obj2 instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj2).start();
            }
            Object obj3 = this.f127799c;
            if (obj3 instanceof InterfaceC39873i) {
                ((InterfaceC39873i) obj3).start();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public static AbstractC39672h m135076b(Executor executor) {
        return new C39867c(executor);
    }

    /* renamed from: c */
    public static C33322c m135077c() {
        while (true) {
            AtomicReference<C33322c> atomicReference = f127796d;
            C33322c c33322c = atomicReference.get();
            if (c33322c != null) {
                return c33322c;
            }
            C33322c c33322c2 = new C33322c();
            if (C0959k.m1530a(atomicReference, null, c33322c2)) {
                return c33322c2;
            }
            c33322c2.m135086i();
        }
    }

    /* renamed from: d */
    public static AbstractC39672h m135078d() {
        return C39869e.f145438a;
    }

    /* renamed from: g */
    public static void m135081g() {
        C33322c andSet = f127796d.getAndSet(null);
        if (andSet != null) {
            andSet.m135086i();
        }
    }

    /* renamed from: l */
    public static C33323d m135084l() {
        return new C33323d();
    }

    /* renamed from: m */
    public static AbstractC39672h m135085m() {
        return C39875k.f145467a;
    }

    public C33322c() {
        C33019g c33019gM134229f = C33018f.m134223c().m134229f();
        AbstractC39672h abstractC39672hM134244g = c33019gM134229f.m134244g();
        if (abstractC39672hM134244g != null) {
            this.f127797a = abstractC39672hM134244g;
        } else {
            this.f127797a = C33019g.m134237a();
        }
        AbstractC39672h abstractC39672hM134245i = c33019gM134229f.m134245i();
        if (abstractC39672hM134245i != null) {
            this.f127798b = abstractC39672hM134245i;
        } else {
            this.f127798b = C33019g.m134239c();
        }
        AbstractC39672h abstractC39672hM134246j = c33019gM134229f.m134246j();
        if (abstractC39672hM134246j != null) {
            this.f127799c = abstractC39672hM134246j;
        } else {
            this.f127799c = C33019g.m134241e();
        }
    }

    /* renamed from: a */
    public static AbstractC39672h m135075a() {
        return C33015c.m134132E(m135077c().f127797a);
    }

    /* renamed from: e */
    public static AbstractC39672h m135079e() {
        return C33015c.m134137J(m135077c().f127798b);
    }

    /* renamed from: f */
    public static AbstractC39672h m135080f() {
        return C33015c.m134138K(m135077c().f127799c);
    }

    /* renamed from: h */
    public static void m135082h() {
        C33322c c33322cM135077c = m135077c();
        c33322cM135077c.m135086i();
        synchronized (c33322cM135077c) {
            C39868d.f145435d.shutdown();
        }
    }

    /* renamed from: j */
    public static void m135083j() {
        C33322c c33322cM135077c = m135077c();
        c33322cM135077c.m135087k();
        synchronized (c33322cM135077c) {
            C39868d.f145435d.start();
        }
    }
}
