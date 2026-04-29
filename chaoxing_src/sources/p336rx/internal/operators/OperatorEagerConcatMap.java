package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5761n0;
import d90.C5773z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.util.atomic.C7122d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorEagerConcatMap<T, R> implements C6842e.b<R, T> {

    /* renamed from: a */
    public final InterfaceC6876o<? super T, ? extends C6842e<? extends R>> f20968a;

    /* renamed from: b */
    public final int f20969b;

    /* renamed from: c */
    public final int f20970c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EagerOuterProducer extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = -657299606803478389L;
        final C6914b<?, ?> parent;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalStateException("n >= 0 required but it was " + j9);
            }
            if (j9 > 0) {
                C6946a.m23293b(this, j9);
                this.parent.m23201K();
            }
        }

        public EagerOuterProducer(C6914b<?, ?> c6914b) {
            this.parent = c6914b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorEagerConcatMap$a */
    public static final class C6913a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final C6914b<?, T> f20971f;

        /* renamed from: g */
        public final Queue<Object> f20972g;

        /* renamed from: h */
        public volatile boolean f20973h;

        /* renamed from: i */
        public Throwable f20974i;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20973h = true;
            this.f20971f.m23201K();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20974i = th;
            this.f20973h = true;
            this.f20971f.m23201K();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f20972g.offer(NotificationLite.m23150j(t9));
            this.f20971f.m23201K();
        }

        public C6913a(C6914b<?, T> c6914b, int i9) {
            Queue<Object> c7122d;
            this.f20971f = c6914b;
            if (C5761n0.m19315f()) {
                c7122d = new C5773z<>(i9);
            } else {
                c7122d = new C7122d<>(i9);
            }
            this.f20972g = c7122d;
            m23798E(i9);
        }

        /* renamed from: J */
        public void m23199J(long j9) {
            m23798E(j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorEagerConcatMap$b */
    public static final class C6914b<T, R> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final InterfaceC6876o<? super T, ? extends C6842e<? extends R>> f20975f;

        /* renamed from: g */
        public final int f20976g;

        /* renamed from: h */
        public final AbstractC7140l<? super R> f20977h;

        /* renamed from: j */
        public volatile boolean f20979j;

        /* renamed from: k */
        public Throwable f20980k;

        /* renamed from: l */
        public volatile boolean f20981l;

        /* renamed from: n */
        public EagerOuterProducer f20983n;

        /* renamed from: i */
        public final Queue<C6913a<R>> f20978i = new LinkedList();

        /* renamed from: m */
        public final AtomicInteger f20982m = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorEagerConcatMap$b$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6914b.this.f20981l = true;
                if (C6914b.this.f20982m.getAndIncrement() == 0) {
                    C6914b.this.m23200J();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f20979j = true;
            m23201K();
        }

        /* renamed from: J */
        public void m23200J() {
            ArrayList arrayList;
            synchronized (this.f20978i) {
                arrayList = new ArrayList(this.f20978i);
                this.f20978i.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC7141m) it.next()).unsubscribe();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23201K() {
            C6913a<R> c6913aPeek;
            if (this.f20982m.getAndIncrement() != 0) {
                return;
            }
            EagerOuterProducer eagerOuterProducer = this.f20983n;
            AbstractC7140l<? super R> abstractC7140l = this.f20977h;
            int iAddAndGet = 1;
            while (!this.f20981l) {
                boolean z9 = this.f20979j;
                synchronized (this.f20978i) {
                    c6913aPeek = this.f20978i.peek();
                }
                boolean z10 = false;
                boolean z11 = c6913aPeek == null;
                if (z9) {
                    Throwable th = this.f20980k;
                    if (th != null) {
                        m23200J();
                        abstractC7140l.onError(th);
                        return;
                    } else if (z11) {
                        abstractC7140l.onCompleted();
                        return;
                    }
                }
                if (!z11) {
                    long j9 = eagerOuterProducer.get();
                    Queue<Object> queue = c6913aPeek.f20972g;
                    long j10 = 0;
                    while (true) {
                        boolean z12 = c6913aPeek.f20973h;
                        Object objPeek = queue.peek();
                        boolean z13 = objPeek == null;
                        if (!z12) {
                            if (z13 || j9 == j10) {
                                break;
                            }
                            queue.poll();
                            try {
                                abstractC7140l.onNext((Object) NotificationLite.m23145e(objPeek));
                                j10++;
                            } catch (Throwable th2) {
                                C6847a.m22958g(th2, abstractC7140l, objPeek);
                                return;
                            }
                        } else {
                            Throwable th3 = c6913aPeek.f20974i;
                            if (th3 != null) {
                                m23200J();
                                abstractC7140l.onError(th3);
                                return;
                            } else if (z13) {
                                synchronized (this.f20978i) {
                                    this.f20978i.poll();
                                }
                                c6913aPeek.unsubscribe();
                                m23798E(1L);
                                z10 = true;
                                break;
                            }
                        }
                    }
                    if (j10 != 0) {
                        if (j9 != Long.MAX_VALUE) {
                            C6946a.m23300i(eagerOuterProducer, j10);
                        }
                        if (!z10) {
                            c6913aPeek.m23199J(j10);
                        }
                    }
                    if (z10) {
                        continue;
                    }
                }
                iAddAndGet = this.f20982m.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            m23200J();
        }

        /* renamed from: Q */
        public void m23202Q() {
            this.f20983n = new EagerOuterProducer(this);
            m23799l(C7167e.m23964a(new a()));
            this.f20977h.m23799l(this);
            this.f20977h.setProducer(this.f20983n);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20980k = th;
            this.f20979j = true;
            m23201K();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                C6842e<? extends R> c6842eCall = this.f20975f.call(t9);
                if (this.f20981l) {
                    return;
                }
                C6913a<R> c6913a = new C6913a<>(this, this.f20976g);
                synchronized (this.f20978i) {
                    try {
                        if (this.f20981l) {
                            return;
                        }
                        this.f20978i.add(c6913a);
                        if (this.f20981l) {
                            return;
                        }
                        c6842eCall.m22711H6(c6913a);
                        m23201K();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C6847a.m22958g(th2, this.f20977h, t9);
            }
        }

        public C6914b(InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o, int i9, int i10, AbstractC7140l<? super R> abstractC7140l) {
            long j9;
            this.f20975f = interfaceC6876o;
            this.f20976g = i9;
            this.f20977h = abstractC7140l;
            if (i10 == Integer.MAX_VALUE) {
                j9 = Long.MAX_VALUE;
            } else {
                j9 = i10;
            }
            m23798E(j9);
        }
    }

    public OperatorEagerConcatMap(InterfaceC6876o<? super T, ? extends C6842e<? extends R>> interfaceC6876o, int i9, int i10) {
        this.f20968a = interfaceC6876o;
        this.f20969b = i9;
        this.f20970c = i10;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23198f = m23198f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23198f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23198f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C6914b c6914b = new C6914b(this.f20968a, this.f20969b, this.f20970c, abstractC7140l);
        c6914b.m23202Q();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c6914b;
    }
}
