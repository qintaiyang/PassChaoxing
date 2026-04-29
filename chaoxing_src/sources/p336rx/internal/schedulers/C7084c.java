package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7165c;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7084c extends AbstractC6889h {

    /* renamed from: a */
    public final Executor f22202a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.c$a */
    public static final class a extends AbstractC6889h.a implements Runnable {
        final Executor executor;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final ConcurrentLinkedQueue<ScheduledAction> queue = new ConcurrentLinkedQueue<>();
        final AtomicInteger wip = new AtomicInteger();
        final C7164b tasks = new C7164b();
        final ScheduledExecutorService service = C7085d.m23635a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.c$a$a, reason: collision with other inner class name */
        public class C8027a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ C7165c f22203a;

            public C8027a(C7165c c7165c) {
                this.f22203a = c7165c;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.tasks.m23959e(this.f22203a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.c$a$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ C7165c f22205a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC6862a f22206b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC7141m f22207c;

            public b(C7165c c7165c, InterfaceC6862a interfaceC6862a, InterfaceC7141m interfaceC7141m) {
                this.f22205a = c7165c;
                this.f22206b = interfaceC6862a;
                this.f22207c = interfaceC7141m;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.f22205a.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                InterfaceC7141m interfaceC7141mSchedule = a.this.schedule(this.f22206b);
                this.f22205a.m23961b(interfaceC7141mSchedule);
                if (interfaceC7141mSchedule.getClass() == ScheduledAction.class) {
                    ((ScheduledAction) interfaceC7141mSchedule).add(this.f22207c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            if (isUnsubscribed()) {
                return C7167e.m23968e();
            }
            ScheduledAction scheduledAction = new ScheduledAction(C5874c.m19762P(interfaceC6862a), this.tasks);
            this.tasks.m23955a(scheduledAction);
            this.queue.offer(scheduledAction);
            if (this.wip.getAndIncrement() != 0) {
                return scheduledAction;
            }
            try {
                this.executor.execute(this);
                return scheduledAction;
            } catch (RejectedExecutionException e10) {
                this.tasks.m23959e(scheduledAction);
                this.wip.decrementAndGet();
                C5874c.m19755I(e10);
                throw e10;
            }
        }

        public a(Executor executor) {
            this.executor = executor;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.tasks.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC7141m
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

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            if (j9 <= 0) {
                return schedule(interfaceC6862a);
            }
            if (isUnsubscribed()) {
                return C7167e.m23968e();
            }
            InterfaceC6862a interfaceC6862aM19762P = C5874c.m19762P(interfaceC6862a);
            C7165c c7165c = new C7165c();
            C7165c c7165c2 = new C7165c();
            c7165c2.m23961b(c7165c);
            this.tasks.m23955a(c7165c2);
            InterfaceC7141m interfaceC7141mM23964a = C7167e.m23964a(new C8027a(c7165c2));
            ScheduledAction scheduledAction = new ScheduledAction(new b(c7165c2, interfaceC6862aM19762P, interfaceC7141mM23964a));
            c7165c.m23961b(scheduledAction);
            try {
                scheduledAction.add(this.service.schedule(scheduledAction, j9, timeUnit));
                return interfaceC7141mM23964a;
            } catch (RejectedExecutionException e10) {
                C5874c.m19755I(e10);
                throw e10;
            }
        }
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new a(this.f22202a);
    }

    public C7084c(Executor executor) {
        this.f22202a = executor;
    }
}
