package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.observables.AbstractC39933c;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39765h0<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final AbstractC39933c<? extends T> f144653a;

    /* renamed from: b */
    public volatile C39947b f144654b = new C39947b();

    /* renamed from: c */
    public final AtomicInteger f144655c = new AtomicInteger(0);

    /* renamed from: d */
    public final ReentrantLock f144656d = new ReentrantLock();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h0$a */
    public class a implements InterfaceC39646b<InterfaceC39924m> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f144657a;

        /* renamed from: b */
        public final /* synthetic */ AtomicBoolean f144658b;

        public a(AbstractC39923l abstractC39923l, AtomicBoolean atomicBoolean) {
            this.f144657a = abstractC39923l;
            this.f144658b = atomicBoolean;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39924m interfaceC39924m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161841f(interfaceC39924m);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161841f(InterfaceC39924m interfaceC39924m) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39765h0.this.f144654b.m162401a(interfaceC39924m);
                C39765h0 c39765h0 = C39765h0.this;
                c39765h0.m161839l(this.f144657a, c39765h0.f144654b);
            } finally {
                C39765h0.this.f144656d.unlock();
                this.f144658b.set(false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h0$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144660f;

        /* renamed from: g */
        public final /* synthetic */ C39947b f144661g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2, C39947b c39947b) {
            super(abstractC39923l);
            this.f144660f = abstractC39923l2;
            this.f144661g = c39947b;
        }

        /* renamed from: J */
        public void m161842J() {
            C39765h0.this.f144656d.lock();
            try {
                if (C39765h0.this.f144654b == this.f144661g) {
                    if (C39765h0.this.f144653a instanceof InterfaceC39924m) {
                        ((InterfaceC39924m) C39765h0.this.f144653a).unsubscribe();
                    }
                    C39765h0.this.f144654b.unsubscribe();
                    C39765h0.this.f144654b = new C39947b();
                    C39765h0.this.f144655c.set(0);
                }
                C39765h0.this.f144656d.unlock();
            } catch (Throwable th2) {
                C39765h0.this.f144656d.unlock();
                throw th2;
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144660f.onNext(t11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            m161842J();
            this.f144660f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            m161842J();
            this.f144660f.onError(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h0$c */
    public class c implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144663a;

        public c(C39947b c39947b) {
            this.f144663a = c39947b;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39765h0.this.f144656d.lock();
            try {
                if (C39765h0.this.f144654b == this.f144663a && C39765h0.this.f144655c.decrementAndGet() == 0) {
                    if (C39765h0.this.f144653a instanceof InterfaceC39924m) {
                        ((InterfaceC39924m) C39765h0.this.f144653a).unsubscribe();
                    }
                    C39765h0.this.f144654b.unsubscribe();
                    C39765h0.this.f144654b = new C39947b();
                }
                C39765h0.this.f144656d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                C39765h0.this.f144656d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public final InterfaceC39924m m161838k(C39947b c39947b) {
        return C39950e.m162410a(new c(c39947b));
    }

    /* renamed from: m */
    public final InterfaceC39646b<InterfaceC39924m> m161840m(AbstractC39923l<? super T> abstractC39923l, AtomicBoolean atomicBoolean) {
        return new a(abstractC39923l, atomicBoolean);
    }

    public C39765h0(AbstractC39933c<? extends T> abstractC39933c) {
        this.f144653a = abstractC39933c;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161837g((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: g */
    public void m161837g(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f144656d.lock();
        if (this.f144655c.incrementAndGet() == 1) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            try {
                this.f144653a.mo161697y7(m161840m(abstractC39923l, atomicBoolean));
            } finally {
                if (atomicBoolean.get()) {
                    this.f144656d.unlock();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        } else {
            try {
                m161839l(abstractC39923l, this.f144654b);
                this.f144656d.unlock();
            } catch (Throwable th2) {
                this.f144656d.unlock();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public void m161839l(AbstractC39923l<? super T> abstractC39923l, C39947b c39947b) {
        abstractC39923l.m162245l(m161838k(c39947b));
        this.f144653a.m161157H6(new b(abstractC39923l, abstractC39923l, c39947b));
    }
}
