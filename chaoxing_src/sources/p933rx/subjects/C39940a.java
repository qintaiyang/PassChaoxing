package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39646b;
import p933rx.internal.operators.NotificationLite;
import p933rx.internal.producers.SingleProducer;
import p933rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39940a<T> extends AbstractC39943d<T, T> {

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f145696b;

    /* renamed from: c */
    public volatile Object f145697c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.a$a */
    public static class a implements InterfaceC39646b<SubjectSubscriptionManager.C39939c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f145698a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f145698a = subjectSubscriptionManager;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162369f((SubjectSubscriptionManager.C39939c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162369f(SubjectSubscriptionManager.C39939c<T> c39939c) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object latest = this.f145698a.getLatest();
            if (latest != null && !NotificationLite.m161592f(latest)) {
                if (NotificationLite.m161593g(latest)) {
                    c39939c.onError(NotificationLite.m161590d(latest));
                } else {
                    c39939c.f145688a.setProducer(new SingleProducer(c39939c.f145688a, NotificationLite.m161591e(latest)));
                }
            } else {
                c39939c.onCompleted();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C39940a<T> m162363w7() {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        subjectSubscriptionManager.onTerminated = new a(subjectSubscriptionManager);
        return new C39940a<>(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    /* renamed from: A7 */
    public boolean m162364A7() {
        return NotificationLite.m161593g(this.f145696b.getLatest());
    }

    /* renamed from: B7 */
    public boolean m162365B7() {
        return !NotificationLite.m161593g(this.f145696b.getLatest()) && NotificationLite.m161594h(this.f145697c);
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f145696b.active) {
            Object objM161588b = this.f145697c;
            if (objM161588b == null) {
                objM161588b = NotificationLite.m161588b();
            }
            for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145696b.terminate(objM161588b)) {
                if (objM161588b == NotificationLite.m161588b()) {
                    c39939c.onCompleted();
                } else {
                    c39939c.f145688a.setProducer(new SingleProducer(c39939c.f145688a, NotificationLite.m161591e(objM161588b)));
                }
            }
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        if (this.f145696b.active) {
            ArrayList arrayList = null;
            for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145696b.terminate(NotificationLite.m161589c(th2))) {
                try {
                    c39939c.onError(th2);
                } catch (Throwable th3) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th3);
                }
            }
            C39630a.m161401d(arrayList);
        }
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145696b.observers().length > 0;
    }

    /* renamed from: x7 */
    public Throwable m162366x7() {
        Object latest = this.f145696b.getLatest();
        if (NotificationLite.m161593g(latest)) {
            return NotificationLite.m161590d(latest);
        }
        return null;
    }

    /* renamed from: y7 */
    public T m162367y7() {
        Object obj = this.f145697c;
        if (NotificationLite.m161593g(this.f145696b.getLatest()) || !NotificationLite.m161594h(obj)) {
            return null;
        }
        return (T) NotificationLite.m161591e(obj);
    }

    /* renamed from: z7 */
    public boolean m162368z7() {
        Object latest = this.f145696b.getLatest();
        return (latest == null || NotificationLite.m161593g(latest)) ? false : true;
    }

    public C39940a(C39625e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager) {
        super(aVar);
        this.f145696b = subjectSubscriptionManager;
    }

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        this.f145697c = NotificationLite.m161596j(t11);
    }
}
