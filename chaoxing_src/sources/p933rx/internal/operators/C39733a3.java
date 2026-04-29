package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39660p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.a3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39733a3<T, U, R> implements C39625e.b<R, T> {

    /* renamed from: c */
    public static final Object f144403c = new Object();

    /* renamed from: a */
    public final InterfaceC39660p<? super T, ? super U, ? extends R> f144404a;

    /* renamed from: b */
    public final C39625e<? extends U> f144405b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a3$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f144406f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f144407g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC39923l abstractC39923l, boolean z11, AtomicReference atomicReference, C32791g c32791g) {
            super(abstractC39923l, z11);
            this.f144406f = atomicReference;
            this.f144407g = c32791g;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144407g.onCompleted();
            this.f144407g.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144407g.onError(th2);
            this.f144407g.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            Object obj = this.f144406f.get();
            if (obj != C39733a3.f144403c) {
                try {
                    this.f144407g.onNext(C39733a3.this.f144404a.mo134209j(t11, obj));
                } catch (Throwable th2) {
                    C39630a.m161403f(th2, this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a3$b */
    public class b extends AbstractC39923l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f144409f;

        /* renamed from: g */
        public final /* synthetic */ C32791g f144410g;

        public b(AtomicReference atomicReference, C32791g c32791g) {
            this.f144409f = atomicReference;
            this.f144410g = c32791g;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f144409f.get() == C39733a3.f144403c) {
                this.f144410g.onCompleted();
                this.f144410g.unsubscribe();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144410g.onError(th2);
            this.f144410g.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
            this.f144409f.set(u11);
        }
    }

    public C39733a3(C39625e<? extends U> c39625e, InterfaceC39660p<? super T, ? super U, ? extends R> interfaceC39660p) {
        this.f144405b = c39625e;
        this.f144404a = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161752f = m161752f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161752f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161752f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C32791g c32791g = new C32791g(abstractC39923l, false);
        abstractC39923l.m162245l(c32791g);
        AtomicReference atomicReference = new AtomicReference(f144403c);
        a aVar = new a(c32791g, true, atomicReference, c32791g);
        b bVar = new b(atomicReference, c32791g);
        c32791g.m162245l(aVar);
        c32791g.m162245l(bVar);
        this.f144405b.m161157H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
