package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC6889h;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7006m implements C6839b.j0 {

    /* renamed from: a */
    public final C6839b f21581a;

    /* renamed from: b */
    public final long f21582b;

    /* renamed from: c */
    public final TimeUnit f21583c;

    /* renamed from: d */
    public final AbstractC6889h f21584d;

    /* renamed from: e */
    public final C6839b f21585e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.m$a */
    public class a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AtomicBoolean f21586a;

        /* renamed from: b */
        public final /* synthetic */ C7164b f21587b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6841d f21588c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.m$a$a, reason: collision with other inner class name */
        public class C8013a implements InterfaceC6841d {
            public C8013a() {
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                a.this.f21587b.unsubscribe();
                a.this.f21588c.onCompleted();
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                a.this.f21587b.unsubscribe();
                a.this.f21588c.onError(th);
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                a.this.f21587b.m23955a(interfaceC7141m);
            }
        }

        public a(AtomicBoolean atomicBoolean, C7164b c7164b, InterfaceC6841d interfaceC6841d) {
            this.f21586a = atomicBoolean;
            this.f21587b = c7164b;
            this.f21588c = interfaceC6841d;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21586a.compareAndSet(false, true)) {
                this.f21587b.m23957c();
                C6839b c6839b = C7006m.this.f21585e;
                if (c6839b == null) {
                    this.f21588c.onError(new TimeoutException());
                } else {
                    c6839b.m22465G0(new C8013a());
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.m$b */
    public class b implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21591a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f21592b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6841d f21593c;

        public b(C7164b c7164b, AtomicBoolean atomicBoolean, InterfaceC6841d interfaceC6841d) {
            this.f21591a = c7164b;
            this.f21592b = atomicBoolean;
            this.f21593c = interfaceC6841d;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            if (this.f21592b.compareAndSet(false, true)) {
                this.f21591a.unsubscribe();
                this.f21593c.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            if (!this.f21592b.compareAndSet(false, true)) {
                C5874c.m19755I(th);
            } else {
                this.f21591a.unsubscribe();
                this.f21593c.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21591a.m23955a(interfaceC7141m);
        }
    }

    public C7006m(C6839b c6839b, long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, C6839b c6839b2) {
        this.f21581a = c6839b;
        this.f21582b = j9;
        this.f21583c = timeUnit;
        this.f21584d = abstractC6889h;
        this.f21585e = c6839b2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23447f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23447f(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        interfaceC6841d.onSubscribe(c7164b);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AbstractC6889h.a aVarMo19979a = this.f21584d.mo19979a();
        c7164b.m23955a(aVarMo19979a);
        aVarMo19979a.schedule(new a(atomicBoolean, c7164b, interfaceC6841d), this.f21582b, this.f21583c);
        this.f21581a.m22465G0(new b(c7164b, atomicBoolean, interfaceC6841d));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
