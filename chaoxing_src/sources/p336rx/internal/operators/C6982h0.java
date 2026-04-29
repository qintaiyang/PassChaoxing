package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.observables.AbstractC7150c;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6982h0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final AbstractC7150c<? extends T> f21429a;

    /* renamed from: b */
    public volatile C7164b f21430b = new C7164b();

    /* renamed from: c */
    public final AtomicInteger f21431c = new AtomicInteger(0);

    /* renamed from: d */
    public final ReentrantLock f21432d = new ReentrantLock();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h0$a */
    public class a implements InterfaceC6863b<InterfaceC7141m> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f21433a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f21434b;

        public a(AbstractC7140l abstractC7140l, AtomicBoolean atomicBoolean) {
            this.f21433a = abstractC7140l;
            this.f21434b = atomicBoolean;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC7141m interfaceC7141m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23395f(interfaceC7141m);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23395f(InterfaceC7141m interfaceC7141m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6982h0.this.f21430b.m23955a(interfaceC7141m);
                C6982h0 c6982h0 = C6982h0.this;
                c6982h0.m23393l(this.f21433a, c6982h0.f21430b);
            } finally {
                C6982h0.this.f21432d.unlock();
                this.f21434b.set(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h0$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21436f;

        /* renamed from: g */
        public final /* synthetic */ C7164b f21437g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2, C7164b c7164b) {
            super(abstractC7140l);
            this.f21436f = abstractC7140l2;
            this.f21437g = c7164b;
        }

        /* renamed from: J */
        public void m23396J() {
            C6982h0.this.f21432d.lock();
            try {
                if (C6982h0.this.f21430b == this.f21437g) {
                    if (C6982h0.this.f21429a instanceof InterfaceC7141m) {
                        ((InterfaceC7141m) C6982h0.this.f21429a).unsubscribe();
                    }
                    C6982h0.this.f21430b.unsubscribe();
                    C6982h0.this.f21430b = new C7164b();
                    C6982h0.this.f21431c.set(0);
                }
                C6982h0.this.f21432d.unlock();
            } catch (Throwable th) {
                C6982h0.this.f21432d.unlock();
                throw th;
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21436f.onNext(t9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            m23396J();
            this.f21436f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            m23396J();
            this.f21436f.onError(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h0$c */
    public class c implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21439a;

        public c(C7164b c7164b) {
            this.f21439a = c7164b;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6982h0.this.f21432d.lock();
            try {
                if (C6982h0.this.f21430b == this.f21439a && C6982h0.this.f21431c.decrementAndGet() == 0) {
                    if (C6982h0.this.f21429a instanceof InterfaceC7141m) {
                        ((InterfaceC7141m) C6982h0.this.f21429a).unsubscribe();
                    }
                    C6982h0.this.f21430b.unsubscribe();
                    C6982h0.this.f21430b = new C7164b();
                }
                C6982h0.this.f21432d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                C6982h0.this.f21432d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th;
            }
        }
    }

    /* renamed from: k */
    public final InterfaceC7141m m23392k(C7164b c7164b) {
        return C7167e.m23964a(new c(c7164b));
    }

    /* renamed from: m */
    public final InterfaceC6863b<InterfaceC7141m> m23394m(AbstractC7140l<? super T> abstractC7140l, AtomicBoolean atomicBoolean) {
        return new a(abstractC7140l, atomicBoolean);
    }

    public C6982h0(AbstractC7150c<? extends T> abstractC7150c) {
        this.f21429a = abstractC7150c;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23391g((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: g */
    public void m23391g(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f21432d.lock();
        if (this.f21431c.incrementAndGet() == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.f21429a.mo23251y7(m23394m(abstractC7140l, atomicBoolean));
            } finally {
                if (atomicBoolean.get()) {
                    this.f21432d.unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } else {
            try {
                m23393l(abstractC7140l, this.f21430b);
                this.f21432d.unlock();
            } catch (Throwable th) {
                this.f21432d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th;
            }
        }
    }

    /* renamed from: l */
    public void m23393l(AbstractC7140l<? super T> abstractC7140l, C7164b c7164b) {
        abstractC7140l.m23799l(m23392k(c7164b));
        this.f21429a.m22711H6(new b(abstractC7140l, abstractC7140l, c7164b));
    }
}
