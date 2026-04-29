package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.NoSuchElementException;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6972f0<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final C6842e<T> f21368a;

    /* renamed from: b */
    public final InterfaceC6877p<T, T, T> f21369b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f0$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21370a;

        public a(b bVar) {
            this.f21370a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21370a.m23369J(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f0$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: j */
        public static final Object f21372j = new Object();

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21373f;

        /* renamed from: g */
        public final InterfaceC6877p<T, T, T> f21374g;

        /* renamed from: h */
        public T f21375h = (T) f21372j;

        /* renamed from: i */
        public boolean f21376i;

        /* renamed from: J */
        public void m23369J(long j9) {
            if (j9 >= 0) {
                if (j9 != 0) {
                    m23798E(Long.MAX_VALUE);
                }
            } else {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21376i) {
                return;
            }
            this.f21376i = true;
            T t9 = this.f21375h;
            if (t9 == f21372j) {
                this.f21373f.onError(new NoSuchElementException());
            } else {
                this.f21373f.onNext(t9);
                this.f21373f.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21376i) {
                C5874c.m19755I(th);
            } else {
                this.f21376i = true;
                this.f21373f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21376i) {
                return;
            }
            T t10 = this.f21375h;
            if (t10 == f21372j) {
                this.f21375h = t9;
                return;
            }
            try {
                this.f21375h = this.f21374g.mo19828j(t10, t9);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        public b(AbstractC7140l<? super T> abstractC7140l, InterfaceC6877p<T, T, T> interfaceC6877p) {
            this.f21373f = abstractC7140l;
            this.f21374g = interfaceC6877p;
            m23798E(0L);
        }
    }

    public C6972f0(C6842e<T> c6842e, InterfaceC6877p<T, T, T> interfaceC6877p) {
        this.f21368a = c6842e;
        this.f21369b = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23368f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23368f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21369b);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        this.f21368a.m22711H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
