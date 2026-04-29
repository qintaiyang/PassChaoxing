package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.NoSuchElementException;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.internal.producers.SingleProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39737b2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final boolean f144429a;

    /* renamed from: b */
    public final T f144430b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b2$a */
    public static final class a {

        /* renamed from: a */
        public static final C39737b2<?> f144431a = new C39737b2<>();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b2$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144432f;

        /* renamed from: g */
        public final boolean f144433g;

        /* renamed from: h */
        public final T f144434h;

        /* renamed from: i */
        public T f144435i;

        /* renamed from: j */
        public boolean f144436j;

        /* renamed from: k */
        public boolean f144437k;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144437k) {
                return;
            }
            if (this.f144436j) {
                this.f144432f.setProducer(new SingleProducer(this.f144432f, this.f144435i));
            } else if (this.f144433g) {
                this.f144432f.setProducer(new SingleProducer(this.f144432f, this.f144434h));
            } else {
                this.f144432f.onError(new NoSuchElementException("Sequence contains no elements"));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144437k) {
                C33015c.m134136I(th2);
            } else {
                this.f144432f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144437k) {
                return;
            }
            if (!this.f144436j) {
                this.f144435i = t11;
                this.f144436j = true;
            } else {
                this.f144437k = true;
                this.f144432f.onError(new IllegalArgumentException("Sequence contains too many elements"));
                unsubscribe();
            }
        }

        public b(AbstractC39923l<? super T> abstractC39923l, boolean z11, T t11) {
            this.f144432f = abstractC39923l;
            this.f144433g = z11;
            this.f144434h = t11;
            m162244E(2L);
        }
    }

    public C39737b2() {
        this(false, null);
    }

    public C39737b2(T t11) {
        this(true, t11);
    }

    /* renamed from: g */
    public static <T> C39737b2<T> m161758g() {
        return (C39737b2<T>) a.f144431a;
    }

    public C39737b2(boolean z11, T t11) {
        this.f144429a = z11;
        this.f144430b = t11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161759f = m161759f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161759f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161759f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144429a, this.f144430b);
        abstractC39923l.m162245l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
