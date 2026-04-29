package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.internal.util.UtilityFunctions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39766h1<T, U> implements C39625e.b<T, T>, InterfaceC39660p<U, U, Boolean> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends U> f144665a;

    /* renamed from: b */
    public final InterfaceC39660p<? super U, ? super U, Boolean> f144666b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h1$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public U f144667f;

        /* renamed from: g */
        public boolean f144668g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC39923l f144669h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144669h = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144669h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144669h.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                U uCall = C39766h1.this.f144665a.call(t11);
                U u11 = this.f144667f;
                this.f144667f = uCall;
                if (!this.f144668g) {
                    this.f144668g = true;
                    this.f144669h.onNext(t11);
                    return;
                }
                try {
                    if (C39766h1.this.f144666b.mo134209j(u11, uCall).booleanValue()) {
                        m162244E(1L);
                    } else {
                        this.f144669h.onNext(t11);
                    }
                } catch (Throwable th2) {
                    C39630a.m161404g(th2, this.f144669h, uCall);
                }
            } catch (Throwable th3) {
                C39630a.m161404g(th3, this.f144669h, t11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.h1$b */
    public static final class b {

        /* renamed from: a */
        public static final C39766h1<?, ?> f144671a = new C39766h1<>(UtilityFunctions.m162118c());
    }

    public C39766h1(InterfaceC39659o<? super T, ? extends U> interfaceC39659o) {
        this.f144665a = interfaceC39659o;
        this.f144666b = this;
    }

    /* renamed from: k */
    public static <T> C39766h1<T, T> m161843k() {
        return (C39766h1<T, T>) b.f144671a;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161845g = m161845g((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161845g;
    }

    /* renamed from: f */
    public Boolean m161844f(U u11, U u12) {
        boolean z11;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (u11 != u12 && (u11 == null || !u11.equals(u12))) {
            z11 = false;
        } else {
            z11 = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z11);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolValueOf;
    }

    /* renamed from: g */
    public AbstractC39923l<? super T> m161845g(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        a aVar = new a(abstractC39923l, abstractC39923l);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p933rx.functions.InterfaceC39660p
    /* renamed from: j */
    public /* bridge */ /* synthetic */ Boolean mo134209j(Object obj, Object obj2) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean boolM161844f = m161844f(obj, obj2);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return boolM161844f;
    }

    public C39766h1(InterfaceC39660p<? super U, ? super U, Boolean> interfaceC39660p) {
        this.f144665a = UtilityFunctions.m162118c();
        this.f144666b = interfaceC39660p;
    }
}
