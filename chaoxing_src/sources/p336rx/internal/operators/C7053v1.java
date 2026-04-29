package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C5930c;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6877p;
import p336rx.internal.producers.C7075a;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7053v1<T> implements C6842e.b<T, C6842e<T>> {

    /* renamed from: a */
    public final InterfaceC6877p<Integer, Throwable, Boolean> f21917a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v1$a */
    public static final class a<T> extends AbstractC7140l<C6842e<T>> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21918f;

        /* renamed from: g */
        public final InterfaceC6877p<Integer, Throwable, Boolean> f21919g;

        /* renamed from: h */
        public final AbstractC6889h.a f21920h;

        /* renamed from: i */
        public final C7166d f21921i;

        /* renamed from: j */
        public final C7075a f21922j;

        /* renamed from: k */
        public final AtomicInteger f21923k = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.v1$a$a, reason: collision with other inner class name */
        public class C8017a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ C6842e f21924a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.v1$a$a$a, reason: collision with other inner class name */
            public class C8018a extends AbstractC7140l<T> {

                /* renamed from: f */
                public boolean f21926f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC6862a f21927g;

                public C8018a(InterfaceC6862a interfaceC6862a) {
                    this.f21927g = interfaceC6862a;
                }

                @Override // p336rx.InterfaceC6848f
                public void onCompleted() {
                    if (this.f21926f) {
                        return;
                    }
                    this.f21926f = true;
                    a.this.f21918f.onCompleted();
                }

                @Override // p336rx.InterfaceC6848f
                public void onError(Throwable th) {
                    if (this.f21926f) {
                        return;
                    }
                    this.f21926f = true;
                    a aVar = a.this;
                    if (!aVar.f21919g.mo19828j(Integer.valueOf(aVar.f21923k.get()), th).booleanValue() || a.this.f21920h.isUnsubscribed()) {
                        a.this.f21918f.onError(th);
                    } else {
                        a.this.f21920h.schedule(this.f21927g);
                    }
                }

                @Override // p336rx.InterfaceC6848f
                public void onNext(T t9) {
                    if (this.f21926f) {
                        return;
                    }
                    a.this.f21918f.onNext(t9);
                    a.this.f21922j.m23620b(1L);
                }

                @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
                public void setProducer(InterfaceC6888g interfaceC6888g) {
                    a.this.f21922j.m23621c(interfaceC6888g);
                }
            }

            public C8017a(C6842e c6842e) {
                this.f21924a = c6842e;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.f21923k.incrementAndGet();
                C8018a c8018a = new C8018a(this);
                a.this.f21921i.m23963b(c8018a);
                this.f21924a.m22711H6(c8018a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: J, reason: merged with bridge method [inline-methods] */
        public void onNext(C6842e<T> c6842e) {
            this.f21920h.schedule(new C8017a(c6842e));
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21918f.onError(th);
        }

        public a(AbstractC7140l<? super T> abstractC7140l, InterfaceC6877p<Integer, Throwable, Boolean> interfaceC6877p, AbstractC6889h.a aVar, C7166d c7166d, C7075a c7075a) {
            this.f21918f = abstractC7140l;
            this.f21919g = interfaceC6877p;
            this.f21920h = aVar;
            this.f21921i = c7166d;
            this.f21922j = c7075a;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
        }
    }

    public C7053v1(InterfaceC6877p<Integer, Throwable, Boolean> interfaceC6877p) {
        this.f21917a = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super C6842e<T>> abstractC7140lM23544f = m23544f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23544f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super C6842e<T>> m23544f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = C5930c.m19990m().mo19979a();
        abstractC7140l.m23799l(aVarMo19979a);
        C7166d c7166d = new C7166d();
        abstractC7140l.m23799l(c7166d);
        C7075a c7075a = new C7075a();
        abstractC7140l.setProducer(c7075a);
        a aVar = new a(abstractC7140l, this.f21917a, aVarMo19979a, c7166d, c7075a);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
