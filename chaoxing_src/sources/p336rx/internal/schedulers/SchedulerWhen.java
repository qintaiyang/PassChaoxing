package p336rx.internal.schedulers;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC6889h;
import p336rx.C6839b;
import p336rx.C6842e;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6876o;
import p336rx.internal.operators.BufferUntilSubscriber;
import p336rx.subjects.PublishSubject;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class SchedulerWhen extends AbstractC6889h implements InterfaceC7141m {

    /* renamed from: d */
    public static final InterfaceC7141m f22149d = new C7080c();

    /* renamed from: e */
    public static final InterfaceC7141m f22150e = C7167e.m23968e();

    /* renamed from: a */
    public final AbstractC6889h f22151a;

    /* renamed from: b */
    public final InterfaceC6848f<C6842e<C6839b>> f22152b;

    /* renamed from: c */
    public final InterfaceC7141m f22153c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DelayedAction extends ScheduledAction {
        private final InterfaceC6862a action;
        private final long delayTime;
        private final TimeUnit unit;

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC7141m callActual(AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d) {
            return aVar.schedule(new C7081d(this.action, interfaceC6841d), this.delayTime, this.unit);
        }

        public DelayedAction(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            this.action = interfaceC6862a;
            this.delayTime = j9;
            this.unit = timeUnit;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImmediateAction extends ScheduledAction {
        private final InterfaceC6862a action;

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC7141m callActual(AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d) {
            return aVar.schedule(new C7081d(this.action, interfaceC6841d));
        }

        public ImmediateAction(InterfaceC6862a interfaceC6862a) {
            this.action = interfaceC6862a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class ScheduledAction extends AtomicReference<InterfaceC7141m> implements InterfaceC7141m {
        public abstract InterfaceC7141m callActual(AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d);

        public ScheduledAction() {
            super(SchedulerWhen.f22149d);
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            InterfaceC7141m interfaceC7141m;
            InterfaceC7141m interfaceC7141m2 = SchedulerWhen.f22150e;
            do {
                interfaceC7141m = get();
                if (interfaceC7141m == SchedulerWhen.f22150e) {
                    return;
                }
            } while (!compareAndSet(interfaceC7141m, interfaceC7141m2));
            if (interfaceC7141m != SchedulerWhen.f22149d) {
                interfaceC7141m.unsubscribe();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void call(AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7141m interfaceC7141m = get();
            if (interfaceC7141m == SchedulerWhen.f22150e) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC7141m interfaceC7141m2 = SchedulerWhen.f22149d;
            if (interfaceC7141m != interfaceC7141m2) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            InterfaceC7141m interfaceC7141mCallActual = callActual(aVar, interfaceC6841d);
            if (!compareAndSet(interfaceC7141m2, interfaceC7141mCallActual)) {
                interfaceC7141mCallActual.unsubscribe();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return get().isUnsubscribed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.SchedulerWhen$a */
    public class C7078a implements InterfaceC6876o<ScheduledAction, C6839b> {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h.a f22154a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.schedulers.SchedulerWhen$a$a */
        public class a implements C6839b.j0 {

            /* renamed from: a */
            public final /* synthetic */ ScheduledAction f22156a;

            public a(ScheduledAction scheduledAction) {
                this.f22156a = scheduledAction;
            }

            @Override // p336rx.functions.InterfaceC6863b
            public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m23624f(interfaceC6841d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m23624f(InterfaceC6841d interfaceC6841d) {
                NBSRunnableInstrumentation.preRunMethod(this);
                interfaceC6841d.onSubscribe(this.f22156a);
                this.f22156a.call(C7078a.this.f22154a, interfaceC6841d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C7078a(AbstractC6889h.a aVar) {
            this.f22154a = aVar;
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ C6839b call(ScheduledAction scheduledAction) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b c6839bM23623f = m23623f(scheduledAction);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6839bM23623f;
        }

        /* renamed from: f */
        public C6839b m23623f(ScheduledAction scheduledAction) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b c6839bM22454p = C6839b.m22454p(new a(scheduledAction));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6839bM22454p;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.SchedulerWhen$b */
    public class C7079b extends AbstractC6889h.a {

        /* renamed from: a */
        public final AtomicBoolean f22158a = new AtomicBoolean();

        /* renamed from: b */
        public final /* synthetic */ AbstractC6889h.a f22159b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6848f f22160c;

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            DelayedAction delayedAction = new DelayedAction(interfaceC6862a, j9, timeUnit);
            this.f22160c.onNext(delayedAction);
            return delayedAction;
        }

        public C7079b(AbstractC6889h.a aVar, InterfaceC6848f interfaceC6848f) {
            this.f22159b = aVar;
            this.f22160c = interfaceC6848f;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22158a.get();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.f22158a.compareAndSet(false, true)) {
                this.f22159b.unsubscribe();
                this.f22160c.onCompleted();
            }
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            ImmediateAction immediateAction = new ImmediateAction(interfaceC6862a);
            this.f22160c.onNext(immediateAction);
            return immediateAction;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.schedulers.SchedulerWhen$d */
    public static class C7081d implements InterfaceC6862a {

        /* renamed from: a */
        public InterfaceC6841d f22162a;

        /* renamed from: b */
        public InterfaceC6862a f22163b;

        public C7081d(InterfaceC6862a interfaceC6862a, InterfaceC6841d interfaceC6841d) {
            this.f22163b = interfaceC6862a;
            this.f22162a = interfaceC6841d;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.f22163b.call();
            } finally {
                this.f22162a.onCompleted();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        AbstractC6889h.a aVarMo19979a = this.f22151a.mo19979a();
        BufferUntilSubscriber bufferUntilSubscriberM23121w7 = BufferUntilSubscriber.m23121w7();
        C5819f c5819f = new C5819f(bufferUntilSubscriberM23121w7);
        Object objM22821a3 = bufferUntilSubscriberM23121w7.m22821a3(new C7078a(aVarMo19979a));
        C7079b c7079b = new C7079b(aVarMo19979a, c5819f);
        this.f22152b.onNext(objM22821a3);
        return c7079b;
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22153c.isUnsubscribed();
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        this.f22153c.unsubscribe();
    }

    public SchedulerWhen(InterfaceC6876o<C6842e<C6842e<C6839b>>, C6839b> interfaceC6876o, AbstractC6889h abstractC6889h) {
        this.f22151a = abstractC6889h;
        PublishSubject publishSubjectM23879w7 = PublishSubject.m23879w7();
        this.f22152b = new C5819f(publishSubjectM23879w7);
        this.f22153c = interfaceC6876o.call(publishSubjectM23879w7.m22729L3()).m22493n0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.SchedulerWhen$c */
    public static class C7080c implements InterfaceC7141m {
        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return false;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
        }
    }
}
