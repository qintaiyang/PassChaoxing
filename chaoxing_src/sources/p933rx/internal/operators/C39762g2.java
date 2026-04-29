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
/* renamed from: rx.internal.operators.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39762g2<T> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final InterfaceC39660p<? super T, Integer, Boolean> f144632a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g2$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public boolean f144633f;

        /* renamed from: g */
        public int f144634g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f144635h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144635h = abstractC39923l2;
            this.f144633f = true;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144635h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144635h.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (!this.f144633f) {
                this.f144635h.onNext(t11);
                return;
            }
            try {
                InterfaceC39660p<? super T, Integer, Boolean> interfaceC39660p = C39762g2.this.f144632a;
                int i11 = this.f144634g;
                this.f144634g = i11 + 1;
                if (interfaceC39660p.mo134209j(t11, Integer.valueOf(i11)).booleanValue()) {
                    m162244E(1L);
                } else {
                    this.f144633f = false;
                    this.f144635h.onNext(t11);
                }
            } catch (Throwable th2) {
                C39630a.m161404g(th2, this.f144635h, t11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.g2$b */
    public static class b implements InterfaceC39660p<T, Integer, Boolean> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f144637a;

        public b(InterfaceC39659o interfaceC39659o) {
            this.f144637a = interfaceC39659o;
        }

        /* renamed from: f */
        public Boolean m161827f(T t11, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean bool = (Boolean) this.f144637a.call(t11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p933rx.functions.InterfaceC39660p
        /* renamed from: j */
        public /* bridge */ /* synthetic */ Boolean mo134209j(Object obj, Integer num) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM161827f = m161827f(obj, num);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM161827f;
        }
    }

    /* renamed from: g */
    public static <T> InterfaceC39660p<T, Integer, Boolean> m161825g(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return new b(interfaceC39659o);
    }

    public C39762g2(InterfaceC39660p<? super T, Integer, Boolean> interfaceC39660p) {
        this.f144632a = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161826f = m161826f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161826f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161826f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
