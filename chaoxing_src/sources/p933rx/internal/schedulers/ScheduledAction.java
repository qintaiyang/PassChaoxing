package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C33015c;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.OnErrorNotImplementedException;
import p933rx.functions.InterfaceC39645a;
import p933rx.internal.util.C39919l;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, InterfaceC39924m {
    private static final long serialVersionUID = -3962399486978279857L;
    final InterfaceC39645a action;
    final C39919l cancel;
    public transient NBSRunnableInspect nbsHandler;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Remover extends AtomicBoolean implements InterfaceC39924m {
        private static final long serialVersionUID = 247232374289553518L;
        final C39947b parent;

        /* renamed from: s */
        final ScheduledAction f145369s;

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.m162405e(this.f145369s);
            }
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145369s.isUnsubscribed();
        }

        public Remover(ScheduledAction scheduledAction, C39947b c39947b) {
            this.f145369s = scheduledAction;
            this.parent = c39947b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Remover2 extends AtomicBoolean implements InterfaceC39924m {
        private static final long serialVersionUID = 247232374289553518L;
        final C39919l parent;

        /* renamed from: s */
        final ScheduledAction f145370s;

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.m162241d(this.f145370s);
            }
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145370s.isUnsubscribed();
        }

        public Remover2(ScheduledAction scheduledAction, C39919l c39919l) {
            this.f145370s = scheduledAction;
            this.parent = c39919l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.ScheduledAction$a */
    public final class C39860a implements InterfaceC39924m {

        /* renamed from: a */
        public final Future<?> f145371a;

        public C39860a(Future<?> future) {
            this.f145371a = future;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145371a.isCancelled();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (ScheduledAction.this.get() != Thread.currentThread()) {
                this.f145371a.cancel(true);
            } else {
                this.f145371a.cancel(false);
            }
        }
    }

    public ScheduledAction(InterfaceC39645a interfaceC39645a) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC39645a;
        this.cancel = new C39919l();
    }

    public void add(InterfaceC39924m interfaceC39924m) {
        this.cancel.m162238a(interfaceC39924m);
    }

    public void addParent(C39947b c39947b) {
        this.cancel.m162238a(new Remover(this, c39947b));
    }

    public void add(Future<?> future) {
        this.cancel.m162238a(new C39860a(future));
    }

    public void addParent(C39919l c39919l) {
        this.cancel.m162238a(new Remover2(this, c39919l));
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.cancel.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        if (this.cancel.isUnsubscribed()) {
            return;
        }
        this.cancel.unsubscribe();
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            try {
                try {
                    lazySet(Thread.currentThread());
                    this.action.call();
                } finally {
                    unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (OnErrorNotImplementedException e11) {
                signalError(new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e11));
            }
            unsubscribe();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            unsubscribe();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public void signalError(Throwable th2) {
        C33015c.m134136I(th2);
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    public ScheduledAction(InterfaceC39645a interfaceC39645a, C39947b c39947b) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC39645a;
        this.cancel = new C39919l(new Remover(this, c39947b));
    }

    public ScheduledAction(InterfaceC39645a interfaceC39645a, C39919l c39919l) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC39645a;
        this.cancel = new C39919l(new Remover2(this, c39919l));
    }
}
