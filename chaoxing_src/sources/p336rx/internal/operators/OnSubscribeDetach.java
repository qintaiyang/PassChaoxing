package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeDetach<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f20875a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeDetach$a */
    public static final class C6901a<T> implements InterfaceC6888g, InterfaceC7141m {

        /* renamed from: a */
        public final C6902b<T> f20876a;

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f20876a.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f20876a.m23169J(j9);
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f20876a.m23170K();
        }

        public C6901a(C6902b<T> c6902b) {
            this.f20876a = c6902b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeDetach$b */
    public static final class C6902b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AtomicReference<AbstractC7140l<? super T>> f20877f;

        /* renamed from: g */
        public final AtomicReference<InterfaceC6888g> f20878g = new AtomicReference<>();

        /* renamed from: h */
        public final AtomicLong f20879h = new AtomicLong();

        /* renamed from: J */
        public void m23169J(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
            InterfaceC6888g interfaceC6888g = this.f20878g.get();
            if (interfaceC6888g != null) {
                interfaceC6888g.request(j9);
                return;
            }
            C6946a.m23293b(this.f20879h, j9);
            InterfaceC6888g interfaceC6888g2 = this.f20878g.get();
            if (interfaceC6888g2 == null || interfaceC6888g2 == TerminatedProducer.INSTANCE) {
                return;
            }
            interfaceC6888g2.request(this.f20879h.getAndSet(0L));
        }

        /* renamed from: K */
        public void m23170K() {
            this.f20878g.lazySet(TerminatedProducer.INSTANCE);
            this.f20877f.lazySet(null);
            unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20878g.lazySet(TerminatedProducer.INSTANCE);
            AbstractC7140l<? super T> andSet = this.f20877f.getAndSet(null);
            if (andSet != null) {
                andSet.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20878g.lazySet(TerminatedProducer.INSTANCE);
            AbstractC7140l<? super T> andSet = this.f20877f.getAndSet(null);
            if (andSet != null) {
                andSet.onError(th);
            } else {
                C5874c.m19755I(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            AbstractC7140l<? super T> abstractC7140l = this.f20877f.get();
            if (abstractC7140l != null) {
                abstractC7140l.onNext(t9);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            if (C0764k.m594a(this.f20878g, null, interfaceC6888g)) {
                interfaceC6888g.request(this.f20879h.getAndSet(0L));
            } else if (this.f20878g.get() != TerminatedProducer.INSTANCE) {
                throw new IllegalStateException("Producer already set!");
            }
        }

        public C6902b(AbstractC7140l<? super T> abstractC7140l) {
            this.f20877f = new AtomicReference<>(abstractC7140l);
        }
    }

    public OnSubscribeDetach(C6842e<T> c6842e) {
        this.f20875a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23168f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23168f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6902b c6902b = new C6902b(abstractC7140l);
        C6901a c6901a = new C6901a(c6902b);
        abstractC7140l.m23799l(c6901a);
        abstractC7140l.setProducer(c6901a);
        this.f20875a.m22711H6(c6902b);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TerminatedProducer implements InterfaceC6888g {
        INSTANCE;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
        }
    }
}
