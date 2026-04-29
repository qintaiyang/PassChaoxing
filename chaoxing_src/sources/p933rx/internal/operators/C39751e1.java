package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import e90.C32792h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.subjects.PublishSubject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.e1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39751e1<T, V> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final C39625e<? extends T> f144572a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends C39625e<V>> f144573b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.e1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ PublishSubject f144574f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f144575g;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.e1$a$a, reason: collision with other inner class name */
        public class C42296a implements InterfaceC39659o<V, T> {

            /* renamed from: a */
            public final /* synthetic */ Object f144577a;

            public C42296a(Object obj) {
                this.f144577a = obj;
            }

            @Override // p933rx.functions.InterfaceC39659o
            public T call(V v11) {
                NBSRunnableInstrumentation.preRunMethod(this);
                T t11 = (T) this.f144577a;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return t11;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, PublishSubject publishSubject, C32791g c32791g) {
            super(abstractC39923l);
            this.f144574f = publishSubject;
            this.f144575g = c32791g;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144574f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144575g.onError(th2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144574f.onNext(C39751e1.this.f144573b.call(t11).m161125B5(1).m161341o1(null).m161267a3(new C42296a(t11)));
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }
    }

    public C39751e1(C39625e<? extends T> c39625e, InterfaceC39659o<? super T, ? extends C39625e<V>> interfaceC39659o) {
        this.f144572a = c39625e;
        this.f144573b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161806f = m161806f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161806f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161806f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        PublishSubject publishSubjectM162325w7 = PublishSubject.m162325w7();
        abstractC39923l.m162245l(C39625e.m161046f3(publishSubjectM162325w7).m161157H6(C32792h.m133290e(c32791g)));
        a aVar = new a(abstractC39923l, publishSubjectM162325w7, c32791g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
