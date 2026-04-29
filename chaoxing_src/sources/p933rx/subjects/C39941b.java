package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39646b;
import p933rx.internal.operators.NotificationLite;
import p933rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39941b<T> extends AbstractC39943d<T, T> {

    /* renamed from: c */
    public static final Object[] f145699c = new Object[0];

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f145700b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.b$a */
    public static class a implements InterfaceC39646b<SubjectSubscriptionManager.C39939c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f145701a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f145701a = subjectSubscriptionManager;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162381f((SubjectSubscriptionManager.C39939c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162381f(SubjectSubscriptionManager.C39939c<T> c39939c) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            c39939c.m162352b(this.f145701a.getLatest());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C39941b<T> m162370w7() {
        return m162372y7(null, false);
    }

    /* renamed from: x7 */
    public static <T> C39941b<T> m162371x7(T t11) {
        return m162372y7(t11, true);
    }

    /* renamed from: y7 */
    public static <T> C39941b<T> m162372y7(T t11, boolean z11) {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        if (z11) {
            subjectSubscriptionManager.setLatest(NotificationLite.m161596j(t11));
        }
        a aVar = new a(subjectSubscriptionManager);
        subjectSubscriptionManager.onAdded = aVar;
        subjectSubscriptionManager.onTerminated = aVar;
        return new C39941b<>(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    /* renamed from: A7 */
    public T m162373A7() {
        Object latest = this.f145700b.getLatest();
        if (NotificationLite.m161594h(latest)) {
            return (T) NotificationLite.m161591e(latest);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B7 */
    public Object[] m162374B7() {
        Object[] objArr = f145699c;
        Object[] objArrM162375C7 = m162375C7(objArr);
        return objArrM162375C7 == objArr ? new Object[0] : objArrM162375C7;
    }

    /* renamed from: C7 */
    public T[] m162375C7(T[] tArr) {
        Object latest = this.f145700b.getLatest();
        if (!NotificationLite.m161594h(latest)) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
        }
        tArr[0] = NotificationLite.m161591e(latest);
        if (tArr.length > 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    /* renamed from: D7 */
    public boolean m162376D7() {
        return NotificationLite.m161592f(this.f145700b.getLatest());
    }

    /* renamed from: E7 */
    public boolean m162377E7() {
        return NotificationLite.m161593g(this.f145700b.getLatest());
    }

    /* renamed from: F7 */
    public boolean m162378F7() {
        return NotificationLite.m161594h(this.f145700b.getLatest());
    }

    /* renamed from: G7 */
    public int m162379G7() {
        return this.f145700b.observers().length;
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f145700b.getLatest() == null || this.f145700b.active) {
            Object objM161588b = NotificationLite.m161588b();
            for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145700b.terminate(objM161588b)) {
                c39939c.m162354d(objM161588b);
            }
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        if (this.f145700b.getLatest() == null || this.f145700b.active) {
            Object objM161589c = NotificationLite.m161589c(th2);
            ArrayList arrayList = null;
            for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145700b.terminate(objM161589c)) {
                try {
                    c39939c.m162354d(objM161589c);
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

    @Override // p933rx.InterfaceC39631f
    public void onNext(T t11) {
        if (this.f145700b.getLatest() == null || this.f145700b.active) {
            Object objM161596j = NotificationLite.m161596j(t11);
            for (SubjectSubscriptionManager.C39939c<T> c39939c : this.f145700b.next(objM161596j)) {
                c39939c.m162354d(objM161596j);
            }
        }
    }

    @Override // p933rx.subjects.AbstractC39943d
    /* renamed from: u7 */
    public boolean mo161568u7() {
        return this.f145700b.observers().length > 0;
    }

    /* renamed from: z7 */
    public Throwable m162380z7() {
        Object latest = this.f145700b.getLatest();
        if (NotificationLite.m161593g(latest)) {
            return NotificationLite.m161590d(latest);
        }
        return null;
    }

    public C39941b(C39625e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager) {
        super(aVar);
        this.f145700b = subjectSubscriptionManager;
    }
}
