package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5821h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.observables.AbstractC7150c;
import p336rx.subjects.AbstractC7160d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7028q1<T, R> extends AbstractC7150c<R> {

    /* renamed from: b */
    public final C6842e<? extends T> f21761b;

    /* renamed from: c */
    public final Object f21762c;

    /* renamed from: d */
    public final InterfaceCallableC6875n<? extends AbstractC7160d<? super T, ? extends R>> f21763d;

    /* renamed from: e */
    public final AtomicReference<AbstractC7160d<? super T, ? extends R>> f21764e;

    /* renamed from: f */
    public final List<AbstractC7140l<? super R>> f21765f;

    /* renamed from: g */
    public AbstractC7140l<T> f21766g;

    /* renamed from: h */
    public InterfaceC7141m f21767h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q1$a */
    public class a implements C6842e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ Object f21768a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f21769b;

        /* renamed from: c */
        public final /* synthetic */ List f21770c;

        public a(Object obj, AtomicReference atomicReference, List list) {
            this.f21768a = obj;
            this.f21769b = atomicReference;
            this.f21770c = list;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23496f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23496f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f21768a) {
                try {
                    if (this.f21769b.get() == null) {
                        this.f21770c.add(abstractC7140l);
                    } else {
                        ((AbstractC7160d) this.f21769b.get()).m22711H6(abstractC7140l);
                    }
                } catch (Throwable th) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q1$b */
    public class b implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f21771a;

        public b(AtomicReference atomicReference) {
            this.f21771a = atomicReference;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (C7028q1.this.f21762c) {
                try {
                    if (C7028q1.this.f21767h == this.f21771a.get()) {
                        C7028q1 c7028q1 = C7028q1.this;
                        AbstractC7140l<T> abstractC7140l = c7028q1.f21766g;
                        c7028q1.f21766g = null;
                        c7028q1.f21767h = null;
                        c7028q1.f21764e.set(null);
                        if (abstractC7140l != null) {
                            abstractC7140l.unsubscribe();
                        }
                        return;
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q1$c */
    public class c extends AbstractC7140l<R> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f21773f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f21773f = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21773f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21773f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(R r9) {
            this.f21773f.onNext(r9);
        }
    }

    public C7028q1(C6842e<? extends T> c6842e, InterfaceCallableC6875n<? extends AbstractC7160d<? super T, ? extends R>> interfaceCallableC6875n) {
        this(new Object(), new AtomicReference(), new ArrayList(), c6842e, interfaceCallableC6875n);
    }

    public C7028q1(Object obj, AtomicReference<AbstractC7160d<? super T, ? extends R>> atomicReference, List<AbstractC7140l<? super R>> list, C6842e<? extends T> c6842e, InterfaceCallableC6875n<? extends AbstractC7160d<? super T, ? extends R>> interfaceCallableC6875n) {
        super(new a(obj, atomicReference, list));
        this.f21762c = obj;
        this.f21764e = atomicReference;
        this.f21765f = list;
        this.f21761b = c6842e;
        this.f21763d = interfaceCallableC6875n;
    }

    @Override // p336rx.observables.AbstractC7150c
    /* renamed from: y7 */
    public void mo23251y7(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        AbstractC7140l<T> abstractC7140l;
        synchronized (this.f21762c) {
            try {
                if (this.f21766g != null) {
                    interfaceC6863b.call(this.f21767h);
                    return;
                }
                AbstractC7160d<? super T, ? extends R> abstractC7160dCall = this.f21763d.call();
                this.f21766g = C5821h.m19603e(abstractC7160dCall);
                AtomicReference atomicReference = new AtomicReference();
                atomicReference.set(C7167e.m23964a(new b(atomicReference)));
                this.f21767h = (InterfaceC7141m) atomicReference.get();
                for (AbstractC7140l<? super R> abstractC7140l2 : this.f21765f) {
                    abstractC7160dCall.m22711H6(new c(abstractC7140l2, abstractC7140l2));
                }
                this.f21765f.clear();
                this.f21764e.set(abstractC7160dCall);
                interfaceC6863b.call(this.f21767h);
                synchronized (this.f21762c) {
                    abstractC7140l = this.f21766g;
                }
                if (abstractC7140l != null) {
                    this.f21761b.m22902p5(abstractC7140l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
