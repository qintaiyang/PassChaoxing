package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import java.util.Iterator;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39743c3<T1, T2, R> implements C39625e.b<R, T1> {

    /* renamed from: a */
    public final Iterable<? extends T2> f144480a;

    /* renamed from: b */
    public final InterfaceC39660p<? super T1, ? super T2, ? extends R> f144481b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c3$a */
    public class a extends AbstractC39923l<T1> {

        /* renamed from: f */
        public boolean f144482f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC39923l f144483g;

        /* renamed from: h */
        public final /* synthetic */ Iterator f144484h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2, Iterator it) {
            super(abstractC39923l);
            this.f144483g = abstractC39923l2;
            this.f144484h = it;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144482f) {
                return;
            }
            this.f144482f = true;
            this.f144483g.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144482f) {
                C39630a.m161402e(th2);
            } else {
                this.f144482f = true;
                this.f144483g.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T1 t12) {
            if (this.f144482f) {
                return;
            }
            try {
                this.f144483g.onNext(C39743c3.this.f144481b.mo134209j(t12, (Object) this.f144484h.next()));
                if (this.f144484h.hasNext()) {
                    return;
                }
                onCompleted();
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }
    }

    public C39743c3(Iterable<? extends T2> iterable, InterfaceC39660p<? super T1, ? super T2, ? extends R> interfaceC39660p) {
        this.f144480a = iterable;
        this.f144481b = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T1> abstractC39923lM161773f = m161773f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161773f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T1> m161773f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Iterator<? extends T2> it = this.f144480a.iterator();
        try {
            if (!it.hasNext()) {
                abstractC39923l.onCompleted();
                AbstractC39923l<? super T1> abstractC39923lM133289d = C32792h.m133289d();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC39923lM133289d;
            }
            a aVar = new a(abstractC39923l, abstractC39923l, it);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
            AbstractC39923l<? super T1> abstractC39923lM133289d2 = C32792h.m133289d();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC39923lM133289d2;
        }
    }
}
