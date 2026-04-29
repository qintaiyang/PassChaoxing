package p933rx.internal.operators;

import androidx.camera.view.C0959k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C32496n0;
import d90.C32508z;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.MissingBackpressureException;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.util.C39917j;
import p933rx.internal.util.atomic.C39905d;
import p933rx.observables.AbstractC39933c;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorPublish<T> extends AbstractC39933c<T> {

    /* renamed from: b */
    public final C39625e<? extends T> f144300b;

    /* renamed from: c */
    public final AtomicReference<C39716c<T>> f144301c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerProducer<T> extends AtomicLong implements InterfaceC39671g, InterfaceC39924m {
        static final long NOT_REQUESTED = -4611686018427387904L;
        static final long UNSUBSCRIBED = Long.MIN_VALUE;
        private static final long serialVersionUID = -4453897557930727610L;
        final AbstractC39923l<? super T> child;
        final C39716c<T> parent;

        public long produced(long j11) {
            long j12;
            long j13;
            if (j11 <= 0) {
                throw new IllegalArgumentException("Cant produce zero or less");
            }
            do {
                j12 = get();
                if (j12 == NOT_REQUESTED) {
                    throw new IllegalStateException("Produced without request");
                }
                if (j12 == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                j13 = j12 - j11;
                if (j13 < 0) {
                    throw new IllegalStateException("More produced (" + j11 + ") than requested (" + j12 + ")");
                }
            } while (!compareAndSet(j12, j13));
            return j13;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) throws Throwable {
            long j12;
            long j13;
            if (j11 < 0) {
                return;
            }
            do {
                j12 = get();
                if (j12 == Long.MIN_VALUE) {
                    return;
                }
                if (j12 >= 0 && j11 == 0) {
                    return;
                }
                if (j12 == NOT_REQUESTED) {
                    j13 = j11;
                } else {
                    j13 = j12 + j11;
                    if (j13 < 0) {
                        j13 = Long.MAX_VALUE;
                    }
                }
            } while (!compareAndSet(j12, j13));
            this.parent.m161702Q();
        }

        public InnerProducer(C39716c<T> c39716c, AbstractC39923l<? super T> abstractC39923l) {
            this.parent = c39716c;
            this.child = abstractC39923l;
            lazySet(NOT_REQUESTED);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() == Long.MIN_VALUE) {
                return true;
            }
            return false;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() throws Throwable {
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.parent.m161704T(this);
                this.parent.m161702Q();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorPublish$a */
    public static class C39714a implements C39625e.a<T> {

        /* renamed from: a */
        public final /* synthetic */ AtomicReference f144302a;

        public C39714a(AtomicReference atomicReference) {
            this.f144302a = atomicReference;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161698f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161698f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (true) {
                C39716c c39716c = (C39716c) this.f144302a.get();
                if (c39716c == null || c39716c.isUnsubscribed()) {
                    C39716c c39716c2 = new C39716c(this.f144302a);
                    c39716c2.m161703S();
                    if (C0959k.m1530a(this.f144302a, c39716c, c39716c2)) {
                        c39716c = c39716c2;
                    } else {
                        continue;
                    }
                }
                InnerProducer<T> innerProducer = new InnerProducer<>(c39716c, abstractC39923l);
                if (c39716c.m161700J(innerProducer)) {
                    abstractC39923l.m162245l(innerProducer);
                    abstractC39923l.setProducer(innerProducer);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OperatorPublish$b */
    public static class C39715b<R> implements C39625e.a<R> {

        /* renamed from: a */
        public final /* synthetic */ boolean f144303a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39659o f144304b;

        /* renamed from: c */
        public final /* synthetic */ C39625e f144305c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorPublish$b$a */
        public class a extends AbstractC39923l<R> {

            /* renamed from: f */
            public final /* synthetic */ AbstractC39923l f144306f;

            /* renamed from: g */
            public final /* synthetic */ OnSubscribePublishMulticast f144307g;

            public a(AbstractC39923l abstractC39923l, OnSubscribePublishMulticast onSubscribePublishMulticast) {
                this.f144306f = abstractC39923l;
                this.f144307g = onSubscribePublishMulticast;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f144307g.unsubscribe();
                this.f144306f.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f144307g.unsubscribe();
                this.f144306f.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(R r11) {
                this.f144306f.onNext(r11);
            }

            @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
            public void setProducer(InterfaceC39671g interfaceC39671g) {
                this.f144306f.setProducer(interfaceC39671g);
            }
        }

        public C39715b(boolean z11, InterfaceC39659o interfaceC39659o, C39625e c39625e) {
            this.f144303a = z11;
            this.f144304b = interfaceC39659o;
            this.f144305c = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161699f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161699f(AbstractC39923l<? super R> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnSubscribePublishMulticast onSubscribePublishMulticast = new OnSubscribePublishMulticast(C39917j.f145561d, this.f144303a);
            a aVar = new a(abstractC39923l, onSubscribePublishMulticast);
            abstractC39923l.m162245l(onSubscribePublishMulticast);
            abstractC39923l.m162245l(aVar);
            ((C39625e) this.f144304b.call(C39625e.m161002G6(onSubscribePublishMulticast))).m161157H6(aVar);
            this.f144305c.m161157H6(onSubscribePublishMulticast.subscriber());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorPublish$c */
    public static final class C39716c<T> extends AbstractC39923l<T> implements InterfaceC39924m {

        /* renamed from: m */
        public static final InnerProducer[] f144309m = new InnerProducer[0];

        /* renamed from: n */
        public static final InnerProducer[] f144310n = new InnerProducer[0];

        /* renamed from: f */
        public final Queue<Object> f144311f;

        /* renamed from: g */
        public final AtomicReference<C39716c<T>> f144312g;

        /* renamed from: h */
        public volatile Object f144313h;

        /* renamed from: i */
        public final AtomicReference<InnerProducer[]> f144314i;

        /* renamed from: j */
        public final AtomicBoolean f144315j;

        /* renamed from: k */
        public boolean f144316k;

        /* renamed from: l */
        public boolean f144317l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.OperatorPublish$c$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C39716c.this.f144314i.getAndSet(C39716c.f144310n);
                C39716c c39716c = C39716c.this;
                C0959k.m1530a(c39716c.f144312g, c39716c, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: K */
        public boolean m161701K(Object obj, boolean z11) {
            int i11 = 0;
            if (obj != null) {
                if (!NotificationLite.m161592f(obj)) {
                    Throwable thM161590d = NotificationLite.m161590d(obj);
                    C0959k.m1530a(this.f144312g, this, null);
                    try {
                        InnerProducer[] andSet = this.f144314i.getAndSet(f144310n);
                        int length = andSet.length;
                        while (i11 < length) {
                            andSet[i11].child.onError(thM161590d);
                            i11++;
                        }
                        return true;
                    } finally {
                    }
                }
                if (z11) {
                    C0959k.m1530a(this.f144312g, this, null);
                    try {
                        InnerProducer[] andSet2 = this.f144314i.getAndSet(f144310n);
                        int length2 = andSet2.length;
                        while (i11 < length2) {
                            andSet2[i11].child.onCompleted();
                            i11++;
                        }
                        return true;
                    } finally {
                    }
                }
            }
            return false;
        }

        /* renamed from: Q */
        public void m161702Q() throws Throwable {
            boolean z11;
            long j11;
            synchronized (this) {
                try {
                    if (this.f144316k) {
                        this.f144317l = true;
                        return;
                    }
                    this.f144316k = true;
                    this.f144317l = false;
                    while (true) {
                        try {
                            Object obj = this.f144313h;
                            boolean zIsEmpty = this.f144311f.isEmpty();
                            if (m161701K(obj, zIsEmpty)) {
                                return;
                            }
                            if (!zIsEmpty) {
                                InnerProducer[] innerProducerArr = this.f144314i.get();
                                int length = innerProducerArr.length;
                                long jMin = Long.MAX_VALUE;
                                int i11 = 0;
                                for (InnerProducer innerProducer : innerProducerArr) {
                                    long j12 = innerProducer.get();
                                    if (j12 >= 0) {
                                        jMin = Math.min(jMin, j12);
                                    } else if (j12 == Long.MIN_VALUE) {
                                        i11++;
                                    }
                                }
                                if (length != i11) {
                                    int i12 = 0;
                                    while (true) {
                                        j11 = i12;
                                        if (j11 >= jMin) {
                                            break;
                                        }
                                        Object obj2 = this.f144313h;
                                        Object objPoll = this.f144311f.poll();
                                        boolean z12 = objPoll == null;
                                        if (m161701K(obj2, z12)) {
                                            return;
                                        }
                                        if (z12) {
                                            zIsEmpty = z12;
                                            break;
                                        }
                                        Object objM161591e = NotificationLite.m161591e(objPoll);
                                        for (InnerProducer innerProducer2 : innerProducerArr) {
                                            if (innerProducer2.get() > 0) {
                                                try {
                                                    innerProducer2.child.onNext(objM161591e);
                                                    innerProducer2.produced(1L);
                                                } catch (Throwable th2) {
                                                    innerProducer2.unsubscribe();
                                                    C39630a.m161404g(th2, innerProducer2.child, objM161591e);
                                                }
                                            }
                                        }
                                        i12++;
                                        zIsEmpty = z12;
                                    }
                                    if (i12 > 0) {
                                        m162244E(j11);
                                    }
                                    if (jMin == 0 || zIsEmpty) {
                                    }
                                } else if (m161701K(this.f144313h, this.f144311f.poll() == null)) {
                                    return;
                                } else {
                                    m162244E(1L);
                                }
                            }
                            synchronized (this) {
                                try {
                                    if (this.f144317l) {
                                        this.f144317l = false;
                                    } else {
                                        this.f144316k = false;
                                        try {
                                            return;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z11 = true;
                                            while (true) {
                                                try {
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    z11 = false;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th6) {
                                th = th6;
                                if (!z11) {
                                    synchronized (this) {
                                        this.f144316k = false;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            z11 = false;
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: S */
        public void m161703S() {
            m162245l(C39950e.m162410a(new a()));
        }

        /* renamed from: T */
        public void m161704T(InnerProducer<T> innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            do {
                innerProducerArr = this.f144314i.get();
                if (innerProducerArr == f144309m || innerProducerArr == f144310n) {
                    return;
                }
                int length = innerProducerArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (innerProducerArr[i11].equals(innerProducer)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 < 0) {
                    return;
                }
                if (length == 1) {
                    innerProducerArr2 = f144309m;
                } else {
                    InnerProducer[] innerProducerArr3 = new InnerProducer[length - 1];
                    System.arraycopy(innerProducerArr, 0, innerProducerArr3, 0, i11);
                    System.arraycopy(innerProducerArr, i11 + 1, innerProducerArr3, i11, (length - i11) - 1);
                    innerProducerArr2 = innerProducerArr3;
                }
            } while (!C0959k.m1530a(this.f144314i, innerProducerArr, innerProducerArr2));
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() throws Throwable {
            if (this.f144313h == null) {
                this.f144313h = NotificationLite.m161588b();
                m161702Q();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) throws Throwable {
            if (this.f144313h == null) {
                this.f144313h = NotificationLite.m161589c(th2);
                m161702Q();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            if (this.f144311f.offer(NotificationLite.m161596j(t11))) {
                m161702Q();
            } else {
                onError(new MissingBackpressureException());
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(C39917j.f145561d);
        }

        public C39716c(AtomicReference<C39716c<T>> atomicReference) {
            Queue<Object> c39905d;
            if (C32496n0.m132333f()) {
                c39905d = new C32508z<>(C39917j.f145561d);
            } else {
                c39905d = new C39905d<>(C39917j.f145561d);
            }
            this.f144311f = c39905d;
            this.f144314i = new AtomicReference<>(f144309m);
            this.f144312g = atomicReference;
            this.f144315j = new AtomicBoolean();
        }

        /* renamed from: J */
        public boolean m161700J(InnerProducer<T> innerProducer) {
            InnerProducer[] innerProducerArr;
            InnerProducer[] innerProducerArr2;
            innerProducer.getClass();
            do {
                innerProducerArr = this.f144314i.get();
                if (innerProducerArr == f144310n) {
                    return false;
                }
                int length = innerProducerArr.length;
                innerProducerArr2 = new InnerProducer[length + 1];
                System.arraycopy(innerProducerArr, 0, innerProducerArr2, 0, length);
                innerProducerArr2[length] = innerProducer;
            } while (!C0959k.m1530a(this.f144314i, innerProducerArr, innerProducerArr2));
            return true;
        }
    }

    /* renamed from: A7 */
    public static <T, R> C39625e<R> m161694A7(C39625e<? extends T> c39625e, InterfaceC39659o<? super C39625e<T>, ? extends C39625e<R>> interfaceC39659o) {
        return m161695B7(c39625e, interfaceC39659o, false);
    }

    /* renamed from: B7 */
    public static <T, R> C39625e<R> m161695B7(C39625e<? extends T> c39625e, InterfaceC39659o<? super C39625e<T>, ? extends C39625e<R>> interfaceC39659o, boolean z11) {
        return C39625e.m161002G6(new C39715b(z11, interfaceC39659o, c39625e));
    }

    /* renamed from: C7 */
    public static <T> AbstractC39933c<T> m161696C7(C39625e<? extends T> c39625e) {
        AtomicReference atomicReference = new AtomicReference();
        return new OperatorPublish(new C39714a(atomicReference), c39625e, atomicReference);
    }

    @Override // p933rx.observables.AbstractC39933c
    /* renamed from: y7 */
    public void mo161697y7(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        C39716c<T> c39716c;
        while (true) {
            c39716c = this.f144301c.get();
            if (c39716c != null && !c39716c.isUnsubscribed()) {
                break;
            }
            C39716c<T> c39716c2 = new C39716c<>(this.f144301c);
            c39716c2.m161703S();
            if (C0959k.m1530a(this.f144301c, c39716c, c39716c2)) {
                c39716c = c39716c2;
                break;
            }
        }
        boolean z11 = false;
        if (!c39716c.f144315j.get() && c39716c.f144315j.compareAndSet(false, true)) {
            z11 = true;
        }
        interfaceC39646b.call(c39716c);
        if (z11) {
            this.f144300b.m161157H6(c39716c);
        }
    }

    public OperatorPublish(C39625e.a<T> aVar, C39625e<? extends T> c39625e, AtomicReference<C39716c<T>> atomicReference) {
        super(aVar);
        this.f144300b = c39625e;
        this.f144301c = atomicReference;
    }
}
