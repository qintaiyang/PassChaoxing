package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6863b;
import p336rx.internal.operators.NotificationLite;
import p336rx.internal.producers.SingleProducer;
import p336rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7157a<T> extends AbstractC7160d<T, T> {

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f22472b;

    /* renamed from: c */
    public volatile Object f22473c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.a$a */
    public static class a implements InterfaceC6863b<SubjectSubscriptionManager.C7156c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f22474a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f22474a = subjectSubscriptionManager;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23923f((SubjectSubscriptionManager.C7156c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23923f(SubjectSubscriptionManager.C7156c<T> c7156c) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object latest = this.f22474a.getLatest();
            if (latest != null && !NotificationLite.m23146f(latest)) {
                if (NotificationLite.m23147g(latest)) {
                    c7156c.onError(NotificationLite.m23144d(latest));
                } else {
                    c7156c.f22464a.setProducer(new SingleProducer(c7156c.f22464a, NotificationLite.m23145e(latest)));
                }
            } else {
                c7156c.onCompleted();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C7157a<T> m23917w7() {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        subjectSubscriptionManager.onTerminated = new a(subjectSubscriptionManager);
        return new C7157a<>(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    /* renamed from: A7 */
    public boolean m23918A7() {
        return NotificationLite.m23147g(this.f22472b.getLatest());
    }

    /* renamed from: B7 */
    public boolean m23919B7() {
        return !NotificationLite.m23147g(this.f22472b.getLatest()) && NotificationLite.m23148h(this.f22473c);
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f22472b.active) {
            Object objM23142b = this.f22473c;
            if (objM23142b == null) {
                objM23142b = NotificationLite.m23142b();
            }
            for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22472b.terminate(objM23142b)) {
                if (objM23142b == NotificationLite.m23142b()) {
                    c7156c.onCompleted();
                } else {
                    c7156c.f22464a.setProducer(new SingleProducer(c7156c.f22464a, NotificationLite.m23145e(objM23142b)));
                }
            }
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        if (this.f22472b.active) {
            ArrayList arrayList = null;
            for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22472b.terminate(NotificationLite.m23143c(th))) {
                try {
                    c7156c.onError(th);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th2);
                }
            }
            C6847a.m22955d(arrayList);
        }
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22472b.observers().length > 0;
    }

    /* renamed from: x7 */
    public Throwable m23920x7() {
        Object latest = this.f22472b.getLatest();
        if (NotificationLite.m23147g(latest)) {
            return NotificationLite.m23144d(latest);
        }
        return null;
    }

    /* renamed from: y7 */
    public T m23921y7() {
        Object obj = this.f22473c;
        if (NotificationLite.m23147g(this.f22472b.getLatest()) || !NotificationLite.m23148h(obj)) {
            return null;
        }
        return (T) NotificationLite.m23145e(obj);
    }

    /* renamed from: z7 */
    public boolean m23922z7() {
        Object latest = this.f22472b.getLatest();
        return (latest == null || NotificationLite.m23147g(latest)) ? false : true;
    }

    public C7157a(C6842e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager) {
        super(aVar);
        this.f22472b = subjectSubscriptionManager;
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        this.f22473c = NotificationLite.m23150j(t9);
    }
}
