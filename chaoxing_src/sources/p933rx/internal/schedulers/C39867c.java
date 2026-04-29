package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39948c;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39867c extends AbstractC39672h {

    /* renamed from: a */
    public final Executor f145426a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.c$a */
    public static final class a extends AbstractC39672h.a implements Runnable {
        final Executor executor;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final ConcurrentLinkedQueue<ScheduledAction> queue = new ConcurrentLinkedQueue<>();
        final AtomicInteger wip = new AtomicInteger();
        final C39947b tasks = new C39947b();
        final ScheduledExecutorService service = C39868d.m162081a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.c$a$a, reason: collision with other inner class name */
        public class C42315a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ C39948c f145427a;

            public C42315a(C39948c c39948c) {
                this.f145427a = c39948c;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.tasks.m162405e(this.f145427a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.c$a$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ C39948c f145429a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC39645a f145430b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC39924m f145431c;

            public b(C39948c c39948c, InterfaceC39645a interfaceC39645a, InterfaceC39924m interfaceC39924m) {
                this.f145429a = c39948c;
                this.f145430b = interfaceC39645a;
                this.f145431c = interfaceC39924m;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.f145429a.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                InterfaceC39924m interfaceC39924mSchedule = a.this.schedule(this.f145430b);
                this.f145429a.m162407b(interfaceC39924mSchedule);
                if (interfaceC39924mSchedule.getClass() == ScheduledAction.class) {
                    ((ScheduledAction) interfaceC39924mSchedule).add(this.f145431c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            if (isUnsubscribed()) {
                return C39950e.m162414e();
            }
            ScheduledAction scheduledAction = new ScheduledAction(C33015c.m134143P(interfaceC39645a), this.tasks);
            this.tasks.m162401a(scheduledAction);
            this.queue.offer(scheduledAction);
            if (this.wip.getAndIncrement() != 0) {
                return scheduledAction;
            }
            try {
                this.executor.execute(this);
                return scheduledAction;
            } catch (RejectedExecutionException e11) {
                this.tasks.m162405e(scheduledAction);
                this.wip.decrementAndGet();
                C33015c.m134136I(e11);
                throw e11;
            }
        }

        public a(Executor executor) {
            this.executor = executor;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.tasks.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.tasks.unsubscribe();
            this.queue.clear();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            while (!this.tasks.isUnsubscribed()) {
                ScheduledAction scheduledActionPoll = this.queue.poll();
                if (scheduledActionPoll == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!scheduledActionPoll.isUnsubscribed()) {
                    if (!this.tasks.isUnsubscribed()) {
                        scheduledActionPoll.run();
                    } else {
                        this.queue.clear();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            this.queue.clear();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            if (j11 <= 0) {
                return schedule(interfaceC39645a);
            }
            if (isUnsubscribed()) {
                return C39950e.m162414e();
            }
            InterfaceC39645a interfaceC39645aM134143P = C33015c.m134143P(interfaceC39645a);
            C39948c c39948c = new C39948c();
            C39948c c39948c2 = new C39948c();
            c39948c2.m162407b(c39948c);
            this.tasks.m162401a(c39948c2);
            InterfaceC39924m interfaceC39924mM162410a = C39950e.m162410a(new C42315a(c39948c2));
            ScheduledAction scheduledAction = new ScheduledAction(new b(c39948c2, interfaceC39645aM134143P, interfaceC39924mM162410a));
            c39948c.m162407b(scheduledAction);
            try {
                scheduledAction.add(this.service.schedule(scheduledAction, j11, timeUnit));
                return interfaceC39924mM162410a;
            } catch (RejectedExecutionException e11) {
                C33015c.m134136I(e11);
                throw e11;
            }
        }
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new a(this.f145426a);
    }

    public C39867c(Executor executor) {
        this.f145426a = executor;
    }
}
