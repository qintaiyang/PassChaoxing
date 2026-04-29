package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39827t2<T> implements C39625e.b<List<T>, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f145081f;

        /* renamed from: g */
        public List<T> f145082g = new LinkedList();

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f145083h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC39923l f145084i;

        public a(SingleDelayedProducer singleDelayedProducer, AbstractC39923l abstractC39923l) {
            this.f145083h = singleDelayedProducer;
            this.f145084i = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145081f) {
                return;
            }
            this.f145081f = true;
            try {
                ArrayList arrayList = new ArrayList(this.f145082g);
                this.f145082g = null;
                this.f145083h.setValue(arrayList);
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145084i.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145081f) {
                return;
            }
            this.f145082g.add(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t2$b */
    public static final class b {

        /* renamed from: a */
        public static final C39827t2<Object> f145086a = new C39827t2<>();
    }

    /* renamed from: g */
    public static <T> C39827t2<T> m161973g() {
        return (C39827t2<T>) b.f145086a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161974f = m161974f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161974f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161974f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC39923l);
        a aVar = new a(singleDelayedProducer, abstractC39923l);
        abstractC39923l.m162245l(aVar);
        abstractC39923l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
