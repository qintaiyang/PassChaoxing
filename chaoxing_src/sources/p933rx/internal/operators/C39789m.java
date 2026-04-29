package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39672h;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39789m implements C39622b.j0 {

    /* renamed from: a */
    public final C39622b f144805a;

    /* renamed from: b */
    public final long f144806b;

    /* renamed from: c */
    public final TimeUnit f144807c;

    /* renamed from: d */
    public final AbstractC39672h f144808d;

    /* renamed from: e */
    public final C39622b f144809e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m$a */
    public class a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f144810a;

        /* renamed from: b */
        public final /* synthetic */ C39947b f144811b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39624d f144812c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.m$a$a, reason: collision with other inner class name */
        public class C42301a implements InterfaceC39624d {
            public C42301a() {
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                a.this.f144811b.unsubscribe();
                a.this.f144812c.onCompleted();
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                a.this.f144811b.unsubscribe();
                a.this.f144812c.onError(th2);
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                a.this.f144811b.m162401a(interfaceC39924m);
            }
        }

        public a(AtomicBoolean atomicBoolean, C39947b c39947b, InterfaceC39624d interfaceC39624d) {
            this.f144810a = atomicBoolean;
            this.f144811b = c39947b;
            this.f144812c = interfaceC39624d;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f144810a.compareAndSet(false, true)) {
                this.f144811b.m162403c();
                C39622b c39622b = C39789m.this.f144809e;
                if (c39622b == null) {
                    this.f144812c.onError(new TimeoutException());
                } else {
                    c39622b.m160911G0(new C42301a());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m$b */
    public class b implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144815a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f144816b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39624d f144817c;

        public b(C39947b c39947b, AtomicBoolean atomicBoolean, InterfaceC39624d interfaceC39624d) {
            this.f144815a = c39947b;
            this.f144816b = atomicBoolean;
            this.f144817c = interfaceC39624d;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            if (this.f144816b.compareAndSet(false, true)) {
                this.f144815a.unsubscribe();
                this.f144817c.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            if (!this.f144816b.compareAndSet(false, true)) {
                C33015c.m134136I(th2);
            } else {
                this.f144815a.unsubscribe();
                this.f144817c.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144815a.m162401a(interfaceC39924m);
        }
    }

    public C39789m(C39622b c39622b, long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, C39622b c39622b2) {
        this.f144805a = c39622b;
        this.f144806b = j11;
        this.f144807c = timeUnit;
        this.f144808d = abstractC39672h;
        this.f144809e = c39622b2;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161893f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161893f(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        interfaceC39624d.onSubscribe(c39947b);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AbstractC39672h.a aVarMo135074a = this.f144808d.mo135074a();
        c39947b.m162401a(aVarMo135074a);
        aVarMo135074a.schedule(new a(atomicBoolean, c39947b, interfaceC39624d), this.f144806b, this.f144807c);
        this.f144805a.m160911G0(new b(c39947b, atomicBoolean, interfaceC39624d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
