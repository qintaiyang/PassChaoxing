package p336rx.internal.operators;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5762o;
import f90.C5874c;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7139k;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.C6890i;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.ExceptionsUtils;
import p336rx.internal.util.atomic.C7121c;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFlatMapSingle<T, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T> f20891a;

    /* renamed from: b */
    public final InterfaceC6876o<? super T, ? extends C6890i<? extends R>> f20892b;

    /* renamed from: c */
    public final boolean f20893c;

    /* renamed from: d */
    public final int f20894d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FlatMapSingleSubscriber<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super R> f20895f;

        /* renamed from: g */
        public final InterfaceC6876o<? super T, ? extends C6890i<? extends R>> f20896g;

        /* renamed from: h */
        public final boolean f20897h;

        /* renamed from: i */
        public final int f20898i;

        /* renamed from: n */
        public final Queue<Object> f20903n;

        /* renamed from: p */
        public volatile boolean f20905p;

        /* renamed from: q */
        public volatile boolean f20906q;

        /* renamed from: j */
        public final AtomicInteger f20899j = new AtomicInteger();

        /* renamed from: m */
        public final AtomicReference<Throwable> f20902m = new AtomicReference<>();

        /* renamed from: o */
        public final FlatMapSingleSubscriber<T, R>.Requested f20904o = new Requested();

        /* renamed from: l */
        public final C7164b f20901l = new C7164b();

        /* renamed from: k */
        public final AtomicInteger f20900k = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class Requested extends AtomicLong implements InterfaceC6888g, InterfaceC7141m {
            private static final long serialVersionUID = -887187595446742742L;

            public Requested() {
            }

            @Override // p336rx.InterfaceC7141m
            public boolean isUnsubscribed() {
                return FlatMapSingleSubscriber.this.f20906q;
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 > 0) {
                    C6946a.m23293b(this, j9);
                    FlatMapSingleSubscriber.this.m23176J();
                }
            }

            @Override // p336rx.InterfaceC7141m
            public void unsubscribe() {
                FlatMapSingleSubscriber.this.f20906q = true;
                FlatMapSingleSubscriber.this.unsubscribe();
                if (FlatMapSingleSubscriber.this.f20899j.getAndIncrement() == 0) {
                    FlatMapSingleSubscriber.this.f20903n.clear();
                }
            }

            public void produced(long j9) {
                C6946a.m23300i(this, j9);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeFlatMapSingle$FlatMapSingleSubscriber$a */
        public final class C6903a extends AbstractC7139k<R> {
            public C6903a() {
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(R r9) {
                FlatMapSingleSubscriber.this.m23178Q(this, r9);
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                FlatMapSingleSubscriber.this.m23177K(this, th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20905p = true;
            m23176J();
        }

        /* renamed from: J */
        public void m23176J() {
            if (this.f20899j.getAndIncrement() != 0) {
                return;
            }
            AbstractC7140l<? super R> abstractC7140l = this.f20895f;
            Queue<Object> queue = this.f20903n;
            boolean z9 = this.f20897h;
            AtomicInteger atomicInteger = this.f20900k;
            int iAddAndGet = 1;
            do {
                long j9 = this.f20904o.get();
                long j10 = 0;
                while (j10 != j9) {
                    if (this.f20906q) {
                        queue.clear();
                        return;
                    }
                    boolean z10 = this.f20905p;
                    if (!z9 && z10 && this.f20902m.get() != null) {
                        queue.clear();
                        abstractC7140l.onError(ExceptionsUtils.terminate(this.f20902m));
                        return;
                    }
                    Object objPoll = queue.poll();
                    boolean z11 = objPoll == null;
                    if (z10 && atomicInteger.get() == 0 && z11) {
                        if (this.f20902m.get() != null) {
                            abstractC7140l.onError(ExceptionsUtils.terminate(this.f20902m));
                            return;
                        } else {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    abstractC7140l.onNext((Object) NotificationLite.m23145e(objPoll));
                    j10++;
                }
                if (j10 == j9) {
                    if (this.f20906q) {
                        queue.clear();
                        return;
                    }
                    if (this.f20905p) {
                        if (z9) {
                            if (atomicInteger.get() == 0 && queue.isEmpty()) {
                                if (this.f20902m.get() != null) {
                                    abstractC7140l.onError(ExceptionsUtils.terminate(this.f20902m));
                                    return;
                                } else {
                                    abstractC7140l.onCompleted();
                                    return;
                                }
                            }
                        } else if (this.f20902m.get() != null) {
                            queue.clear();
                            abstractC7140l.onError(ExceptionsUtils.terminate(this.f20902m));
                            return;
                        } else if (atomicInteger.get() == 0 && queue.isEmpty()) {
                            abstractC7140l.onCompleted();
                            return;
                        }
                    }
                }
                if (j10 != 0) {
                    this.f20904o.produced(j10);
                    if (!this.f20905p && this.f20898i != Integer.MAX_VALUE) {
                        m23798E(j10);
                    }
                }
                iAddAndGet = this.f20899j.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        /* renamed from: K */
        public void m23177K(FlatMapSingleSubscriber<T, R>.C6903a c6903a, Throwable th) {
            if (this.f20897h) {
                ExceptionsUtils.addThrowable(this.f20902m, th);
                this.f20901l.m23959e(c6903a);
                if (!this.f20905p && this.f20898i != Integer.MAX_VALUE) {
                    m23798E(1L);
                }
            } else {
                this.f20901l.unsubscribe();
                unsubscribe();
                if (!C0764k.m594a(this.f20902m, null, th)) {
                    C5874c.m19755I(th);
                    return;
                }
                this.f20905p = true;
            }
            this.f20900k.decrementAndGet();
            m23176J();
        }

        /* renamed from: Q */
        public void m23178Q(FlatMapSingleSubscriber<T, R>.C6903a c6903a, R r9) {
            this.f20903n.offer(NotificationLite.m23150j(r9));
            this.f20901l.m23959e(c6903a);
            this.f20900k.decrementAndGet();
            m23176J();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f20897h) {
                ExceptionsUtils.addThrowable(this.f20902m, th);
            } else {
                this.f20901l.unsubscribe();
                if (!C0764k.m594a(this.f20902m, null, th)) {
                    C5874c.m19755I(th);
                    return;
                }
            }
            this.f20905p = true;
            m23176J();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                C6890i<? extends R> c6890iCall = this.f20896g.call(t9);
                if (c6890iCall == null) {
                    throw new NullPointerException("The mapper returned a null Single");
                }
                C6903a c6903a = new C6903a();
                this.f20901l.m23955a(c6903a);
                this.f20900k.incrementAndGet();
                c6890iCall.m23085j0(c6903a);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        public FlatMapSingleSubscriber(AbstractC7140l<? super R> abstractC7140l, InterfaceC6876o<? super T, ? extends C6890i<? extends R>> interfaceC6876o, boolean z9, int i9) {
            long j9;
            this.f20895f = abstractC7140l;
            this.f20896g = interfaceC6876o;
            this.f20897h = z9;
            this.f20898i = i9;
            if (C5761n0.m19315f()) {
                this.f20903n = new C5762o();
            } else {
                this.f20903n = new C7121c();
            }
            if (i9 != Integer.MAX_VALUE) {
                j9 = i9;
            } else {
                j9 = Long.MAX_VALUE;
            }
            m23798E(j9);
        }
    }

    public OnSubscribeFlatMapSingle(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends C6890i<? extends R>> interfaceC6876o, boolean z9, int i9) {
        if (interfaceC6876o != null) {
            if (i9 > 0) {
                this.f20891a = c6842e;
                this.f20892b = interfaceC6876o;
                this.f20893c = z9;
                this.f20894d = i9;
                return;
            }
            throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i9);
        }
        throw new NullPointerException("mapper is null");
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23175f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23175f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        FlatMapSingleSubscriber flatMapSingleSubscriber = new FlatMapSingleSubscriber(abstractC7140l, this.f20892b, this.f20893c, this.f20894d);
        abstractC7140l.m23799l(flatMapSingleSubscriber.f20901l);
        abstractC7140l.m23799l(flatMapSingleSubscriber.f20904o);
        abstractC7140l.setProducer(flatMapSingleSubscriber.f20904o);
        this.f20891a.m22711H6(flatMapSingleSubscriber);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
