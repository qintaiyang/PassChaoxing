package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorThrowable;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39801o1<T, U, R> implements C39625e.b<C39625e<? extends R>, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends C39625e<? extends U>> f144902a;

    /* renamed from: b */
    public final InterfaceC39660p<? super T, ? super U, ? extends R> f144903b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.o1$a */
    public static class a implements InterfaceC39659o<T, C39625e<U>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f144904a;

        public a(InterfaceC39659o interfaceC39659o) {
            this.f144904a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<U> c39625eM161919f = m161919f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161919f;
        }

        /* renamed from: f */
        public C39625e<U> m161919f(T t11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<U> c39625eM161096s2 = C39625e.m161096s2((Iterable) this.f144904a.call(t11));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161096s2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.o1$b */
    public static final class b<T, U, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<? extends R>> f144905f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends C39625e<? extends U>> f144906g;

        /* renamed from: h */
        public final InterfaceC39660p<? super T, ? super U, ? extends R> f144907h;

        /* renamed from: i */
        public boolean f144908i;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144908i) {
                return;
            }
            this.f144905f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144908i) {
                C33015c.m134136I(th2);
            } else {
                this.f144908i = true;
                this.f144905f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144905f.onNext(this.f144906g.call(t11).m161267a3(new c(t11, this.f144907h)));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(OnErrorThrowable.addValueAsLastCause(th2, t11));
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144905f.setProducer(interfaceC39671g);
        }

        public b(AbstractC39923l<? super C39625e<? extends R>> abstractC39923l, InterfaceC39659o<? super T, ? extends C39625e<? extends U>> interfaceC39659o, InterfaceC39660p<? super T, ? super U, ? extends R> interfaceC39660p) {
            this.f144905f = abstractC39923l;
            this.f144906g = interfaceC39659o;
            this.f144907h = interfaceC39660p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.o1$c */
    public static final class c<T, U, R> implements InterfaceC39659o<U, R> {

        /* renamed from: a */
        public final T f144909a;

        /* renamed from: b */
        public final InterfaceC39660p<? super T, ? super U, ? extends R> f144910b;

        public c(T t11, InterfaceC39660p<? super T, ? super U, ? extends R> interfaceC39660p) {
            this.f144909a = t11;
            this.f144910b = interfaceC39660p;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public R call(U u11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            R rMo134209j = this.f144910b.mo134209j(this.f144909a, u11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return rMo134209j;
        }
    }

    /* renamed from: g */
    public static <T, U> InterfaceC39659o<T, C39625e<U>> m161917g(InterfaceC39659o<? super T, ? extends Iterable<? extends U>> interfaceC39659o) {
        return new a(interfaceC39659o);
    }

    public C39801o1(InterfaceC39659o<? super T, ? extends C39625e<? extends U>> interfaceC39659o, InterfaceC39660p<? super T, ? super U, ? extends R> interfaceC39660p) {
        this.f144902a = interfaceC39659o;
        this.f144903b = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161918f = m161918f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161918f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161918f(AbstractC39923l<? super C39625e<? extends R>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f144902a, this.f144903b);
        abstractC39923l.m162245l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
