package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39923l;
import p933rx.C39625e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39757f2<T, U> implements C39625e.b<T, T> {

    /* renamed from: a */
    public final C39625e<U> f144606a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f2$a */
    public class a extends AbstractC39923l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f144607f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f144608g;

        public a(AtomicBoolean atomicBoolean, C32791g c32791g) {
            this.f144607f = atomicBoolean;
            this.f144608g = c32791g;
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144608g.onError(th2);
            this.f144608g.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
            this.f144607f.set(true);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            unsubscribe();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.f2$b */
    public class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicBoolean f144610f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f144611g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC39923l abstractC39923l, AtomicBoolean atomicBoolean, C32791g c32791g) {
            super(abstractC39923l);
            this.f144610f = atomicBoolean;
            this.f144611g = c32791g;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144611g.onCompleted();
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144611g.onError(th2);
            unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144610f.get()) {
                this.f144611g.onNext(t11);
            } else {
                m162244E(1L);
            }
        }
    }

    public C39757f2(C39625e<U> c39625e) {
        this.f144606a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161819f = m161819f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161819f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161819f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        a aVar = new a(atomicBoolean, c32791g);
        abstractC39923l.m162245l(aVar);
        this.f144606a.m161157H6(aVar);
        b bVar = new b(abstractC39923l, atomicBoolean, c32791g);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
