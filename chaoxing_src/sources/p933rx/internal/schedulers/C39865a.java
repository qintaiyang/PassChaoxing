package p933rx.internal.schedulers;

import androidx.camera.view.C0959k;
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
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.RxThreadFactory;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39865a extends AbstractC39672h implements InterfaceC39873i {

    /* renamed from: c */
    public static final long f145388c;

    /* renamed from: d */
    public static final TimeUnit f145389d = TimeUnit.SECONDS;

    /* renamed from: e */
    public static final c f145390e;

    /* renamed from: f */
    public static final a f145391f;

    /* renamed from: a */
    public final ThreadFactory f145392a;

    /* renamed from: b */
    public final AtomicReference<a> f145393b = new AtomicReference<>(f145391f);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.a$a */
    public static final class a {

        /* renamed from: a */
        public final ThreadFactory f145394a;

        /* renamed from: b */
        public final long f145395b;

        /* renamed from: c */
        public final ConcurrentLinkedQueue<c> f145396c;

        /* renamed from: d */
        public final C39947b f145397d;

        /* renamed from: e */
        public final ScheduledExecutorService f145398e;

        /* renamed from: f */
        public final Future<?> f145399f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.schedulers.a$a$a, reason: collision with other inner class name */
        public class ThreadFactoryC42313a implements ThreadFactory {

            /* renamed from: a */
            public final /* synthetic */ ThreadFactory f145400a;

            public ThreadFactoryC42313a(ThreadFactory threadFactory) {
                this.f145400a = threadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread threadNewThread = this.f145400a.newThread(runnable);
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
                a.this.m162071a();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public void m162071a() {
            if (this.f145396c.isEmpty()) {
                return;
            }
            long jM162073c = m162073c();
            Iterator<c> it = this.f145396c.iterator();
            while (it.hasNext()) {
                c next = it.next();
                if (next.m162076T() > jM162073c) {
                    return;
                }
                if (this.f145396c.remove(next)) {
                    this.f145397d.m162405e(next);
                }
            }
        }

        /* renamed from: b */
        public c m162072b() {
            if (this.f145397d.isUnsubscribed()) {
                return C39865a.f145390e;
            }
            while (!this.f145396c.isEmpty()) {
                c cVarPoll = this.f145396c.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f145394a);
            this.f145397d.m162401a(cVar);
            return cVar;
        }

        /* renamed from: e */
        public void m162075e() {
            try {
                Future<?> future = this.f145399f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.f145398e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                this.f145397d.unsubscribe();
            } catch (Throwable th2) {
                this.f145397d.unsubscribe();
                throw th2;
            }
        }

        public a(ThreadFactory threadFactory, long j11, TimeUnit timeUnit) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
            long nanos;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            this.f145394a = threadFactory;
            if (timeUnit != null) {
                nanos = timeUnit.toNanos(j11);
            } else {
                nanos = 0;
            }
            long j12 = nanos;
            this.f145395b = j12;
            this.f145396c = new ConcurrentLinkedQueue<>();
            this.f145397d = new C39947b();
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactoryC42313a(threadFactory));
                C39871g.m162084S(scheduledExecutorServiceNewScheduledThreadPool);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new b(), j12, j12, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f145398e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f145399f = scheduledFutureScheduleWithFixedDelay;
        }

        /* renamed from: c */
        public long m162073c() {
            return System.nanoTime();
        }

        /* renamed from: d */
        public void m162074d(c cVar) {
            cVar.m162077U(m162073c() + this.f145395b);
            this.f145396c.offer(cVar);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.a$b */
    public static final class b extends AbstractC39672h.a implements InterfaceC39645a {

        /* renamed from: b */
        public final a f145403b;

        /* renamed from: c */
        public final c f145404c;

        /* renamed from: a */
        public final C39947b f145402a = new C39947b();

        /* renamed from: d */
        public final AtomicBoolean f145405d = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.a$b$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39645a f145406a;

            public a(InterfaceC39645a interfaceC39645a) {
                this.f145406a = interfaceC39645a;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    this.f145406a.call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            return schedule(interfaceC39645a, 0L, null);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145402a.isUnsubscribed();
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            if (this.f145402a.isUnsubscribed()) {
                return C39950e.m162414e();
            }
            ScheduledAction scheduledActionM162087J = this.f145404c.m162087J(new a(interfaceC39645a), j11, timeUnit);
            this.f145402a.m162401a(scheduledActionM162087J);
            scheduledActionM162087J.addParent(this.f145402a);
            return scheduledActionM162087J;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.f145405d.compareAndSet(false, true)) {
                this.f145404c.schedule(this);
            }
            this.f145402a.unsubscribe();
        }

        public b(a aVar) {
            this.f145403b = aVar;
            this.f145404c = aVar.m162072b();
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145403b.m162074d(this.f145404c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.a$c */
    public static final class c extends C39871g {

        /* renamed from: l */
        public long f145408l;

        /* renamed from: T */
        public long m162076T() {
            return this.f145408l;
        }

        /* renamed from: U */
        public void m162077U(long j11) {
            this.f145408l = j11;
        }

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f145408l = 0L;
        }
    }

    static {
        c cVar = new c(RxThreadFactory.NONE);
        f145390e = cVar;
        cVar.unsubscribe();
        a aVar = new a(null, 0L, null);
        f145391f = aVar;
        aVar.m162075e();
        f145388c = Integer.getInteger("rx.io-scheduler.keepalive", 60).intValue();
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new b(this.f145393b.get());
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void shutdown() {
        a aVar;
        a aVar2;
        do {
            aVar = this.f145393b.get();
            aVar2 = f145391f;
            if (aVar == aVar2) {
                return;
            }
        } while (!C0959k.m1530a(this.f145393b, aVar, aVar2));
        aVar.m162075e();
    }

    @Override // p933rx.internal.schedulers.InterfaceC39873i
    public void start() {
        a aVar = new a(this.f145392a, f145388c, f145389d);
        if (C0959k.m1530a(this.f145393b, f145391f, aVar)) {
            return;
        }
        aVar.m162075e();
    }

    public C39865a(ThreadFactory threadFactory) {
        this.f145392a = threadFactory;
        start();
    }
}
