package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39760g0<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T> f144623a;

    /* renamed from: b */
    public final R f144624b;

    /* renamed from: c */
    public final InterfaceC39660p<R, ? super T, R> f144625c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.g0$a */
    public static final class a<T, R> extends AbstractC39794n<T, R> {

        /* renamed from: n */
        public final InterfaceC39660p<R, ? super T, R> f144626n;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                this.f144839h = this.f144626n.mo134209j(this.f144839h, t11);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                this.f144837f.onError(th2);
            }
        }

        public a(AbstractC39923l<? super R> abstractC39923l, R r11, InterfaceC39660p<R, ? super T, R> interfaceC39660p) {
            super(abstractC39923l);
            this.f144839h = r11;
            this.f144838g = true;
            this.f144626n = interfaceC39660p;
        }
    }

    public C39760g0(C39625e<T> c39625e, R r11, InterfaceC39660p<R, ? super T, R> interfaceC39660p) {
        this.f144623a = c39625e;
        this.f144624b = r11;
        this.f144625c = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161822f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161822f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new a(abstractC39923l, this.f144624b, this.f144625c).m161903T(this.f144623a);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
