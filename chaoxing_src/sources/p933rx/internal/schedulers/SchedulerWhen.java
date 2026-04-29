package p933rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39672h;
import p933rx.C39622b;
import p933rx.C39625e;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39659o;
import p933rx.internal.operators.BufferUntilSubscriber;
import p933rx.subjects.PublishSubject;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class SchedulerWhen extends AbstractC39672h implements InterfaceC39924m {

    /* renamed from: d */
    public static final InterfaceC39924m f145373d = new C39863c();

    /* renamed from: e */
    public static final InterfaceC39924m f145374e = C39950e.m162414e();

    /* renamed from: a */
    public final AbstractC39672h f145375a;

    /* renamed from: b */
    public final InterfaceC39631f<C39625e<C39622b>> f145376b;

    /* renamed from: c */
    public final InterfaceC39924m f145377c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DelayedAction extends ScheduledAction {
        private final InterfaceC39645a action;
        private final long delayTime;
        private final TimeUnit unit;

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC39924m callActual(AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d) {
            return aVar.schedule(new C39864d(this.action, interfaceC39624d), this.delayTime, this.unit);
        }

        public DelayedAction(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            this.action = interfaceC39645a;
            this.delayTime = j11;
            this.unit = timeUnit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImmediateAction extends ScheduledAction {
        private final InterfaceC39645a action;

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC39924m callActual(AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d) {
            return aVar.schedule(new C39864d(this.action, interfaceC39624d));
        }

        public ImmediateAction(InterfaceC39645a interfaceC39645a) {
            this.action = interfaceC39645a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class ScheduledAction extends AtomicReference<InterfaceC39924m> implements InterfaceC39924m {
        public abstract InterfaceC39924m callActual(AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d);

        public ScheduledAction() {
            super(SchedulerWhen.f145373d);
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            InterfaceC39924m interfaceC39924m;
            InterfaceC39924m interfaceC39924m2 = SchedulerWhen.f145374e;
            do {
                interfaceC39924m = get();
                if (interfaceC39924m == SchedulerWhen.f145374e) {
                    return;
                }
            } while (!compareAndSet(interfaceC39924m, interfaceC39924m2));
            if (interfaceC39924m != SchedulerWhen.f145373d) {
                interfaceC39924m.unsubscribe();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void call(AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39924m interfaceC39924m = get();
            if (interfaceC39924m == SchedulerWhen.f145374e) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC39924m interfaceC39924m2 = SchedulerWhen.f145373d;
            if (interfaceC39924m != interfaceC39924m2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC39924m interfaceC39924mCallActual = callActual(aVar, interfaceC39624d);
            if (!compareAndSet(interfaceC39924m2, interfaceC39924mCallActual)) {
                interfaceC39924mCallActual.unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return get().isUnsubscribed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.SchedulerWhen$a */
    public class C39861a implements InterfaceC39659o<ScheduledAction, C39622b> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h.a f145378a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.SchedulerWhen$a$a */
        public class a implements C39622b.j0 {

            /* renamed from: a */
            public final /* synthetic */ ScheduledAction f145380a;

            public a(ScheduledAction scheduledAction) {
                this.f145380a = scheduledAction;
            }

            @Override // p933rx.functions.InterfaceC39646b
            public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m162070f(interfaceC39624d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m162070f(InterfaceC39624d interfaceC39624d) {
                NBSRunnableInstrumentation.preRunMethod(this);
                interfaceC39624d.onSubscribe(this.f145380a);
                this.f145380a.call(C39861a.this.f145378a, interfaceC39624d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C39861a(AbstractC39672h.a aVar) {
            this.f145378a = aVar;
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ C39622b call(ScheduledAction scheduledAction) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b c39622bM162069f = m162069f(scheduledAction);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39622bM162069f;
        }

        /* renamed from: f */
        public C39622b m162069f(ScheduledAction scheduledAction) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b c39622bM160900p = C39622b.m160900p(new a(scheduledAction));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39622bM160900p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.SchedulerWhen$b */
    public class C39862b extends AbstractC39672h.a {

        /* renamed from: a */
        public final AtomicBoolean f145382a = new AtomicBoolean();

        /* renamed from: b */
        public final /* synthetic */ AbstractC39672h.a f145383b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39631f f145384c;

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(interfaceC39645a, j11, timeUnit);
            this.f145384c.onNext(delayedAction);
            return delayedAction;
        }

        public C39862b(AbstractC39672h.a aVar, InterfaceC39631f interfaceC39631f) {
            this.f145383b = aVar;
            this.f145384c = interfaceC39631f;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145382a.get();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.f145382a.compareAndSet(false, true)) {
                this.f145383b.unsubscribe();
                this.f145384c.onCompleted();
            }
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            ImmediateAction immediateAction = new ImmediateAction(interfaceC39645a);
            this.f145384c.onNext(immediateAction);
            return immediateAction;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.SchedulerWhen$d */
    public static class C39864d implements InterfaceC39645a {

        /* renamed from: a */
        public InterfaceC39624d f145386a;

        /* renamed from: b */
        public InterfaceC39645a f145387b;

        public C39864d(InterfaceC39645a interfaceC39645a, InterfaceC39624d interfaceC39624d) {
            this.f145387b = interfaceC39645a;
            this.f145386a = interfaceC39624d;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f145387b.call();
            } finally {
                this.f145386a.onCompleted();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        AbstractC39672h.a aVarMo135074a = this.f145375a.mo135074a();
        BufferUntilSubscriber bufferUntilSubscriberM161567w7 = BufferUntilSubscriber.m161567w7();
        C32790f c32790f = new C32790f(bufferUntilSubscriberM161567w7);
        Object objM161267a3 = bufferUntilSubscriberM161567w7.m161267a3(new C39861a(aVarMo135074a));
        C39862b c39862b = new C39862b(aVarMo135074a, c32790f);
        this.f145376b.onNext(objM161267a3);
        return c39862b;
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145377c.isUnsubscribed();
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        this.f145377c.unsubscribe();
    }

    public SchedulerWhen(InterfaceC39659o<C39625e<C39625e<C39622b>>, C39622b> interfaceC39659o, AbstractC39672h abstractC39672h) {
        this.f145375a = abstractC39672h;
        PublishSubject publishSubjectM162325w7 = PublishSubject.m162325w7();
        this.f145376b = new C32790f(publishSubjectM162325w7);
        this.f145377c = interfaceC39659o.call(publishSubjectM162325w7.m161175L3()).m160939n0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.SchedulerWhen$c */
    public static class C39863c implements InterfaceC39924m {
        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return false;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
        }
    }
}
