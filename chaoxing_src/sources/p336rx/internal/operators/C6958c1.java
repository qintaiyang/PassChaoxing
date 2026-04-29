package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6958c1<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final long f21236a;

    /* renamed from: b */
    public final TimeUnit f21237b;

    /* renamed from: c */
    public final AbstractC6889h f21238c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c1$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final b<T> f21239f;

        /* renamed from: g */
        public final AbstractC7140l<?> f21240g;

        /* renamed from: h */
        public final /* synthetic */ C7166d f21241h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC6889h.a f21242i;

        /* renamed from: j */
        public final /* synthetic */ C5820g f21243j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.c1$a$a, reason: collision with other inner class name */
        public class C8005a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ int f21245a;

            public C8005a(int i9) {
                this.f21245a = i9;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                aVar.f21239f.m23323b(this.f21245a, aVar.f21243j, aVar.f21240g);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, C7166d c7166d, AbstractC6889h.a aVar, C5820g c5820g) {
            super(abstractC7140l);
            this.f21241h = c7166d;
            this.f21242i = aVar;
            this.f21243j = c5820g;
            this.f21239f = new b<>();
            this.f21240g = this;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21239f.m23324c(this.f21243j, this);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21243j.onError(th);
            unsubscribe();
            this.f21239f.m23322a();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            int iM23325d = this.f21239f.m23325d(t9);
            C7166d c7166d = this.f21241h;
            AbstractC6889h.a aVar = this.f21242i;
            C8005a c8005a = new C8005a(iM23325d);
            C6958c1 c6958c1 = C6958c1.this;
            c7166d.m23963b(aVar.schedule(c8005a, c6958c1.f21236a, c6958c1.f21237b));
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c1$b */
    public static final class b<T> {

        /* renamed from: a */
        public int f21247a;

        /* renamed from: b */
        public T f21248b;

        /* renamed from: c */
        public boolean f21249c;

        /* renamed from: d */
        public boolean f21250d;

        /* renamed from: e */
        public boolean f21251e;

        /* renamed from: a */
        public synchronized void m23322a() {
            this.f21247a++;
            this.f21248b = null;
            this.f21249c = false;
        }

        /* renamed from: b */
        public void m23323b(int i9, AbstractC7140l<T> abstractC7140l, AbstractC7140l<?> abstractC7140l2) {
            synchronized (this) {
                if (!this.f21251e && this.f21249c && i9 == this.f21247a) {
                    T t9 = this.f21248b;
                    this.f21248b = null;
                    this.f21249c = false;
                    this.f21251e = true;
                    try {
                        abstractC7140l.onNext(t9);
                        synchronized (this) {
                            try {
                                if (this.f21250d) {
                                    abstractC7140l.onCompleted();
                                } else {
                                    this.f21251e = false;
                                }
                            } finally {
                            }
                        }
                    } catch (Throwable th) {
                        C6847a.m22958g(th, abstractC7140l2, t9);
                    }
                }
            }
        }

        /* renamed from: c */
        public void m23324c(AbstractC7140l<T> abstractC7140l, AbstractC7140l<?> abstractC7140l2) {
            synchronized (this) {
                try {
                    if (this.f21251e) {
                        this.f21250d = true;
                        return;
                    }
                    T t9 = this.f21248b;
                    boolean z9 = this.f21249c;
                    this.f21248b = null;
                    this.f21249c = false;
                    this.f21251e = true;
                    if (z9) {
                        try {
                            abstractC7140l.onNext(t9);
                        } catch (Throwable th) {
                            C6847a.m22958g(th, abstractC7140l2, t9);
                            return;
                        }
                    }
                    abstractC7140l.onCompleted();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: d */
        public synchronized int m23325d(T t9) {
            int i9;
            this.f21248b = t9;
            this.f21249c = true;
            i9 = this.f21247a + 1;
            this.f21247a = i9;
            return i9;
        }
    }

    public C6958c1(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        this.f21236a = j9;
        this.f21237b = timeUnit;
        this.f21238c = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23321f = m23321f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23321f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23321f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21238c.mo19979a();
        C5820g c5820g = new C5820g(abstractC7140l);
        C7166d c7166d = new C7166d();
        c5820g.m23799l(aVarMo19979a);
        c5820g.m23799l(c7166d);
        a aVar = new a(abstractC7140l, c7166d, aVarMo19979a, c5820g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
