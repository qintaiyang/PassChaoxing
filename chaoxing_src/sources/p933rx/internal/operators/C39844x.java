package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import f90.C33015c;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.operators.OnSubscribeFromIterable;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.ExceptionsUtils;
import p933rx.internal.util.ScalarSynchronousObservable;
import p933rx.internal.util.atomic.C39905d;
import p933rx.internal.util.atomic.C39906e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39844x<T, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<? extends T> f145197a;

    /* renamed from: b */
    public final InterfaceC39659o<? super T, ? extends Iterable<? extends R>> f145198b;

    /* renamed from: c */
    public final int f145199c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x$a */
    public class a implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ b f145200a;

        public a(b bVar) {
            this.f145200a = bVar;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f145200a.m162011Q(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x$b */
    public static final class b<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super R> f145202f;

        /* renamed from: g */
        public final InterfaceC39659o<? super T, ? extends Iterable<? extends R>> f145203g;

        /* renamed from: h */
        public final long f145204h;

        /* renamed from: i */
        public final Queue<Object> f145205i;

        /* renamed from: m */
        public volatile boolean f145209m;

        /* renamed from: n */
        public long f145210n;

        /* renamed from: o */
        public Iterator<? extends R> f145211o;

        /* renamed from: j */
        public final AtomicReference<Throwable> f145206j = new AtomicReference<>();

        /* renamed from: l */
        public final AtomicInteger f145208l = new AtomicInteger();

        /* renamed from: k */
        public final AtomicLong f145207k = new AtomicLong();

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145209m = true;
            m162010K();
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0012 A[SYNTHETIC] */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m162010K() {
            long j11;
            if (this.f145208l.getAndIncrement() != 0) {
                return;
            }
            AbstractC39923l<? super R> abstractC39923l = this.f145202f;
            Queue<?> queue = this.f145205i;
            int iAddAndGet = 1;
            while (true) {
                Iterator<? extends R> it = this.f145211o;
                boolean z11 = false;
                if (it == null) {
                    boolean z12 = this.f145209m;
                    Object objPoll = queue.poll();
                    boolean z13 = objPoll == null;
                    if (m162009J(z12, z13, abstractC39923l, queue)) {
                        return;
                    }
                    if (!z13) {
                        long j12 = this.f145210n + 1;
                        j11 = 1;
                        if (j12 == this.f145204h) {
                            this.f145210n = 0L;
                            m162244E(j12);
                        } else {
                            this.f145210n = j12;
                        }
                        try {
                            it = this.f145203g.call((Object) NotificationLite.m161591e(objPoll)).iterator();
                        } catch (Throwable th2) {
                            C39630a.m161402e(th2);
                            onError(th2);
                        }
                        if (it.hasNext()) {
                            this.f145211o = it;
                            if (it == null) {
                                long j13 = this.f145207k.get();
                                long j14 = 0;
                                while (j14 != j13) {
                                    if (m162009J(this.f145209m, false, abstractC39923l, queue)) {
                                        return;
                                    }
                                    try {
                                        abstractC39923l.onNext(it.next());
                                    } catch (Throwable th3) {
                                        C39630a.m161402e(th3);
                                        this.f145211o = null;
                                        onError(th3);
                                    }
                                    if (m162009J(this.f145209m, false, abstractC39923l, queue)) {
                                        return;
                                    }
                                    j14 += j11;
                                    try {
                                    } catch (Throwable th4) {
                                        C39630a.m161402e(th4);
                                        this.f145211o = null;
                                        onError(th4);
                                    }
                                    if (!it.hasNext()) {
                                        this.f145211o = null;
                                        it = null;
                                        break;
                                    }
                                }
                                if (j14 == j13) {
                                    boolean z14 = this.f145209m;
                                    if (queue.isEmpty() && it == null) {
                                        z11 = true;
                                    }
                                    if (m162009J(z14, z11, abstractC39923l, queue)) {
                                        return;
                                    }
                                }
                                if (j14 != 0) {
                                    C39729a.m161746i(this.f145207k, j14);
                                }
                                if (it == null) {
                                    continue;
                                }
                            }
                            iAddAndGet = this.f145208l.addAndGet(-iAddAndGet);
                            if (iAddAndGet != 0) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                j11 = 1;
                if (it == null) {
                }
                iAddAndGet = this.f145208l.addAndGet(-iAddAndGet);
                if (iAddAndGet != 0) {
                }
            }
        }

        /* renamed from: Q */
        public void m162011Q(long j11) {
            if (j11 > 0) {
                C39729a.m161739b(this.f145207k, j11);
                m162010K();
            } else {
                if (j11 >= 0) {
                    return;
                }
                throw new IllegalStateException("n >= 0 required but it was " + j11);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (!ExceptionsUtils.addThrowable(this.f145206j, th2)) {
                C33015c.m134136I(th2);
            } else {
                this.f145209m = true;
                m162010K();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f145205i.offer(NotificationLite.m161596j(t11))) {
                m162010K();
            } else {
                unsubscribe();
                onError(new MissingBackpressureException());
            }
        }

        public b(AbstractC39923l<? super R> abstractC39923l, InterfaceC39659o<? super T, ? extends Iterable<? extends R>> interfaceC39659o, int i11) {
            this.f145202f = abstractC39923l;
            this.f145203g = interfaceC39659o;
            if (i11 == Integer.MAX_VALUE) {
                this.f145204h = Long.MAX_VALUE;
                this.f145205i = new C39906e(C39917j.f145561d);
            } else {
                this.f145204h = i11 - (i11 >> 2);
                if (C32496n0.m132333f()) {
                    this.f145205i = new C32508z(i11);
                } else {
                    this.f145205i = new C39905d(i11);
                }
            }
            m162244E(i11);
        }

        /* renamed from: J */
        public boolean m162009J(boolean z11, boolean z12, AbstractC39923l<?> abstractC39923l, Queue<?> queue) {
            if (abstractC39923l.isUnsubscribed()) {
                queue.clear();
                this.f145211o = null;
                return true;
            }
            if (z11) {
                if (this.f145206j.get() != null) {
                    Throwable thTerminate = ExceptionsUtils.terminate(this.f145206j);
                    unsubscribe();
                    queue.clear();
                    this.f145211o = null;
                    abstractC39923l.onError(thTerminate);
                    return true;
                }
                if (z12) {
                    abstractC39923l.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.x$c */
    public static final class c<T, R> implements C39625e.a<R> {

        /* renamed from: a */
        public final T f145212a;

        /* renamed from: b */
        public final InterfaceC39659o<? super T, ? extends Iterable<? extends R>> f145213b;

        public c(T t11, InterfaceC39659o<? super T, ? extends Iterable<? extends R>> interfaceC39659o) {
            this.f145212a = t11;
            this.f145213b = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162012f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162012f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Iterator<? extends R> it = this.f145213b.call(this.f145212a).iterator();
                if (!it.hasNext()) {
                    abstractC39923l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    abstractC39923l.setProducer(new OnSubscribeFromIterable.IterableProducer(abstractC39923l, it));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th2) {
                C39630a.m161404g(th2, abstractC39923l, this.f145212a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: g */
    public static <T, R> C39625e<R> m162007g(C39625e<? extends T> c39625e, InterfaceC39659o<? super T, ? extends Iterable<? extends R>> interfaceC39659o, int i11) {
        return c39625e instanceof ScalarSynchronousObservable ? C39625e.m161002G6(new c(((ScalarSynchronousObservable) c39625e).m162108w7(), interfaceC39659o)) : C39625e.m161002G6(new C39844x(c39625e, interfaceC39659o, i11));
    }

    public C39844x(C39625e<? extends T> c39625e, InterfaceC39659o<? super T, ? extends Iterable<? extends R>> interfaceC39659o, int i11) {
        this.f145197a = c39625e;
        this.f145198b = interfaceC39659o;
        this.f145199c = i11;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162008f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m162008f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f145198b, this.f145199c);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.setProducer(new a(bVar));
        this.f145197a.m161157H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
