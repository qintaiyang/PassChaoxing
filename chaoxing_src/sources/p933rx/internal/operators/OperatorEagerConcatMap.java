package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.atomic.C39905d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorEagerConcatMap<T, R> implements C39625e.b<R, T> {

    /* renamed from: a */
    public final InterfaceC39659o<? super T, ? extends C39625e<? extends R>> f144192a;

    /* renamed from: b */
    public final int f144193b;

    /* renamed from: c */
    public final int f144194c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class EagerOuterProducer extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = -657299606803478389L;
        final C39697b<?, ?> parent;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalStateException("n >= 0 required but it was " + j11);
            }
            if (j11 > 0) {
                C39729a.m161739b(this, j11);
                this.parent.m161647K();
            }
        }

        public EagerOuterProducer(C39697b<?, ?> c39697b) {
            this.parent = c39697b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorEagerConcatMap$a */
    public static final class C39696a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final C39697b<?, T> f144195f;

        /* renamed from: g */
        public final Queue<Object> f144196g;

        /* renamed from: h */
        public volatile boolean f144197h;

        /* renamed from: i */
        public Throwable f144198i;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144197h = true;
            this.f144195f.m161647K();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144198i = th2;
            this.f144197h = true;
            this.f144195f.m161647K();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144196g.offer(NotificationLite.m161596j(t11));
            this.f144195f.m161647K();
        }

        public C39696a(C39697b<?, T> c39697b, int i11) {
            Queue<Object> c39905d;
            this.f144195f = c39697b;
            if (C32496n0.m132333f()) {
                c39905d = new C32508z<>(i11);
            } else {
                c39905d = new C39905d<>(i11);
            }
            this.f144196g = c39905d;
            m162244E(i11);
        }

        /* renamed from: J */
        public void m161645J(long j11) {
            m162244E(j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorEagerConcatMap$b */
    public static final class C39697b<T, R> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final InterfaceC39659o<? super T, ? extends C39625e<? extends R>> f144199f;

        /* renamed from: g */
        public final int f144200g;

        /* renamed from: h */
        public final AbstractC39923l<? super R> f144201h;

        /* renamed from: j */
        public volatile boolean f144203j;

        /* renamed from: k */
        public Throwable f144204k;

        /* renamed from: l */
        public volatile boolean f144205l;

        /* renamed from: n */
        public EagerOuterProducer f144207n;

        /* renamed from: i */
        public final Queue<C39696a<R>> f144202i = new LinkedList();

        /* renamed from: m */
        public final AtomicInteger f144206m = new AtomicInteger();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorEagerConcatMap$b$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C39697b.this.f144205l = true;
                if (C39697b.this.f144206m.getAndIncrement() == 0) {
                    C39697b.this.m161646J();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144203j = true;
            m161647K();
        }

        /* renamed from: J */
        public void m161646J() {
            ArrayList arrayList;
            synchronized (this.f144202i) {
                arrayList = new ArrayList(this.f144202i);
                this.f144202i.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC39924m) it.next()).unsubscribe();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m161647K() {
            C39696a<R> c39696aPeek;
            if (this.f144206m.getAndIncrement() != 0) {
                return;
            }
            EagerOuterProducer eagerOuterProducer = this.f144207n;
            AbstractC39923l<? super R> abstractC39923l = this.f144201h;
            int iAddAndGet = 1;
            while (!this.f144205l) {
                boolean z11 = this.f144203j;
                synchronized (this.f144202i) {
                    c39696aPeek = this.f144202i.peek();
                }
                boolean z12 = false;
                boolean z13 = c39696aPeek == null;
                if (z11) {
                    Throwable th2 = this.f144204k;
                    if (th2 != null) {
                        m161646J();
                        abstractC39923l.onError(th2);
                        return;
                    } else if (z13) {
                        abstractC39923l.onCompleted();
                        return;
                    }
                }
                if (!z13) {
                    long j11 = eagerOuterProducer.get();
                    Queue<Object> queue = c39696aPeek.f144196g;
                    long j12 = 0;
                    while (true) {
                        boolean z14 = c39696aPeek.f144197h;
                        Object objPeek = queue.peek();
                        boolean z15 = objPeek == null;
                        if (!z14) {
                            if (z15 || j11 == j12) {
                                break;
                            }
                            queue.poll();
                            try {
                                abstractC39923l.onNext((Object) NotificationLite.m161591e(objPeek));
                                j12++;
                            } catch (Throwable th3) {
                                C39630a.m161404g(th3, abstractC39923l, objPeek);
                                return;
                            }
                        } else {
                            Throwable th4 = c39696aPeek.f144198i;
                            if (th4 != null) {
                                m161646J();
                                abstractC39923l.onError(th4);
                                return;
                            } else if (z15) {
                                synchronized (this.f144202i) {
                                    this.f144202i.poll();
                                }
                                c39696aPeek.unsubscribe();
                                m162244E(1L);
                                z12 = true;
                                break;
                            }
                        }
                    }
                    if (j12 != 0) {
                        if (j11 != Long.MAX_VALUE) {
                            C39729a.m161746i(eagerOuterProducer, j12);
                        }
                        if (!z12) {
                            c39696aPeek.m161645J(j12);
                        }
                    }
                    if (z12) {
                        continue;
                    }
                }
                iAddAndGet = this.f144206m.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            m161646J();
        }

        /* renamed from: Q */
        public void m161648Q() {
            this.f144207n = new EagerOuterProducer(this);
            m162245l(C39950e.m162410a(new a()));
            this.f144201h.m162245l(this);
            this.f144201h.setProducer(this.f144207n);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144204k = th2;
            this.f144203j = true;
            m161647K();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            try {
                C39625e<? extends R> c39625eCall = this.f144199f.call(t11);
                if (this.f144205l) {
                    return;
                }
                C39696a<R> c39696a = new C39696a<>(this, this.f144200g);
                synchronized (this.f144202i) {
                    try {
                        if (this.f144205l) {
                            return;
                        }
                        this.f144202i.add(c39696a);
                        if (this.f144205l) {
                            return;
                        }
                        c39625eCall.m161157H6(c39696a);
                        m161647K();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C39630a.m161404g(th3, this.f144201h, t11);
            }
        }

        public C39697b(InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o, int i11, int i12, AbstractC39923l<? super R> abstractC39923l) {
            long j11;
            this.f144199f = interfaceC39659o;
            this.f144200g = i11;
            this.f144201h = abstractC39923l;
            if (i12 == Integer.MAX_VALUE) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = i12;
            }
            m162244E(j11);
        }
    }

    public OperatorEagerConcatMap(InterfaceC39659o<? super T, ? extends C39625e<? extends R>> interfaceC39659o, int i11, int i12) {
        this.f144192a = interfaceC39659o;
        this.f144193b = i11;
        this.f144194c = i12;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161644f = m161644f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161644f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161644f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39697b c39697b = new C39697b(this.f144192a, this.f144193b, this.f144194c, abstractC39923l);
        c39697b.m161648Q();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return c39697b;
    }
}
