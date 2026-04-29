package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C33323d;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.C39625e;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.internal.operators.NotificationLite;
import p933rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39944e<T> extends AbstractC39943d<T, T> {

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f145705b;

    /* renamed from: c */
    public final AbstractC39672h.a f145706c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$a */
    public static class a implements InterfaceC39646b<SubjectSubscriptionManager.C39939c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f145707a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f145707a = subjectSubscriptionManager;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162391f((SubjectSubscriptionManager.C39939c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162391f(SubjectSubscriptionManager.C39939c<T> c39939c) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            c39939c.m162352b(this.f145707a.getLatest());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$b */
    public class b implements InterfaceC39645a {
        public b() {
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39944e.this.m162388x7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$c */
    public class c implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ Throwable f145709a;

        public c(Throwable th2) {
            this.f145709a = th2;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39944e.this.m162389y7(this.f145709a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$d */
    public class d implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ Object f145711a;

        public d(Object obj) {
            this.f145711a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39944e.this.m162390z7(this.f145711a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C39944e<T> m162384w7(C33323d c33323d) {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        a aVar = new a(subjectSubscriptionManager);
        subjectSubscriptionManager.onAdded = aVar;
        subjectSubscriptionManager.onTerminated = aVar;
        return new C39944e<>(subjectSubscriptionManager, subjectSubscriptionManager, c33323d);
    }

    /* renamed from: A7 */
    public void m162385A7(long j11) {
        this.f145706c.schedule(new b(), j11, TimeUnit.MILLISECONDS);
    }

    /* renamed from: B7 */
    public void m162386B7(Throwable th2, long j11) {
        this.f145706c.schedule(new c(th2), j11, TimeUnit.MILLISECONDS);
    }

    /* renamed from: C7 */
    public void m162387C7(T t11, long j11) {
        this.f145706c.schedule(new d(t11), j11, TimeUnit.MILLISECONDS);
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        m162385A7(0L);
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        m162386B7(th2, 0L);
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        m162387C7(t11, 0L);
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145705b.observers().length > 0;
    }

    /* renamed from: x7 */
    public void m162388x7() {
        SubjectSubscriptionManager<T> subjectSubscriptionManager = this.f145705b;
        if (subjectSubscriptionManager.active) {
            for (SubjectSubscriptionManager.C39939c<T> c39939c : subjectSubscriptionManager.terminate(NotificationLite.m161588b())) {
                c39939c.onCompleted();
            }
        }
    }

    /* renamed from: y7 */
    public void m162389y7(Throwable th2) {
        SubjectSubscriptionManager<T> subjectSubscriptionManager = this.f145705b;
        if (subjectSubscriptionManager.active) {
            for (SubjectSubscriptionManager.C39939c<T> c39939c : subjectSubscriptionManager.terminate(NotificationLite.m161589c(th2))) {
                c39939c.onError(th2);
            }
        }
    }

    /* renamed from: z7 */
    public void m162390z7(T t11) {
        for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145705b.observers()) {
            c39939c.onNext(t11);
        }
    }

    public C39944e(C39625e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager, C33323d c33323d) {
        super(aVar);
        this.f145705b = subjectSubscriptionManager;
        this.f145706c = c33323d.mo135074a();
    }
}
