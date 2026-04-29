package p336rx.observables;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.functions.Actions;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.operators.C6951b;
import p336rx.internal.operators.C6956c;
import p336rx.internal.operators.C6961d;
import p336rx.internal.operators.C6966e;
import p336rx.internal.operators.C6971f;
import p336rx.internal.operators.NotificationLite;
import p336rx.internal.util.C7128d;
import p336rx.internal.util.UtilityFunctions;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.observables.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7149b<T> {

    /* renamed from: b */
    public static final Object f22401b = new Object();

    /* renamed from: c */
    public static final Object f22402c = new Object();

    /* renamed from: d */
    public static final Object f22403d = new Object();

    /* renamed from: a */
    public final C6842e<? extends T> f22404a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$a */
    public class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f22405f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f22406g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC6863b f22407h;

        public a(CountDownLatch countDownLatch, AtomicReference atomicReference, InterfaceC6863b interfaceC6863b) {
            this.f22405f = countDownLatch;
            this.f22406g = atomicReference;
            this.f22407h = interfaceC6863b;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22405f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22406g.set(th);
            this.f22405f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22407h.call(t9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$b */
    public class b implements Iterable<T> {
        public b() {
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return C7149b.this.m23849h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$c */
    public class c extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ CountDownLatch f22410f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference f22411g;

        /* renamed from: h */
        public final /* synthetic */ AtomicReference f22412h;

        public c(CountDownLatch countDownLatch, AtomicReference atomicReference, AtomicReference atomicReference2) {
            this.f22410f = countDownLatch;
            this.f22411g = atomicReference;
            this.f22412h = atomicReference2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22410f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22411g.set(th);
            this.f22410f.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22412h.set(t9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$d */
    public class d extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ Throwable[] f22414f;

        /* renamed from: g */
        public final /* synthetic */ CountDownLatch f22415g;

        public d(Throwable[] thArr, CountDownLatch countDownLatch) {
            this.f22414f = thArr;
            this.f22415g = countDownLatch;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22415g.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22414f[0] = th;
            this.f22415g.countDown();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$e */
    public class e extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ BlockingQueue f22417f;

        public e(BlockingQueue blockingQueue) {
            this.f22417f = blockingQueue;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22417f.offer(NotificationLite.m23142b());
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22417f.offer(NotificationLite.m23143c(th));
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22417f.offer(NotificationLite.m23150j(t9));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$f */
    public class f extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ BlockingQueue f22419f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6888g[] f22420g;

        public f(BlockingQueue blockingQueue, InterfaceC6888g[] interfaceC6888gArr) {
            this.f22419f = blockingQueue;
            this.f22420g = interfaceC6888gArr;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22419f.offer(NotificationLite.m23142b());
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22419f.offer(NotificationLite.m23143c(th));
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22419f.offer(NotificationLite.m23150j(t9));
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            this.f22419f.offer(C7149b.f22401b);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f22420g[0] = interfaceC6888g;
            this.f22419f.offer(C7149b.f22402c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.b$g */
    public class g implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ BlockingQueue f22422a;

        public g(BlockingQueue blockingQueue) {
            this.f22422a = blockingQueue;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22422a.offer(C7149b.f22403d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.b$h */
    public class h implements InterfaceC6863b<Throwable> {
        public h() {
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23868f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23868f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            OnErrorNotImplementedException onErrorNotImplementedException = new OnErrorNotImplementedException(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw onErrorNotImplementedException;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.b$i */
    public class i implements InterfaceC6848f<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f22425a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6863b f22426b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6862a f22427c;

        public i(InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
            this.f22425a = interfaceC6863b;
            this.f22426b = interfaceC6863b2;
            this.f22427c = interfaceC6862a;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22427c.call();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22426b.call(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22425a.call(t9);
        }
    }

    /* renamed from: g */
    public static <T> C7149b<T> m23841g(C6842e<? extends T> c6842e) {
        return new C7149b<>(c6842e);
    }

    /* renamed from: A */
    public Iterable<T> m23842A() {
        return new b();
    }

    /* renamed from: a */
    public final T m23843a(C6842e<? extends T> c6842e) throws InterruptedException {
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        C7128d.m23730a(countDownLatch, c6842e.m22902p5(new c(countDownLatch, atomicReference2, atomicReference)));
        if (atomicReference2.get() != null) {
            C6847a.m22954c((Throwable) atomicReference2.get());
        }
        return (T) atomicReference.get();
    }

    /* renamed from: b */
    public T m23844b() {
        return m23843a(this.f22404a.m22781V1());
    }

    /* renamed from: c */
    public T m23845c(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22788W1(interfaceC6876o));
    }

    /* renamed from: d */
    public T m23846d(T t9) {
        return m23843a(this.f22404a.m22821a3(UtilityFunctions.m23672c()).m22796X1(t9));
    }

    /* renamed from: e */
    public T m23847e(T t9, InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22768T1(interfaceC6876o).m22821a3(UtilityFunctions.m23672c()).m22796X1(t9));
    }

    /* renamed from: f */
    public void m23848f(InterfaceC6863b<? super T> interfaceC6863b) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        AtomicReference atomicReference = new AtomicReference();
        C7128d.m23730a(countDownLatch, this.f22404a.m22902p5(new a(countDownLatch, atomicReference, interfaceC6863b)));
        if (atomicReference.get() != null) {
            C6847a.m22954c((Throwable) atomicReference.get());
        }
    }

    /* renamed from: h */
    public Iterator<T> m23849h() {
        return C6971f.m23365a(this.f22404a);
    }

    /* renamed from: i */
    public T m23850i() {
        return m23843a(this.f22404a.m22775U2());
    }

    /* renamed from: j */
    public T m23851j(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22782V2(interfaceC6876o));
    }

    /* renamed from: k */
    public T m23852k(T t9) {
        return m23843a(this.f22404a.m22821a3(UtilityFunctions.m23672c()).m22789W2(t9));
    }

    /* renamed from: l */
    public T m23853l(T t9, InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22768T1(interfaceC6876o).m22821a3(UtilityFunctions.m23672c()).m22789W2(t9));
    }

    /* renamed from: m */
    public Iterable<T> m23854m() {
        return C6951b.m23307a(this.f22404a);
    }

    /* renamed from: n */
    public Iterable<T> m23855n(T t9) {
        return C6956c.m23318a(this.f22404a, t9);
    }

    /* renamed from: o */
    public Iterable<T> m23856o() {
        return C6961d.m23328a(this.f22404a);
    }

    /* renamed from: p */
    public T m23857p() {
        return m23843a(this.f22404a.m22744O4());
    }

    /* renamed from: q */
    public T m23858q(InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22749P4(interfaceC6876o));
    }

    /* renamed from: r */
    public T m23859r(T t9) {
        return m23843a(this.f22404a.m22821a3(UtilityFunctions.m23672c()).m22754Q4(t9));
    }

    /* renamed from: s */
    public T m23860s(T t9, InterfaceC6876o<? super T, Boolean> interfaceC6876o) {
        return m23843a(this.f22404a.m22768T1(interfaceC6876o).m22821a3(UtilityFunctions.m23672c()).m22754Q4(t9));
    }

    /* renamed from: t */
    public void m23861t() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = {null};
        C7128d.m23730a(countDownLatch, this.f22404a.m22902p5(new d(thArr, countDownLatch)));
        Throwable th = thArr[0];
        if (th != null) {
            C6847a.m22954c(th);
        }
    }

    /* renamed from: u */
    public void m23862u(InterfaceC6848f<? super T> interfaceC6848f) {
        Object objPoll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        InterfaceC7141m interfaceC7141mM22902p5 = this.f22404a.m22902p5(new e(linkedBlockingQueue));
        do {
            try {
                try {
                    objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    interfaceC6848f.onError(e10);
                    interfaceC7141mM22902p5.unsubscribe();
                    return;
                }
            } catch (Throwable th) {
                interfaceC7141mM22902p5.unsubscribe();
                throw th;
            }
        } while (!NotificationLite.m23141a(interfaceC6848f, objPoll));
        interfaceC7141mM22902p5.unsubscribe();
    }

    /* renamed from: v */
    public void m23863v(AbstractC7140l<? super T> abstractC7140l) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        InterfaceC6888g[] interfaceC6888gArr = {null};
        f fVar = new f(linkedBlockingQueue, interfaceC6888gArr);
        abstractC7140l.m23799l(fVar);
        abstractC7140l.m23799l(C7167e.m23964a(new g(linkedBlockingQueue)));
        this.f22404a.m22902p5(fVar);
        while (!abstractC7140l.isUnsubscribed()) {
            try {
                try {
                    Object objPoll = linkedBlockingQueue.poll();
                    if (objPoll == null) {
                        objPoll = linkedBlockingQueue.take();
                    }
                    if (abstractC7140l.isUnsubscribed() || objPoll == f22403d) {
                        break;
                    }
                    if (objPoll == f22401b) {
                        abstractC7140l.onStart();
                    } else if (objPoll == f22402c) {
                        abstractC7140l.setProducer(interfaceC6888gArr[0]);
                    } else if (NotificationLite.m23141a(abstractC7140l, objPoll)) {
                        fVar.unsubscribe();
                        return;
                    }
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    abstractC7140l.onError(e10);
                    fVar.unsubscribe();
                    return;
                }
            } finally {
                fVar.unsubscribe();
            }
        }
    }

    /* renamed from: w */
    public void m23864w(InterfaceC6863b<? super T> interfaceC6863b) {
        m23866y(interfaceC6863b, new h(), Actions.m22961a());
    }

    /* renamed from: y */
    public void m23866y(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<? super Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a) {
        m23862u(new i(interfaceC6863b, interfaceC6863b2, interfaceC6862a));
    }

    /* renamed from: z */
    public Future<T> m23867z() {
        return C6966e.m23337a(this.f22404a);
    }

    public C7149b(C6842e<? extends T> c6842e) {
        this.f22404a = c6842e;
    }

    /* renamed from: x */
    public void m23865x(InterfaceC6863b<? super T> interfaceC6863b, InterfaceC6863b<? super Throwable> interfaceC6863b2) {
        m23866y(interfaceC6863b, interfaceC6863b2, Actions.m22961a());
    }
}
