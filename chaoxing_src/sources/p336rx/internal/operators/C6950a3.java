package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.a3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6950a3<T, U, R> implements C6842e.b<R, T> {

    /* renamed from: c */
    public static final Object f21179c = new Object();

    /* renamed from: a */
    public final InterfaceC6877p<? super T, ? super U, ? extends R> f21180a;

    /* renamed from: b */
    public final C6842e<? extends U> f21181b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a3$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f21182f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21183g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC7140l abstractC7140l, boolean z9, AtomicReference atomicReference, C5820g c5820g) {
            super(abstractC7140l, z9);
            this.f21182f = atomicReference;
            this.f21183g = c5820g;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21183g.onCompleted();
            this.f21183g.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21183g.onError(th);
            this.f21183g.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            Object obj = this.f21182f.get();
            if (obj != C6950a3.f21179c) {
                try {
                    this.f21183g.onNext(C6950a3.this.f21180a.mo19828j(t9, obj));
                } catch (Throwable th) {
                    C6847a.m22957f(th, this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.a3$b */
    public class b extends AbstractC7140l<U> {

        /* renamed from: f */
        public final /* synthetic */ AtomicReference f21185f;

        /* renamed from: g */
        public final /* synthetic */ C5820g f21186g;

        public b(AtomicReference atomicReference, C5820g c5820g) {
            this.f21185f = atomicReference;
            this.f21186g = c5820g;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21185f.get() == C6950a3.f21179c) {
                this.f21186g.onCompleted();
                this.f21186g.unsubscribe();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21186g.onError(th);
            this.f21186g.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
            this.f21185f.set(u9);
        }
    }

    public C6950a3(C6842e<? extends U> c6842e, InterfaceC6877p<? super T, ? super U, ? extends R> interfaceC6877p) {
        this.f21181b = c6842e;
        this.f21180a = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23306f = m23306f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23306f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23306f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C5820g c5820g = new C5820g(abstractC7140l, false);
        abstractC7140l.m23799l(c5820g);
        AtomicReference atomicReference = new AtomicReference(f21179c);
        a aVar = new a(c5820g, true, atomicReference, c5820g);
        b bVar = new b(atomicReference, c5820g);
        c5820g.m23799l(aVar);
        c5820g.m23799l(bVar);
        this.f21181b.m22711H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return aVar;
    }
}
