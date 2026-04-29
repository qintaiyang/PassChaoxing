package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import java.util.Iterator;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.c3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6960c3<T1, T2, R> implements C6842e.b<R, T1> {

    /* renamed from: a */
    public final Iterable<? extends T2> f21256a;

    /* renamed from: b */
    public final InterfaceC6877p<? super T1, ? super T2, ? extends R> f21257b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.c3$a */
    public class a extends AbstractC7140l<T1> {

        /* renamed from: f */
        public boolean f21258f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC7140l f21259g;

        /* renamed from: h */
        public final /* synthetic */ Iterator f21260h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2, Iterator it) {
            super(abstractC7140l);
            this.f21259g = abstractC7140l2;
            this.f21260h = it;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21258f) {
                return;
            }
            this.f21258f = true;
            this.f21259g.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f21258f) {
                C6847a.m22956e(th);
            } else {
                this.f21258f = true;
                this.f21259g.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T1 t12) {
            if (this.f21258f) {
                return;
            }
            try {
                this.f21259g.onNext(C6960c3.this.f21257b.mo19828j(t12, (Object) this.f21260h.next()));
                if (this.f21260h.hasNext()) {
                    return;
                }
                onCompleted();
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }
    }

    public C6960c3(Iterable<? extends T2> iterable, InterfaceC6877p<? super T1, ? super T2, ? extends R> interfaceC6877p) {
        this.f21256a = iterable;
        this.f21257b = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T1> abstractC7140lM23327f = m23327f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23327f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T1> m23327f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Iterator<? extends T2> it = this.f21256a.iterator();
        try {
            if (!it.hasNext()) {
                abstractC7140l.onCompleted();
                AbstractC7140l<? super T1> abstractC7140lM19602d = C5821h.m19602d();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return abstractC7140lM19602d;
            }
            a aVar = new a(abstractC7140l, abstractC7140l, it);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
            AbstractC7140l<? super T1> abstractC7140lM19602d2 = C5821h.m19602d();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC7140lM19602d2;
        }
    }
}
