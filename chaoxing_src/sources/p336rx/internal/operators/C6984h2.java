package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6984h2<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final AbstractC6889h f21448a;

    /* renamed from: b */
    public final C6842e<T> f21449b;

    /* renamed from: c */
    public final boolean f21450c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.h2$a */
    public static final class a<T> extends AbstractC7140l<T> implements InterfaceC6862a {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21451f;

        /* renamed from: g */
        public final boolean f21452g;

        /* renamed from: h */
        public final AbstractC6889h.a f21453h;

        /* renamed from: i */
        public C6842e<T> f21454i;

        /* renamed from: j */
        public Thread f21455j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.h2$a$a, reason: collision with other inner class name */
        public class C8010a implements InterfaceC6888g {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6888g f21456a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.internal.operators.h2$a$a$a, reason: collision with other inner class name */
            public class C8011a implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ long f21458a;

                public C8011a(long j9) {
                    this.f21458a = j9;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C8010a.this.f21456a.request(this.f21458a);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public C8010a(InterfaceC6888g interfaceC6888g) {
                this.f21456a = interfaceC6888g;
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (a.this.f21455j != Thread.currentThread()) {
                    a aVar = a.this;
                    if (aVar.f21452g) {
                        aVar.f21453h.schedule(new C8011a(j9));
                        return;
                    }
                }
                this.f21456a.request(j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                this.f21451f.onCompleted();
            } finally {
                this.f21453h.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                this.f21451f.onError(th);
            } finally {
                this.f21453h.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f21451f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21451f.setProducer(new C8010a(interfaceC6888g));
        }

        public a(AbstractC7140l<? super T> abstractC7140l, boolean z9, AbstractC6889h.a aVar, C6842e<T> c6842e) {
            this.f21451f = abstractC7140l;
            this.f21452g = z9;
            this.f21453h = aVar;
            this.f21454i = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<T> c6842e = this.f21454i;
            this.f21454i = null;
            this.f21455j = Thread.currentThread();
            c6842e.m22711H6(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C6984h2(C6842e<T> c6842e, AbstractC6889h abstractC6889h, boolean z9) {
        this.f21448a = abstractC6889h;
        this.f21449b = c6842e;
        this.f21450c = z9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23400f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23400f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f21448a.mo19979a();
        a aVar = new a(abstractC7140l, this.f21450c, aVarMo19979a, this.f21449b);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.m23799l(aVarMo19979a);
        aVarMo19979a.schedule(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
