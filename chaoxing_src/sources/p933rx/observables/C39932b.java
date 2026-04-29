package p933rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.functions.Actions;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.operators.C39734b;
import p933rx.internal.operators.C39739c;
import p933rx.internal.operators.C39744d;
import p933rx.internal.operators.C39749e;
import p933rx.internal.operators.C39754f;
import p933rx.internal.operators.NotificationLite;
import p933rx.internal.util.C39911d;
import p933rx.internal.util.UtilityFunctions;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39932b<T> {

    /* renamed from: b */
    public static final Object f145625b = new Object();

    /* renamed from: c */
    public static final Object f145626c = new Object();

    /* renamed from: d */
    public static final Object f145627d = new Object();

    /* renamed from: a */
    public final C39625e<? extends T> f145628a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$a */
    public class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f145629f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f145630g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC39646b f145631h;

        public a(CountDownLatch countDownLatch, AtomicReference atomicReference, InterfaceC39646b interfaceC39646b) {
            this.f145629f = countDownLatch;
            this.f145630g = atomicReference;
            this.f145631h = interfaceC39646b;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145629f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145630g.set(th2);
            this.f145629f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145631h.call(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$b */
    public class b implements Iterable<T> {
        public b() {
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C39932b.this.m162295h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$c */
    public class c extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f145634f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f145635g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f145636h;

        public c(CountDownLatch countDownLatch, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f145634f = countDownLatch;
            this.f145635g = atomicReference;
            this.f145636h = atomicReference2;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145634f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145635g.set(th2);
            this.f145634f.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145636h.set(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$d */
    public class d extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ Throwable[] f145638f;

        /* renamed from: g */
        public final /* synthetic */ CountDownLatch f145639g;

        public d(Throwable[] thArr, CountDownLatch countDownLatch) {
            this.f145638f = thArr;
            this.f145639g = countDownLatch;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145639g.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145638f[0] = th2;
            this.f145639g.countDown();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$e */
    public class e extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ BlockingQueue f145641f;

        public e(BlockingQueue blockingQueue) {
            this.f145641f = blockingQueue;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145641f.offer(NotificationLite.m161588b());
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145641f.offer(NotificationLite.m161589c(th2));
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145641f.offer(NotificationLite.m161596j(t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$f */
    public class f extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ BlockingQueue f145643f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC39671g[] f145644g;

        public f(BlockingQueue blockingQueue, InterfaceC39671g[] interfaceC39671gArr) {
            this.f145643f = blockingQueue;
            this.f145644g = interfaceC39671gArr;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145643f.offer(NotificationLite.m161588b());
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145643f.offer(NotificationLite.m161589c(th2));
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145643f.offer(NotificationLite.m161596j(t11));
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            this.f145643f.offer(C39932b.f145625b);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f145644g[0] = interfaceC39671g;
            this.f145643f.offer(C39932b.f145626c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.b$g */
    public class g implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ BlockingQueue f145646a;

        public g(BlockingQueue blockingQueue) {
            this.f145646a = blockingQueue;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145646a.offer(C39932b.f145627d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.b$h */
    public class h implements InterfaceC39646b<Throwable> {
        public h() {
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162314f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162314f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$i */
    public class i implements InterfaceC39631f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f145649a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39646b f145650b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39645a f145651c;

        public i(InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
            this.f145649a = interfaceC39646b;
            this.f145650b = interfaceC39646b2;
            this.f145651c = interfaceC39645a;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145651c.call();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145650b.call(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145649a.call(t11);
        }
    }

    /* renamed from: g */
    public static <T> C39932b<T> m162287g(C39625e<? extends T> c39625e) {
        return new C39932b<>(c39625e);
    }

    /* renamed from: A */
    public Iterable<T> m162288A() {
        return new b();
    }

    /* renamed from: a */
    public final T m162289a(C39625e<? extends T> c39625e) throws InterruptedException {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C39911d.m162176a(countDownLatch, c39625e.m161348p5(new c(countDownLatch, atomicReference2, atomicReference)));
        if (atomicReference2.get() != null) {
            C39630a.m161400c((Throwable) atomicReference2.get());
        }
        return (T) atomicReference.get();
    }

    /* renamed from: b */
    public T m162290b() {
        return m162289a(this.f145628a.m161227V1());
    }

    /* renamed from: c */
    public T m162291c(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161234W1(interfaceC39659o));
    }

    /* renamed from: d */
    public T m162292d(T t11) {
        return m162289a(this.f145628a.m161267a3(UtilityFunctions.m162118c()).m161242X1(t11));
    }

    /* renamed from: e */
    public T m162293e(T t11, InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161214T1(interfaceC39659o).m161267a3(UtilityFunctions.m162118c()).m161242X1(t11));
    }

    /* renamed from: f */
    public void m162294f(InterfaceC39646b<? super T> interfaceC39646b) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        C39911d.m162176a(countDownLatch, this.f145628a.m161348p5(new a(countDownLatch, atomicReference, interfaceC39646b)));
        if (atomicReference.get() != null) {
            C39630a.m161400c((Throwable) atomicReference.get());
        }
    }

    /* renamed from: h */
    public Iterator<T> m162295h() {
        return C39754f.m161811a(this.f145628a);
    }

    /* renamed from: i */
    public T m162296i() {
        return m162289a(this.f145628a.m161221U2());
    }

    /* renamed from: j */
    public T m162297j(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161228V2(interfaceC39659o));
    }

    /* renamed from: k */
    public T m162298k(T t11) {
        return m162289a(this.f145628a.m161267a3(UtilityFunctions.m162118c()).m161235W2(t11));
    }

    /* renamed from: l */
    public T m162299l(T t11, InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161214T1(interfaceC39659o).m161267a3(UtilityFunctions.m162118c()).m161235W2(t11));
    }

    /* renamed from: m */
    public Iterable<T> m162300m() {
        return C39734b.m161753a(this.f145628a);
    }

    /* renamed from: n */
    public Iterable<T> m162301n(T t11) {
        return C39739c.m161764a(this.f145628a, t11);
    }

    /* renamed from: o */
    public Iterable<T> m162302o() {
        return C39744d.m161774a(this.f145628a);
    }

    /* renamed from: p */
    public T m162303p() {
        return m162289a(this.f145628a.m161190O4());
    }

    /* renamed from: q */
    public T m162304q(InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161195P4(interfaceC39659o));
    }

    /* renamed from: r */
    public T m162305r(T t11) {
        return m162289a(this.f145628a.m161267a3(UtilityFunctions.m162118c()).m161200Q4(t11));
    }

    /* renamed from: s */
    public T m162306s(T t11, InterfaceC39659o<? super T, Boolean> interfaceC39659o) {
        return m162289a(this.f145628a.m161214T1(interfaceC39659o).m161267a3(UtilityFunctions.m162118c()).m161200Q4(t11));
    }

    /* renamed from: t */
    public void m162307t() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = {null};
        C39911d.m162176a(countDownLatch, this.f145628a.m161348p5(new d(thArr, countDownLatch)));
        Throwable th2 = thArr[0];
        if (th2 != null) {
            C39630a.m161400c(th2);
        }
    }

    /* renamed from: u */
    public void m162308u(InterfaceC39631f<? super T> interfaceC39631f) {
        Object objPoll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        InterfaceC39924m interfaceC39924mM161348p5 = this.f145628a.m161348p5(new e(linkedBlockingQueue));
        do {
            try {
                try {
                    objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    interfaceC39631f.onError(e11);
                    interfaceC39924mM161348p5.unsubscribe();
                    return;
                }
            } catch (Throwable th2) {
                interfaceC39924mM161348p5.unsubscribe();
                throw th2;
            }
        } while (!NotificationLite.m161587a(interfaceC39631f, objPoll));
        interfaceC39924mM161348p5.unsubscribe();
    }

    /* renamed from: v */
    public void m162309v(AbstractC39923l<? super T> abstractC39923l) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        InterfaceC39671g[] interfaceC39671gArr = {null};
        f fVar = new f(linkedBlockingQueue, interfaceC39671gArr);
        abstractC39923l.m162245l(fVar);
        abstractC39923l.m162245l(C39950e.m162410a(new g(linkedBlockingQueue)));
        this.f145628a.m161348p5(fVar);
        while (!abstractC39923l.isUnsubscribed()) {
            try {
                try {
                    Object objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                    if (abstractC39923l.isUnsubscribed() || objPoll == f145627d) {
                        break;
                    }
                    if (objPoll == f145625b) {
                        abstractC39923l.onStart();
                    } else if (objPoll == f145626c) {
                        abstractC39923l.setProducer(interfaceC39671gArr[0]);
                    } else if (NotificationLite.m161587a(abstractC39923l, objPoll)) {
                        fVar.unsubscribe();
                        return;
                    }
                } catch (InterruptedException e11) {
                    Thread.currentThread().interrupt();
                    abstractC39923l.onError(e11);
                    fVar.unsubscribe();
                    return;
                }
            } finally {
                fVar.unsubscribe();
            }
        }
    }

    /* renamed from: w */
    public void m162310w(InterfaceC39646b<? super T> interfaceC39646b) {
        m162312y(interfaceC39646b, new h(), Actions.m161407a());
    }

    /* renamed from: y */
    public void m162312y(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<? super Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a) {
        m162308u(new i(interfaceC39646b, interfaceC39646b2, interfaceC39645a));
    }

    /* renamed from: z */
    public Future<T> m162313z() {
        return C39749e.m161783a(this.f145628a);
    }

    public C39932b(C39625e<? extends T> c39625e) {
        this.f145628a = c39625e;
    }

    /* renamed from: x */
    public void m162311x(InterfaceC39646b<? super T> interfaceC39646b, InterfaceC39646b<? super Throwable> interfaceC39646b2) {
        m162312y(interfaceC39646b, interfaceC39646b2, Actions.m161407a());
    }
}
