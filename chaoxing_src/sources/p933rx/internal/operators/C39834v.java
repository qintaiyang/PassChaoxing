package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.Arrays;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39834v<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final InterfaceC39631f<? super T> f145129a;

    /* renamed from: b */
    public final C39625e<T> f145130b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.v$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f145131f;

        /* renamed from: g */
        public final InterfaceC39631f<? super T> f145132g;

        /* renamed from: h */
        public boolean f145133h;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145133h) {
                return;
            }
            try {
                this.f145132g.onCompleted();
                this.f145133h = true;
                this.f145131f.onCompleted();
            } catch (Throwable th2) {
                C39630a.m161403f(th2, this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145133h) {
                C33015c.m134136I(th2);
                return;
            }
            this.f145133h = true;
            try {
                this.f145132g.onError(th2);
                this.f145131f.onError(th2);
            } catch (Throwable th3) {
                C39630a.m161402e(th3);
                this.f145131f.onError(new CompositeException(Arrays.asList(th2, th3)));
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145133h) {
                return;
            }
            try {
                this.f145132g.onNext(t11);
                this.f145131f.onNext(t11);
            } catch (Throwable th2) {
                C39630a.m161404g(th2, this, t11);
            }
        }

        public a(AbstractC39923l<? super T> abstractC39923l, InterfaceC39631f<? super T> interfaceC39631f) {
            super(abstractC39923l);
            this.f145131f = abstractC39923l;
            this.f145132g = interfaceC39631f;
        }
    }

    public C39834v(C39625e<T> c39625e, InterfaceC39631f<? super T> interfaceC39631f) {
        this.f145130b = c39625e;
        this.f145129a = interfaceC39631f;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161988f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161988f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f145130b.m161157H6(new a(abstractC39923l, this.f145129a));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
