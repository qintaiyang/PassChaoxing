package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import f90.C5874c;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.MissingBackpressureException;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.operators.OnSubscribeFromIterable;
import p336rx.internal.util.C7134j;
import p336rx.internal.util.ExceptionsUtils;
import p336rx.internal.util.ScalarSynchronousObservable;
import p336rx.internal.util.atomic.C7122d;
import p336rx.internal.util.atomic.C7123e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7061x<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<? extends T> f21973a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends Iterable<? extends R>> f21974b;

    /* renamed from: c */
    public final int f21975c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x$a */
    public class a implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ b f21976a;

        public a(b bVar) {
            this.f21976a = bVar;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21976a.m23565Q(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x$b */
    public static final class b<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f21978f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends Iterable<? extends R>> f21979g;

        /* renamed from: h */
        public final long f21980h;

        /* renamed from: i */
        public final Queue<Object> f21981i;

        /* renamed from: m */
        public volatile boolean f21985m;

        /* renamed from: n */
        public long f21986n;

        /* renamed from: o */
        public Iterator<? extends R> f21987o;

        /* renamed from: j */
        public final AtomicReference<Throwable> f21982j = new AtomicReference<>();

        /* renamed from: l */
        public final AtomicInteger f21984l = new AtomicInteger();

        /* renamed from: k */
        public final AtomicLong f21983k = new AtomicLong();

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21985m = true;
            m23564K();
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0012 A[SYNTHETIC] */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23564K() {
            long j9;
            if (this.f21984l.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super R> abstractC7140l = this.f21978f;
            Queue<?> queue = this.f21981i;
            int iAddAndGet = 1;
            while (true) {
                Iterator<? extends R> it = this.f21987o;
                boolean z9 = false;
                if (it == null) {
                    boolean z10 = this.f21985m;
                    Object objPoll = queue.poll();
                    boolean z11 = objPoll == null;
                    if (m23563J(z10, z11, abstractC7140l, queue)) {
                        return;
                    }
                    if (!z11) {
                        long j10 = this.f21986n + 1;
                        j9 = 1;
                        if (j10 == this.f21980h) {
                            this.f21986n = 0L;
                            m23798E(j10);
                        } else {
                            this.f21986n = j10;
                        }
                        try {
                            it = this.f21979g.call((Object) NotificationLite.m23145e(objPoll)).iterator();
                        } catch (Throwable th) {
                            C6847a.m22956e(th);
                            onError(th);
                        }
                        if (it.hasNext()) {
                            this.f21987o = it;
                            if (it == null) {
                                long j11 = this.f21983k.get();
                                long j12 = 0;
                                while (j12 != j11) {
                                    if (m23563J(this.f21985m, false, abstractC7140l, queue)) {
                                        return;
                                    }
                                    try {
                                        abstractC7140l.onNext(it.next());
                                    } catch (Throwable th2) {
                                        C6847a.m22956e(th2);
                                        this.f21987o = null;
                                        onError(th2);
                                    }
                                    if (m23563J(this.f21985m, false, abstractC7140l, queue)) {
                                        return;
                                    }
                                    j12 += j9;
                                    try {
                                    } catch (Throwable th3) {
                                        C6847a.m22956e(th3);
                                        this.f21987o = null;
                                        onError(th3);
                                    }
                                    if (!it.hasNext()) {
                                        this.f21987o = null;
                                        it = null;
                                        break;
                                    }
                                }
                                if (j12 == j11) {
                                    boolean z12 = this.f21985m;
                                    if (queue.isEmpty() && it == null) {
                                        z9 = true;
                                    }
                                    if (m23563J(z12, z9, abstractC7140l, queue)) {
                                        return;
                                    }
                                }
                                if (j12 != 0) {
                                    C6946a.m23300i(this.f21983k, j12);
                                }
                                if (it == null) {
                                    continue;
                                }
                            }
                            iAddAndGet = this.f21984l.addAndGet(-iAddAndGet);
                            if (iAddAndGet != 0) {
                                return;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                j9 = 1;
                if (it == null) {
                }
                iAddAndGet = this.f21984l.addAndGet(-iAddAndGet);
                if (iAddAndGet != 0) {
                }
            }
        }

        /* renamed from: Q */
        public void m23565Q(long j9) {
            if (j9 > 0) {
                C6946a.m23293b(this.f21983k, j9);
                m23564K();
            } else {
                if (j9 >= 0) {
                    return;
                }
                throw new IllegalStateException("n >= 0 required but it was " + j9);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (!ExceptionsUtils.addThrowable(this.f21982j, th)) {
                C5874c.m19755I(th);
            } else {
                this.f21985m = true;
                m23564K();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21981i.offer(NotificationLite.m23150j(t9))) {
                m23564K();
            } else {
                unsubscribe();
                onError(new MissingBackpressureException());
            }
        }

        public b(AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends Iterable<? extends R>> interfaceC6876o, int i9) {
            this.f21978f = abstractC7140l;
            this.f21979g = interfaceC6876o;
            if (i9 == Integer.MAX_VALUE) {
                this.f21980h = Long.MAX_VALUE;
                this.f21981i = new C7123e(C7134j.f22337d);
            } else {
                this.f21980h = i9 - (i9 >> 2);
                if (C5761n0.m19315f()) {
                    this.f21981i = new C5773z(i9);
                } else {
                    this.f21981i = new C7122d(i9);
                }
            }
            m23798E(i9);
        }

        /* renamed from: J */
        public boolean m23563J(boolean z9, boolean z10, AbstractC7140l<?> abstractC7140l, Queue<?> queue) {
            if (abstractC7140l.isUnsubscribed()) {
                queue.clear();
                this.f21987o = null;
                return true;
            }
            if (z9) {
                if (this.f21982j.get() != null) {
                    Throwable thTerminate = ExceptionsUtils.terminate(this.f21982j);
                    unsubscribe();
                    queue.clear();
                    this.f21987o = null;
                    abstractC7140l.onError(thTerminate);
                    return true;
                }
                if (z10) {
                    abstractC7140l.onCompleted();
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
    public static final class c<T, R> implements C6842e.a<R> {

        /* renamed from: a */
        public final T f21988a;

        /* renamed from: b */
        public final InterfaceC6876o<? super T, ? extends Iterable<? extends R>> f21989b;

        public c(T t9, InterfaceC6876o<? super T, ? extends Iterable<? extends R>> interfaceC6876o) {
            this.f21988a = t9;
            this.f21989b = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23566f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23566f(AbstractC7140l<? super R> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Iterator<? extends R> it = this.f21989b.call(this.f21988a).iterator();
                if (!it.hasNext()) {
                    abstractC7140l.onCompleted();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    abstractC7140l.setProducer(new OnSubscribeFromIterable.IterableProducer(abstractC7140l, it));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th) {
                C6847a.m22958g(th, abstractC7140l, this.f21988a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* renamed from: g */
    public static <T, R> C6842e<R> m23561g(C6842e<? extends T> c6842e, InterfaceC6876o<? super T, ? extends Iterable<? extends R>> interfaceC6876o, int i9) {
        return c6842e instanceof ScalarSynchronousObservable ? C6842e.m22556G6(new c(((ScalarSynchronousObservable) c6842e).m23662w7(), interfaceC6876o)) : C6842e.m22556G6(new C7061x(c6842e, interfaceC6876o, i9));
    }

    public C7061x(C6842e<? extends T> c6842e, InterfaceC6876o<? super T, ? extends Iterable<? extends R>> interfaceC6876o, int i9) {
        this.f21973a = c6842e;
        this.f21974b = interfaceC6876o;
        this.f21975c = i9;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23562f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23562f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f21974b, this.f21975c);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(new a(bVar));
        this.f21973a.m22711H6(bVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
