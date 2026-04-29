package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import e90.C5820g;
import f90.C5874c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.producers.C7075a;
import p336rx.internal.util.ExceptionsUtils;
import p336rx.internal.util.ScalarSynchronousObservable;
import p336rx.internal.util.atomic.C7122d;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7026q<T, R> implements C6842e.a<R> {

    /* renamed from: e */
    public static final int f21729e = 0;

    /* renamed from: f */
    public static final int f21730f = 1;

    /* renamed from: g */
    public static final int f21731g = 2;

    /* renamed from: a */
    public final C6842e<? extends T> f21732a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends C6842e<? extends R>> f21733b;

    /* renamed from: c */
    public final int f21734c;

    /* renamed from: d */
    public final int f21735d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ d f21736a;

        public a(d dVar) {
            this.f21736a = dVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21736a.m23494V(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$b */
    public static final class b<T, R> implements InterfaceC6888g {

        /* renamed from: a */
        public final R f21738a;

        /* renamed from: b */
        public final d<T, R> f21739b;

        /* renamed from: c */
        public boolean f21740c;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (this.f21740c || j9 <= 0) {
                return;
            }
            this.f21740c = true;
            d<T, R> dVar = this.f21739b;
            dVar.m23492T(this.f21738a);
            dVar.m23490Q(1L);
        }

        public b(R r9, d<T, R> dVar) {
            this.f21738a = r9;
            this.f21739b = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$c */
    public static final class c<T, R> extends AbstractC7140l<R> {

        /* renamed from: f */
        public final d<T, R> f21741f;

        /* renamed from: g */
        public long f21742g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21741f.m23490Q(this.f21742g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21741f.m23491S(th, this.f21742g);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(R r9) {
            this.f21742g++;
            this.f21741f.m23492T(r9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f21741f.f21746i.m23621c(interfaceC6888g);
        }

        public c(d<T, R> dVar) {
            this.f21741f = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$d */
    public static final class d<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21743f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends C6842e<? extends R>> f21744g;

        /* renamed from: h */
        public final int f21745h;

        /* renamed from: j */
        public final Queue<Object> f21747j;

        /* renamed from: m */
        public final C7166d f21750m;

        /* renamed from: n */
        public volatile boolean f21751n;

        /* renamed from: o */
        public volatile boolean f21752o;

        /* renamed from: i */
        public final C7075a f21746i = new C7075a();

        /* renamed from: k */
        public final AtomicInteger f21748k = new AtomicInteger();

        /* renamed from: l */
        public final AtomicReference<Throwable> f21749l = new AtomicReference<>();

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21751n = true;
            m23488J();
        }

        /* renamed from: J */
        public void m23488J() {
            if (this.f21748k.getAndIncrement() != 0) {
                return;
            }
            int i9 = this.f21745h;
            while (!this.f21743f.isUnsubscribed()) {
                if (!this.f21752o) {
                    if (i9 == 1 && this.f21749l.get() != null) {
                        Throwable thTerminate = ExceptionsUtils.terminate(this.f21749l);
                        if (ExceptionsUtils.isTerminated(thTerminate)) {
                            return;
                        }
                        this.f21743f.onError(thTerminate);
                        return;
                    }
                    boolean z9 = this.f21751n;
                    Object objPoll = this.f21747j.poll();
                    boolean z10 = objPoll == null;
                    if (z9 && z10) {
                        Throwable thTerminate2 = ExceptionsUtils.terminate(this.f21749l);
                        if (thTerminate2 == null) {
                            this.f21743f.onCompleted();
                            return;
                        } else {
                            if (ExceptionsUtils.isTerminated(thTerminate2)) {
                                return;
                            }
                            this.f21743f.onError(thTerminate2);
                            return;
                        }
                    }
                    if (!z10) {
                        try {
                            C6842e<? extends R> c6842eCall = this.f21744g.call((Object) NotificationLite.m23145e(objPoll));
                            if (c6842eCall == null) {
                                m23489K(new NullPointerException("The source returned by the mapper was null"));
                                return;
                            }
                            if (c6842eCall != C6842e.m22578Q1()) {
                                if (c6842eCall instanceof ScalarSynchronousObservable) {
                                    this.f21752o = true;
                                    this.f21746i.m23621c(new b(((ScalarSynchronousObservable) c6842eCall).m23662w7(), this));
                                } else {
                                    c cVar = new c(this);
                                    this.f21750m.m23963b(cVar);
                                    if (cVar.isUnsubscribed()) {
                                        return;
                                    }
                                    this.f21752o = true;
                                    c6842eCall.m22711H6(cVar);
                                }
                                m23798E(1L);
                            } else {
                                m23798E(1L);
                            }
                        } catch (Throwable th) {
                            C6847a.m22956e(th);
                            m23489K(th);
                            return;
                        }
                    }
                }
                if (this.f21748k.decrementAndGet() == 0) {
                    return;
                }
            }
        }

        /* renamed from: Q */
        public void m23490Q(long j9) {
            if (j9 != 0) {
                this.f21746i.m23620b(j9);
            }
            this.f21752o = false;
            m23488J();
        }

        /* renamed from: S */
        public void m23491S(Throwable th, long j9) {
            if (!ExceptionsUtils.addThrowable(this.f21749l, th)) {
                m23493U(th);
                return;
            }
            if (this.f21745h == 0) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.f21749l);
                if (!ExceptionsUtils.isTerminated(thTerminate)) {
                    this.f21743f.onError(thTerminate);
                }
                unsubscribe();
                return;
            }
            if (j9 != 0) {
                this.f21746i.m23620b(j9);
            }
            this.f21752o = false;
            m23488J();
        }

        /* renamed from: T */
        public void m23492T(R r9) {
            this.f21743f.onNext(r9);
        }

        /* renamed from: V */
        public void m23494V(long j9) {
            if (j9 > 0) {
                this.f21746i.request(j9);
            } else {
                if (j9 >= 0) {
                    return;
                }
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (!ExceptionsUtils.addThrowable(this.f21749l, th)) {
                m23493U(th);
                return;
            }
            this.f21751n = true;
            if (this.f21745h != 0) {
                m23488J();
                return;
            }
            Throwable thTerminate = ExceptionsUtils.terminate(this.f21749l);
            if (!ExceptionsUtils.isTerminated(thTerminate)) {
                this.f21743f.onError(thTerminate);
            }
            this.f21750m.unsubscribe();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21747j.offer(NotificationLite.m23150j(t9))) {
                m23488J();
            } else {
                unsubscribe();
                onError(new MissingBackpressureException());
            }
        }

        public d(AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o, int i9, int i10) {
            Queue<Object> c7122d;
            this.f21743f = abstractC7140l;
            this.f21744g = interfaceC6876o;
            this.f21745h = i10;
            if (C5761n0.m19315f()) {
                c7122d = new C5773z<>(i9);
            } else {
                c7122d = new C7122d<>(i9);
            }
            this.f21747j = c7122d;
            this.f21750m = new C7166d();
            m23798E(i9);
        }

        /* renamed from: K */
        public void m23489K(Throwable th) {
            unsubscribe();
            if (ExceptionsUtils.addThrowable(this.f21749l, th)) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.f21749l);
                if (!ExceptionsUtils.isTerminated(thTerminate)) {
                    this.f21743f.onError(thTerminate);
                    return;
                }
                return;
            }
            m23493U(th);
        }

        /* renamed from: U */
        public void m23493U(Throwable th) {
            C5874c.m19755I(th);
        }
    }

    public C7026q(C6842e<? extends T> c6842e, InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o, int i9, int i10) {
        this.f21732a = c6842e;
        this.f21733b = interfaceC6876o;
        this.f21734c = i9;
        this.f21735d = i10;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23487f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23487f(AbstractC7140l<? super R> abstractC7140l) {
        AbstractC7140l<? super R> c5820g;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f21735d == 0) {
            c5820g = new C5820g<>(abstractC7140l);
        } else {
            c5820g = abstractC7140l;
        }
        d dVar = new d(c5820g, this.f21733b, this.f21734c, this.f21735d);
        abstractC7140l.m23799l(dVar);
        abstractC7140l.m23799l(dVar.f21750m);
        abstractC7140l.setProducer(new a(dVar));
        if (!abstractC7140l.isUnsubscribed()) {
            this.f21732a.m22711H6(dVar);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
