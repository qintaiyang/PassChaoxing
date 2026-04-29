package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.internal.producers.C7075a;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6997k0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<? extends T> f21531a;

    /* renamed from: b */
    public final C6842e<? extends T> f21532b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k0$a */
    public static final class a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final C7075a f21533f;

        /* renamed from: g */
        public final AbstractC7140l<? super T> f21534g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21534g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21534g.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21534g.onNext(t9);
            this.f21533f.m23620b(1L);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21533f.m23621c(interfaceC6888g);
        }

        public a(AbstractC7140l<? super T> abstractC7140l, C7075a c7075a) {
            this.f21534g = abstractC7140l;
            this.f21533f = c7075a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.k0$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: g */
        public final AbstractC7140l<? super T> f21536g;

        /* renamed from: h */
        public final C7166d f21537h;

        /* renamed from: i */
        public final C7075a f21538i;

        /* renamed from: j */
        public final C6842e<? extends T> f21539j;

        /* renamed from: l */
        public volatile boolean f21541l;

        /* renamed from: f */
        public boolean f21535f = true;

        /* renamed from: k */
        public final AtomicInteger f21540k = new AtomicInteger();

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21535f = false;
            this.f21536g.onNext(t9);
            this.f21538i.m23620b(1L);
        }

        /* renamed from: J */
        public void m23434J(C6842e<? extends T> c6842e) {
            if (this.f21540k.getAndIncrement() == 0) {
                while (!this.f21536g.isUnsubscribed()) {
                    if (!this.f21541l) {
                        if (c6842e == null) {
                            a aVar = new a(this.f21536g, this.f21538i);
                            this.f21537h.m23963b(aVar);
                            this.f21541l = true;
                            this.f21539j.m22711H6(aVar);
                        } else {
                            this.f21541l = true;
                            c6842e.m22711H6(this);
                            c6842e = null;
                        }
                    }
                    if (this.f21540k.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (!this.f21535f) {
                this.f21536g.onCompleted();
            } else {
                if (this.f21536g.isUnsubscribed()) {
                    return;
                }
                this.f21541l = false;
                m23434J(null);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21536g.onError(th);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21538i.m23621c(interfaceC6888g);
        }

        public b(AbstractC7140l<? super T> abstractC7140l, C7166d c7166d, C7075a c7075a, C6842e<? extends T> c6842e) {
            this.f21536g = abstractC7140l;
            this.f21537h = c7166d;
            this.f21538i = c7075a;
            this.f21539j = c6842e;
        }
    }

    public C6997k0(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2) {
        this.f21531a = c6842e;
        this.f21532b = c6842e2;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23433f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23433f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7166d c7166d = new C7166d();
        C7075a c7075a = new C7075a();
        b bVar = new b(abstractC7140l, c7166d, c7075a, this.f21532b);
        c7166d.m23963b(bVar);
        abstractC7140l.m23799l(c7166d);
        abstractC7140l.setProducer(c7075a);
        bVar.m23434J(this.f21531a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
