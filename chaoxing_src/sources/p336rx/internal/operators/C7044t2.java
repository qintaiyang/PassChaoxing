package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7044t2<T> implements C6842e.b<List<T>, T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t2$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f21857f;

        /* renamed from: g */
        public List<T> f21858g = new LinkedList();

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f21859h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC7140l f21860i;

        public a(SingleDelayedProducer singleDelayedProducer, AbstractC7140l abstractC7140l) {
            this.f21859h = singleDelayedProducer;
            this.f21860i = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21857f) {
                return;
            }
            this.f21857f = true;
            try {
                ArrayList arrayList = new ArrayList(this.f21858g);
                this.f21858g = null;
                this.f21859h.setValue(arrayList);
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21860i.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21857f) {
                return;
            }
            this.f21858g.add(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.t2$b */
    public static final class b {

        /* renamed from: a */
        public static final C7044t2<Object> f21862a = new C7044t2<>();
    }

    /* renamed from: g */
    public static <T> C7044t2<T> m23527g() {
        return (C7044t2<T>) b.f21862a;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23528f = m23528f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23528f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23528f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC7140l);
        a aVar = new a(singleDelayedProducer, abstractC7140l);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
