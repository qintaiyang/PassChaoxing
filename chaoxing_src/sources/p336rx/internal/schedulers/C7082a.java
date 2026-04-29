package p336rx.internal.schedulers;

import androidx.camera.view.C0764k;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.RxThreadFactory;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7082a extends AbstractC6889h implements InterfaceC7090i {

    /* renamed from: c */
    public static final long f22164c;

    /* renamed from: d */
    public static final TimeUnit f22165d = TimeUnit.SECONDS;

    /* renamed from: e */
    public static final c f22166e;

    /* renamed from: f */
    public static final a f22167f;

    /* renamed from: a */
    public final ThreadFactory f22168a;

    /* renamed from: b */
    public final AtomicReference<a> f22169b = new AtomicReference<>(f22167f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.a$a */
    public static final class a {

        /* renamed from: a */
        public final ThreadFactory f22170a;

        /* renamed from: b */
        public final long f22171b;

        /* renamed from: c */
        public final ConcurrentLinkedQueue<c> f22172c;

        /* renamed from: d */
        public final C7164b f22173d;

        /* renamed from: e */
        public final ScheduledExecutorService f22174e;

        /* renamed from: f */
        public final Future<?> f22175f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.schedulers.a$a$a, reason: collision with other inner class name */
        public class ThreadFactoryC8025a implements ThreadFactory {

            /* renamed from: a */
            public final /* synthetic */ ThreadFactory f22176a;

            public ThreadFactoryC8025a(ThreadFactory threadFactory) {
                this.f22176a = threadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = this.f22176a.newThread(runnable);
                threadNewThread.setName(threadNewThread.getName() + " (Evictor)");
                return threadNewThread;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.a$a$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.m23625a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public void m23625a() {
            if (this.f22172c.isEmpty()) {
                return;
            }
            long jM23627c = m23627c();
            Iterator<c> it = this.f22172c.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.m23630T() > jM23627c) {
                    return;
                }
                if (this.f22172c.remove(next)) {
                    this.f22173d.m23959e(next);
                }
            }
        }

        /* renamed from: b */
        public c m23626b() {
            if (this.f22173d.isUnsubscribed()) {
                return C7082a.f22166e;
            }
            while (!this.f22172c.isEmpty()) {
                c cVarPoll = this.f22172c.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f22170a);
            this.f22173d.m23955a(cVar);
            return cVar;
        }

        /* renamed from: e */
        public void m23629e() {
            try {
                Future<?> future = this.f22175f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.f22174e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                this.f22173d.unsubscribe();
            } catch (Throwable th) {
                this.f22173d.unsubscribe();
                throw th;
            }
        }

        public a(ThreadFactory threadFactory, long j9, TimeUnit timeUnit) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            long nanos;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            this.f22170a = threadFactory;
            if (timeUnit != null) {
                nanos = timeUnit.toNanos(j9);
            } else {
                nanos = 0;
            }
            long j10 = nanos;
            this.f22171b = j10;
            this.f22172c = new ConcurrentLinkedQueue<>();
            this.f22173d = new C7164b();
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC8025a(threadFactory));
                C7088g.m23638S(scheduledExecutorServiceNewScheduledThreadPool);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new b(), j10, j10, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f22174e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f22175f = scheduledFutureScheduleWithFixedDelay;
        }

        /* renamed from: c */
        public long m23627c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        public void m23628d(c cVar) {
            cVar.m23631U(m23627c() + this.f22171b);
            this.f22172c.offer(cVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.a$b */
    public static final class b extends AbstractC6889h.a implements InterfaceC6862a {

        /* renamed from: b */
        public final a f22179b;

        /* renamed from: c */
        public final c f22180c;

        /* renamed from: a */
        public final C7164b f22178a = new C7164b();

        /* renamed from: d */
        public final AtomicBoolean f22181d = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.a$b$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6862a f22182a;

            public a(InterfaceC6862a interfaceC6862a) {
                this.f22182a = interfaceC6862a;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f22182a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            return schedule(interfaceC6862a, 0L, null);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22178a.isUnsubscribed();
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            if (this.f22178a.isUnsubscribed()) {
                return C7167e.m23968e();
            }
            ScheduledAction scheduledActionM23641J = this.f22180c.m23641J(new a(interfaceC6862a), j9, timeUnit);
            this.f22178a.m23955a(scheduledActionM23641J);
            scheduledActionM23641J.addParent(this.f22178a);
            return scheduledActionM23641J;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.f22181d.compareAndSet(false, true)) {
                this.f22180c.schedule(this);
            }
            this.f22178a.unsubscribe();
        }

        public b(a aVar) {
            this.f22179b = aVar;
            this.f22180c = aVar.m23626b();
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22179b.m23628d(this.f22180c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.a$c */
    public static final class c extends C7088g {

        /* renamed from: l */
        public long f22184l;

        /* renamed from: T */
        public long m23630T() {
            return this.f22184l;
        }

        /* renamed from: U */
        public void m23631U(long j9) {
            this.f22184l = j9;
        }

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f22184l = 0L;
        }
    }

    static {
        c cVar = new c(RxThreadFactory.NONE);
        f22166e = cVar;
        cVar.unsubscribe();
        a aVar = new a(null, 0L, null);
        f22167f = aVar;
        aVar.m23629e();
        f22164c = Integer.getInteger("rx.io-scheduler.keepalive", 60).intValue();
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new b(this.f22169b.get());
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = this.f22169b.get();
            aVar2 = f22167f;
            if (aVar == aVar2) {
                return;
            }
        } while (!C0764k.m594a(this.f22169b, aVar, aVar2));
        aVar.m23629e();
    }

    @Override // p336rx.internal.schedulers.InterfaceC7090i
    public void start() {
        a aVar = new a(this.f22168a, f22164c, f22165d);
        if (C0764k.m594a(this.f22169b, f22167f, aVar)) {
            return;
        }
        aVar.m23629e();
    }

    public C7082a(ThreadFactory threadFactory) {
        this.f22168a = threadFactory;
        start();
    }
}
