package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import e90.C32791g;
import f90.C33015c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.producers.C39858a;
import p933rx.internal.util.ExceptionsUtils;
import p933rx.internal.util.ScalarSynchronousObservable;
import p933rx.internal.util.atomic.C39905d;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39809q<T, R> implements C39625e.a<R> {

    /* renamed from: e */
    public static final int f144953e = 0;

    /* renamed from: f */
    public static final int f144954f = 1;

    /* renamed from: g */
    public static final int f144955g = 2;

    /* renamed from: a */
    public final C39625e<? extends T> f144956a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends C39625e<? extends R>> f144957b;

    /* renamed from: c */
    public final int f144958c;

    /* renamed from: d */
    public final int f144959d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ d f144960a;

        public a(d dVar) {
            this.f144960a = dVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144960a.m161940V(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$b */
    public static final class b<T, R> implements InterfaceC39671g {

        /* renamed from: a */
        public final R f144962a;

        /* renamed from: b */
        public final d<T, R> f144963b;

        /* renamed from: c */
        public boolean f144964c;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (this.f144964c || j11 <= 0) {
                return;
            }
            this.f144964c = true;
            d<T, R> dVar = this.f144963b;
            dVar.m161938T(this.f144962a);
            dVar.m161936Q(1L);
        }

        public b(R r11, d<T, R> dVar) {
            this.f144962a = r11;
            this.f144963b = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$c */
    public static final class c<T, R> extends AbstractC39923l<R> {

        /* renamed from: f */
        public final d<T, R> f144965f;

        /* renamed from: g */
        public long f144966g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144965f.m161936Q(this.f144966g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144965f.m161937S(th2, this.f144966g);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(R r11) {
            this.f144966g++;
            this.f144965f.m161938T(r11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f144965f.f144970i.m162067c(interfaceC39671g);
        }

        public c(d<T, R> dVar) {
            this.f144965f = dVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.q$d */
    public static final class d<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f144967f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends C39625e<? extends R>> f144968g;

        /* renamed from: h */
        public final int f144969h;

        /* renamed from: j */
        public final Queue<Object> f144971j;

        /* renamed from: m */
        public final C39949d f144974m;

        /* renamed from: n */
        public volatile boolean f144975n;

        /* renamed from: o */
        public volatile boolean f144976o;

        /* renamed from: i */
        public final C39858a f144970i = new C39858a();

        /* renamed from: k */
        public final AtomicInteger f144972k = new AtomicInteger();

        /* renamed from: l */
        public final AtomicReference<Throwable> f144973l = new AtomicReference<>();

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144975n = true;
            m161934J();
        }

        /* renamed from: J */
        public void m161934J() {
            if (this.f144972k.getAndIncrement() != 0) {
                return;
            }
            int i11 = this.f144969h;
            while (!this.f144967f.isUnsubscribed()) {
                if (!this.f144976o) {
                    if (i11 == 1 && this.f144973l.get() != null) {
                        Throwable thTerminate = ExceptionsUtils.terminate(this.f144973l);
                        if (ExceptionsUtils.isTerminated(thTerminate)) {
                            return;
                        }
                        this.f144967f.onError(thTerminate);
                        return;
                    }
                    boolean z11 = this.f144975n;
                    Object objPoll = this.f144971j.poll();
                    boolean z12 = objPoll == null;
                    if (z11 && z12) {
                        Throwable thTerminate2 = ExceptionsUtils.terminate(this.f144973l);
                        if (thTerminate2 == null) {
                            this.f144967f.onCompleted();
                            return;
                        } else {
                            if (ExceptionsUtils.isTerminated(thTerminate2)) {
                                return;
                            }
                            this.f144967f.onError(thTerminate2);
                            return;
                        }
                    }
                    if (!z12) {
                        try {
                            C39625e<? extends R> c39625eCall = this.f144968g.call((Object) NotificationLite.m161591e(objPoll));
                            if (c39625eCall == null) {
                                m161935K(new NullPointerException("The source returned by the mapper was null"));
                                return;
                            }
                            if (c39625eCall != C39625e.m161024Q1()) {
                                if (c39625eCall instanceof ScalarSynchronousObservable) {
                                    this.f144976o = true;
                                    this.f144970i.m162067c(new b(((ScalarSynchronousObservable) c39625eCall).m162108w7(), this));
                                } else {
                                    c cVar = new c(this);
                                    this.f144974m.m162409b(cVar);
                                    if (cVar.isUnsubscribed()) {
                                        return;
                                    }
                                    this.f144976o = true;
                                    c39625eCall.m161157H6(cVar);
                                }
                                m162244E(1L);
                            } else {
                                m162244E(1L);
                            }
                        } catch (Throwable th2) {
                            C39630a.m161402e(th2);
                            m161935K(th2);
                            return;
                        }
                    }
                }
                if (this.f144972k.decrementAndGet() == 0) {
                    return;
                }
            }
        }

        /* renamed from: Q */
        public void m161936Q(long j11) {
            if (j11 != 0) {
                this.f144970i.m162066b(j11);
            }
            this.f144976o = false;
            m161934J();
        }

        /* renamed from: S */
        public void m161937S(Throwable th2, long j11) {
            if (!ExceptionsUtils.addThrowable(this.f144973l, th2)) {
                m161939U(th2);
                return;
            }
            if (this.f144969h == 0) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.f144973l);
                if (!ExceptionsUtils.isTerminated(thTerminate)) {
                    this.f144967f.onError(thTerminate);
                }
                unsubscribe();
                return;
            }
            if (j11 != 0) {
                this.f144970i.m162066b(j11);
            }
            this.f144976o = false;
            m161934J();
        }

        /* renamed from: T */
        public void m161938T(R r11) {
            this.f144967f.onNext(r11);
        }

        /* renamed from: V */
        public void m161940V(long j11) {
            if (j11 > 0) {
                this.f144970i.request(j11);
            } else {
                if (j11 >= 0) {
                    return;
                }
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (!ExceptionsUtils.addThrowable(this.f144973l, th2)) {
                m161939U(th2);
                return;
            }
            this.f144975n = true;
            if (this.f144969h != 0) {
                m161934J();
                return;
            }
            Throwable thTerminate = ExceptionsUtils.terminate(this.f144973l);
            if (!ExceptionsUtils.isTerminated(thTerminate)) {
                this.f144967f.onError(thTerminate);
            }
            this.f144974m.unsubscribe();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144971j.offer(NotificationLite.m161596j(t11))) {
                m161934J();
            } else {
                unsubscribe();
                onError(new MissingBackpressureException());
            }
        }

        public d(AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o, int i11, int i12) {
            Queue<Object> c39905d;
            this.f144967f = abstractC39923l;
            this.f144968g = interfaceC39659o;
            this.f144969h = i12;
            if (C32496n0.m132333f()) {
                c39905d = new C32508z<>(i11);
            } else {
                c39905d = new C39905d<>(i11);
            }
            this.f144971j = c39905d;
            this.f144974m = new C39949d();
            m162244E(i11);
        }

        /* renamed from: K */
        public void m161935K(Throwable th2) {
            unsubscribe();
            if (ExceptionsUtils.addThrowable(this.f144973l, th2)) {
                Throwable thTerminate = ExceptionsUtils.terminate(this.f144973l);
                if (!ExceptionsUtils.isTerminated(thTerminate)) {
                    this.f144967f.onError(thTerminate);
                    return;
                }
                return;
            }
            m161939U(th2);
        }

        /* renamed from: U */
        public void m161939U(Throwable th2) {
            C33015c.m134136I(th2);
        }
    }

    public C39809q(C39625e<? extends T> c39625e, InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o, int i11, int i12) {
        this.f144956a = c39625e;
        this.f144957b = interfaceC39659o;
        this.f144958c = i11;
        this.f144959d = i12;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161933f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161933f(AbstractC39923l<? super R> abstractC39923l) {
        AbstractC39923l<? super R> c32791g;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (this.f144959d == 0) {
            c32791g = new C32791g<>(abstractC39923l);
        } else {
            c32791g = abstractC39923l;
        }
        d dVar = new d(c32791g, this.f144957b, this.f144958c, this.f144959d);
        abstractC39923l.m162245l(dVar);
        abstractC39923l.m162245l(dVar.f144974m);
        abstractC39923l.setProducer(new a(dVar));
        if (!abstractC39923l.isUnsubscribed()) {
            this.f144956a.m161157H6(dVar);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
