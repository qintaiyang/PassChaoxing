package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39647c;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39804p<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T> f144925a;

    /* renamed from: b */
    public final InterfaceCallableC39658n<R> f144926b;

    /* renamed from: c */
    public final InterfaceC39647c<R, ? super T> f144927c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.p$a */
    public static final class a<T, R> extends AbstractC39799o<T, R> {

        /* renamed from: o */
        public final InterfaceC39647c<R, ? super T> f144928o;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144882n) {
                return;
            }
            try {
                this.f144928o.mo161446j(this.f144839h, t11);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        public a(AbstractC39923l<? super R> abstractC39923l, R r11, InterfaceC39647c<R, ? super T> interfaceC39647c) {
            super(abstractC39923l);
            this.f144839h = r11;
            this.f144838g = true;
            this.f144928o = interfaceC39647c;
        }
    }

    public C39804p(C39625e<T> c39625e, InterfaceCallableC39658n<R> interfaceCallableC39658n, InterfaceC39647c<R, ? super T> interfaceC39647c) {
        this.f144925a = c39625e;
        this.f144926b = interfaceCallableC39658n;
        this.f144927c = interfaceC39647c;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161923f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161923f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new a(abstractC39923l, this.f144926b.call(), this.f144927c).m161903T(this.f144925a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            abstractC39923l.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
