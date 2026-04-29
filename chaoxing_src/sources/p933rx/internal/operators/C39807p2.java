package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39807p2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39660p<? super T, ? super Integer, Boolean> f144942a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.p2$a */
    public class a implements InterfaceC39660p<T, Integer, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f144943a;

        public a(InterfaceC39659o interfaceC39659o) {
            this.f144943a = interfaceC39659o;
        }

        /* renamed from: f */
        public Boolean m161931f(T t11, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = (Boolean) this.f144943a.call(t11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo134209j(Object obj, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM161931f = m161931f(obj, num);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM161931f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p2$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public int f144944f;

        /* renamed from: g */
        public boolean f144945g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f144946h;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                InterfaceC39660p<? super T, ? super Integer, Boolean> interfaceC39660p = C39807p2.this.f144942a;
                int i11 = this.f144944f;
                this.f144944f = i11 + 1;
                if (interfaceC39660p.mo134209j(t11, Integer.valueOf(i11)).booleanValue()) {
                    this.f144946h.onNext(t11);
                    return;
                }
                this.f144945g = true;
                this.f144946h.onCompleted();
                unsubscribe();
            } catch (Throwable th2) {
                this.f144945g = true;
                C39630a.m161404g(th2, this.f144946h, t11);
                unsubscribe();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC39923l abstractC39923l, boolean z11, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l, z11);
            this.f144946h = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144945g) {
                return;
            }
            this.f144946h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f144945g) {
                return;
            }
            this.f144946h.onError(th2);
        }
    }

    public C39807p2(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        this(new a(interfaceC39659o));
    }

    public C39807p2(InterfaceC39660p<? super T, ? super Integer, Boolean> interfaceC39660p) {
        this.f144942a = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161930f = m161930f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161930f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161930f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, false, abstractC39923l);
        abstractC39923l.m162245l(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
