package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;
import p933rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39832u2<T> implements C39625e.b<List<T>, T> {

    /* renamed from: c */
    public static final Comparator f145115c = new c();

    /* renamed from: a */
    public final Comparator<? super T> f145116a;

    /* renamed from: b */
    public final int f145117b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$a */
    public class a implements Comparator<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39660p f145118a;

        public a(InterfaceC39660p interfaceC39660p) {
            this.f145118a = interfaceC39660p;
        }

        @Override // java.util.Comparator
        public int compare(T t11, T t12) {
            return ((Integer) this.f145118a.mo134209j(t11, t12)).intValue();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public List<T> f145120f;

        /* renamed from: g */
        public boolean f145121g;

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f145122h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39923l f145123i;

        public b(SingleDelayedProducer singleDelayedProducer, AbstractC39923l abstractC39923l) {
            this.f145122h = singleDelayedProducer;
            this.f145123i = abstractC39923l;
            this.f145120f = new ArrayList(C39832u2.this.f145117b);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145121g) {
                return;
            }
            this.f145121g = true;
            List<T> list = this.f145120f;
            this.f145120f = null;
            try {
                Collections.sort(list, C39832u2.this.f145116a);
                this.f145122h.setValue(list);
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145123i.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145121g) {
                return;
            }
            this.f145120f.add(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$c */
    public static final class c implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }

    public C39832u2(int i11) {
        this.f145116a = f145115c;
        this.f145117b = i11;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161986f = m161986f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161986f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161986f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC39923l);
        b bVar = new b(singleDelayedProducer, abstractC39923l);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }

    public C39832u2(InterfaceC39660p<? super T, ? super T, Integer> interfaceC39660p, int i11) {
        this.f145117b = i11;
        this.f145116a = new a(interfaceC39660p);
    }
}
