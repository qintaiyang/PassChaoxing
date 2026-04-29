package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.OnErrorNotImplementedException;
import p336rx.functions.InterfaceC6862a;
import p336rx.internal.util.C7136l;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, InterfaceC7141m {
    private static final long serialVersionUID = -3962399486978279857L;
    final InterfaceC6862a action;
    final C7136l cancel;
    public transient NBSRunnableInspect nbsHandler;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Remover extends AtomicBoolean implements InterfaceC7141m {
        private static final long serialVersionUID = 247232374289553518L;
        final C7164b parent;

        /* renamed from: s */
        final ScheduledAction f22145s;

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.m23959e(this.f22145s);
            }
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22145s.isUnsubscribed();
        }

        public Remover(ScheduledAction scheduledAction, C7164b c7164b) {
            this.f22145s = scheduledAction;
            this.parent = c7164b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Remover2 extends AtomicBoolean implements InterfaceC7141m {
        private static final long serialVersionUID = 247232374289553518L;
        final C7136l parent;

        /* renamed from: s */
        final ScheduledAction f22146s;

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.m23795d(this.f22146s);
            }
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22146s.isUnsubscribed();
        }

        public Remover2(ScheduledAction scheduledAction, C7136l c7136l) {
            this.f22146s = scheduledAction;
            this.parent = c7136l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.ScheduledAction$a */
    public final class C7077a implements InterfaceC7141m {

        /* renamed from: a */
        public final Future<?> f22147a;

        public C7077a(Future<?> future) {
            this.f22147a = future;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22147a.isCancelled();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (ScheduledAction.this.get() != Thread.currentThread()) {
                this.f22147a.cancel(true);
            } else {
                this.f22147a.cancel(false);
            }
        }
    }

    public ScheduledAction(InterfaceC6862a interfaceC6862a) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC6862a;
        this.cancel = new C7136l();
    }

    public void add(InterfaceC7141m interfaceC7141m) {
        this.cancel.m23792a(interfaceC7141m);
    }

    public void addParent(C7164b c7164b) {
        this.cancel.m23792a(new Remover(this, c7164b));
    }

    public void add(Future<?> future) {
        this.cancel.m23792a(new C7077a(future));
    }

    public void addParent(C7136l c7136l) {
        this.cancel.m23792a(new Remover2(this, c7136l));
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.cancel.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC7141m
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
            } catch (OnErrorNotImplementedException e10) {
                signalError(new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e10));
            }
            unsubscribe();
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            unsubscribe();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public void signalError(Throwable th) {
        C5874c.m19755I(th);
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public ScheduledAction(InterfaceC6862a interfaceC6862a, C7164b c7164b) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC6862a;
        this.cancel = new C7136l(new Remover(this, c7164b));
    }

    public ScheduledAction(InterfaceC6862a interfaceC6862a, C7136l c7136l) {
        this.nbsHandler = new NBSRunnableInspect();
        this.action = interfaceC6862a;
        this.cancel = new C7136l(new Remover2(this, c7136l));
    }
}
