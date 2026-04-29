package io.reactivex.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34329a;
import io.reactivex.AbstractC34354h0;
import io.reactivex.AbstractC34821j;
import io.reactivex.InterfaceC34337d;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.processors.AbstractC34858a;
import io.reactivex.processors.UnicastProcessor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p40.InterfaceC38909e;
import r40.InterfaceC39440o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SchedulerWhen extends AbstractC34354h0 implements InterfaceC34340b {

    /* renamed from: f */
    public static final InterfaceC34340b f131916f = new C34779d();

    /* renamed from: g */
    public static final InterfaceC34340b f131917g = C34341c.m137945a();

    /* renamed from: c */
    public final AbstractC34354h0 f131918c;

    /* renamed from: d */
    public final AbstractC34858a<AbstractC34821j<AbstractC34329a>> f131919d;

    /* renamed from: e */
    public InterfaceC34340b f131920e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DelayedAction extends ScheduledAction {
        private final Runnable action;
        private final long delayTime;
        private final TimeUnit unit;

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC34340b callActual(AbstractC34354h0.c cVar, InterfaceC34337d interfaceC34337d) {
            return cVar.schedule(new RunnableC34777b(this.action, interfaceC34337d), this.delayTime, this.unit);
        }

        public DelayedAction(Runnable runnable, long j11, TimeUnit timeUnit) {
            this.action = runnable;
            this.delayTime = j11;
            this.unit = timeUnit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImmediateAction extends ScheduledAction {
        private final Runnable action;

        @Override // io.reactivex.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC34340b callActual(AbstractC34354h0.c cVar, InterfaceC34337d interfaceC34337d) {
            return cVar.schedule(new RunnableC34777b(this.action, interfaceC34337d));
        }

        public ImmediateAction(Runnable runnable) {
            this.action = runnable;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class ScheduledAction extends AtomicReference<InterfaceC34340b> implements InterfaceC34340b {
        public abstract InterfaceC34340b callActual(AbstractC34354h0.c cVar, InterfaceC34337d interfaceC34337d);

        public ScheduledAction() {
            super(SchedulerWhen.f131916f);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            InterfaceC34340b interfaceC34340b;
            InterfaceC34340b interfaceC34340b2 = SchedulerWhen.f131917g;
            do {
                interfaceC34340b = get();
                if (interfaceC34340b == SchedulerWhen.f131917g) {
                    return;
                }
            } while (!compareAndSet(interfaceC34340b, interfaceC34340b2));
            if (interfaceC34340b != SchedulerWhen.f131916f) {
                interfaceC34340b.dispose();
            }
        }

        public void call(AbstractC34354h0.c cVar, InterfaceC34337d interfaceC34337d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC34340b interfaceC34340b = get();
            if (interfaceC34340b == SchedulerWhen.f131917g) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC34340b interfaceC34340b2 = SchedulerWhen.f131916f;
            if (interfaceC34340b != interfaceC34340b2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC34340b interfaceC34340bCallActual = callActual(cVar, interfaceC34337d);
            if (!compareAndSet(interfaceC34340b2, interfaceC34340bCallActual)) {
                interfaceC34340bCallActual.dispose();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$a */
    public static final class C34776a implements InterfaceC39440o<ScheduledAction, AbstractC34329a> {

        /* renamed from: a */
        public final AbstractC34354h0.c f131921a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$a$a */
        public final class a extends AbstractC34329a {

            /* renamed from: a */
            public final ScheduledAction f131922a;

            public a(ScheduledAction scheduledAction) {
                this.f131922a = scheduledAction;
            }

            @Override // io.reactivex.AbstractC34329a
            /* renamed from: I0 */
            public void mo137877I0(InterfaceC34337d interfaceC34337d) {
                interfaceC34337d.onSubscribe(this.f131922a);
                this.f131922a.call(C34776a.this.f131921a, interfaceC34337d);
            }
        }

        @Override // r40.InterfaceC39440o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC34329a apply(ScheduledAction scheduledAction) {
            return new a(scheduledAction);
        }

        public C34776a(AbstractC34354h0.c cVar) {
            this.f131921a = cVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$b */
    public static class RunnableC34777b implements Runnable {
        final Runnable action;
        final InterfaceC34337d actionCompletable;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC34777b(Runnable runnable, InterfaceC34337d interfaceC34337d) {
            this.action = runnable;
            this.actionCompletable = interfaceC34337d;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.action.run();
            } finally {
                this.actionCompletable.onComplete();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$c */
    public static final class C34778c extends AbstractC34354h0.c {

        /* renamed from: a */
        public final AtomicBoolean f131924a = new AtomicBoolean();

        /* renamed from: b */
        public final AbstractC34858a<ScheduledAction> f131925b;

        /* renamed from: c */
        public final AbstractC34354h0.c f131926c;

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable, long j11, @InterfaceC38909e TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(runnable, j11, timeUnit);
            this.f131925b.onNext(delayedAction);
            return delayedAction;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            if (this.f131924a.compareAndSet(false, true)) {
                this.f131925b.onComplete();
                this.f131926c.dispose();
            }
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f131924a.get();
        }

        public C34778c(AbstractC34858a<ScheduledAction> abstractC34858a, AbstractC34354h0.c cVar) {
            this.f131925b = abstractC34858a;
            this.f131926c = cVar;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @InterfaceC38909e
        public InterfaceC34340b schedule(@InterfaceC38909e Runnable runnable) {
            ImmediateAction immediateAction = new ImmediateAction(runnable);
            this.f131925b.onNext(immediateAction);
            return immediateAction;
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    @InterfaceC38909e
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        AbstractC34354h0.c cVarMo137964d = this.f131918c.mo137964d();
        AbstractC34858a<T> abstractC34858aM138661k = UnicastProcessor.m138651m().m138661k();
        AbstractC34821j<AbstractC34329a> map = abstractC34858aM138661k.map(new C34776a(cVarMo137964d));
        C34778c c34778c = new C34778c(abstractC34858aM138661k, cVarMo137964d);
        this.f131919d.onNext(map);
        return c34778c;
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public void dispose() {
        this.f131920e.dispose();
    }

    @Override // io.reactivex.disposables.InterfaceC34340b
    public boolean isDisposed() {
        return this.f131920e.isDisposed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SchedulerWhen(InterfaceC39440o<AbstractC34821j<AbstractC34821j<AbstractC34329a>>, AbstractC34329a> interfaceC39440o, AbstractC34354h0 abstractC34354h0) {
        this.f131918c = abstractC34354h0;
        AbstractC34858a abstractC34858aM138661k = UnicastProcessor.m138651m().m138661k();
        this.f131919d = abstractC34858aM138661k;
        try {
            this.f131920e = ((AbstractC34329a) interfaceC39440o.apply(abstractC34858aM138661k)).m137871F0();
        } catch (Throwable th2) {
            throw ExceptionHelper.m138447f(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.reactivex.internal.schedulers.SchedulerWhen$d */
    public static final class C34779d implements InterfaceC34340b {
        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return false;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
        }
    }
}
