package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.NoSuchElementException;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.internal.producers.SingleProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6954b2<T> implements C6842e.b<T, T> {

    /* renamed from: a */
    public final boolean f21205a;

    /* renamed from: b */
    public final T f21206b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b2$a */
    public static final class a {

        /* renamed from: a */
        public static final C6954b2<?> f21207a = new C6954b2<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b2$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f21208f;

        /* renamed from: g */
        public final boolean f21209g;

        /* renamed from: h */
        public final T f21210h;

        /* renamed from: i */
        public T f21211i;

        /* renamed from: j */
        public boolean f21212j;

        /* renamed from: k */
        public boolean f21213k;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21213k) {
                return;
            }
            if (this.f21212j) {
                this.f21208f.setProducer(new SingleProducer(this.f21208f, this.f21211i));
            } else if (this.f21209g) {
                this.f21208f.setProducer(new SingleProducer(this.f21208f, this.f21210h));
            } else {
                this.f21208f.onError(new NoSuchElementException("Sequence contains no elements"));
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21213k) {
                C5874c.m19755I(th);
            } else {
                this.f21208f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21213k) {
                return;
            }
            if (!this.f21212j) {
                this.f21211i = t9;
                this.f21212j = true;
            } else {
                this.f21213k = true;
                this.f21208f.onError(new IllegalArgumentException("Sequence contains too many elements"));
                unsubscribe();
            }
        }

        public b(AbstractC7140l<? super T> abstractC7140l, boolean z9, T t9) {
            this.f21208f = abstractC7140l;
            this.f21209g = z9;
            this.f21210h = t9;
            m23798E(2L);
        }
    }

    public C6954b2() {
        this(false, null);
    }

    public C6954b2(T t9) {
        this(true, t9);
    }

    /* renamed from: g */
    public static <T> C6954b2<T> m23312g() {
        return (C6954b2<T>) a.f21207a;
    }

    public C6954b2(boolean z9, T t9) {
        this.f21205a = z9;
        this.f21206b = t9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23313f = m23313f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23313f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23313f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21205a, this.f21206b);
        abstractC7140l.m23799l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
