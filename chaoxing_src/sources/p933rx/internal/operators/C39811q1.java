package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32792h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.observables.AbstractC39933c;
import p933rx.subjects.AbstractC39943d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39811q1<T, R> extends AbstractC39933c<R> {

    /* renamed from: b */
    public final C39625e<? extends T> f144985b;

    /* renamed from: c */
    public final Object f144986c;

    /* renamed from: d */
    public final InterfaceCallableC39658n<? extends AbstractC39943d<? super T, ? extends R>> f144987d;

    /* renamed from: e */
    public final AtomicReference<AbstractC39943d<? super T, ? extends R>> f144988e;

    /* renamed from: f */
    public final List<AbstractC39923l<? super R>> f144989f;

    /* renamed from: g */
    public AbstractC39923l<T> f144990g;

    /* renamed from: h */
    public InterfaceC39924m f144991h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q1$a */
    public class a implements C39625e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ Object f144992a;

        /* renamed from: b */
        public final /* synthetic */ AtomicReference f144993b;

        /* renamed from: c */
        public final /* synthetic */ List f144994c;

        public a(Object obj, AtomicReference atomicReference, List list) {
            this.f144992a = obj;
            this.f144993b = atomicReference;
            this.f144994c = list;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161942f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161942f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (this.f144992a) {
                try {
                    if (this.f144993b.get() == null) {
                        this.f144994c.add(abstractC39923l);
                    } else {
                        ((AbstractC39943d) this.f144993b.get()).m161157H6(abstractC39923l);
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.q1$b */
    public class b implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f144995a;

        public b(AtomicReference atomicReference) {
            this.f144995a = atomicReference;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            synchronized (C39811q1.this.f144986c) {
                try {
                    if (C39811q1.this.f144991h == this.f144995a.get()) {
                        C39811q1 c39811q1 = C39811q1.this;
                        AbstractC39923l<T> abstractC39923l = c39811q1.f144990g;
                        c39811q1.f144990g = null;
                        c39811q1.f144991h = null;
                        c39811q1.f144988e.set(null);
                        if (abstractC39923l != null) {
                            abstractC39923l.unsubscribe();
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
    public class c extends AbstractC39923l<R> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f144997f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC39923l abstractC39923l, AbstractC39923l abstractC39923l2) {
            super(abstractC39923l);
            this.f144997f = abstractC39923l2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144997f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144997f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(R r11) {
            this.f144997f.onNext(r11);
        }
    }

    public C39811q1(C39625e<? extends T> c39625e, InterfaceCallableC39658n<? extends AbstractC39943d<? super T, ? extends R>> interfaceCallableC39658n) {
        this(new Object(), new AtomicReference(), new ArrayList(), c39625e, interfaceCallableC39658n);
    }

    public C39811q1(Object obj, AtomicReference<AbstractC39943d<? super T, ? extends R>> atomicReference, List<AbstractC39923l<? super R>> list, C39625e<? extends T> c39625e, InterfaceCallableC39658n<? extends AbstractC39943d<? super T, ? extends R>> interfaceCallableC39658n) {
        super(new a(obj, atomicReference, list));
        this.f144986c = obj;
        this.f144988e = atomicReference;
        this.f144989f = list;
        this.f144985b = c39625e;
        this.f144987d = interfaceCallableC39658n;
    }

    @Override // p933rx.observables.AbstractC39933c
    /* renamed from: y7 */
    public void mo161697y7(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        AbstractC39923l<T> abstractC39923l;
        synchronized (this.f144986c) {
            try {
                if (this.f144990g != null) {
                    interfaceC39646b.call(this.f144991h);
                    return;
                }
                AbstractC39943d<? super T, ? extends R> abstractC39943dCall = this.f144987d.call();
                this.f144990g = C32792h.m133290e(abstractC39943dCall);
                AtomicReference atomicReference = new AtomicReference();
                atomicReference.set(C39950e.m162410a(new b(atomicReference)));
                this.f144991h = (InterfaceC39924m) atomicReference.get();
                for (AbstractC39923l<? super R> abstractC39923l2 : this.f144989f) {
                    abstractC39943dCall.m161157H6(new c(abstractC39923l2, abstractC39923l2));
                }
                this.f144989f.clear();
                this.f144988e.set(abstractC39943dCall);
                interfaceC39646b.call(this.f144991h);
                synchronized (this.f144986c) {
                    abstractC39923l = this.f144990g;
                }
                if (abstractC39923l != null) {
                    this.f144985b.m161348p5(abstractC39923l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
