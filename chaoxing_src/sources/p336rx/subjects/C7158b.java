package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6863b;
import p336rx.internal.operators.NotificationLite;
import p336rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7158b<T> extends AbstractC7160d<T, T> {

    /* renamed from: c */
    public static final Object[] f22475c = new Object[0];

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f22476b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.b$a */
    public static class a implements InterfaceC6863b<SubjectSubscriptionManager.C7156c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f22477a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f22477a = subjectSubscriptionManager;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23935f((SubjectSubscriptionManager.C7156c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23935f(SubjectSubscriptionManager.C7156c<T> c7156c) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            c7156c.m23906b(this.f22477a.getLatest());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C7158b<T> m23924w7() {
        return m23926y7(null, false);
    }

    /* renamed from: x7 */
    public static <T> C7158b<T> m23925x7(T t9) {
        return m23926y7(t9, true);
    }

    /* renamed from: y7 */
    public static <T> C7158b<T> m23926y7(T t9, boolean z9) {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        if (z9) {
            subjectSubscriptionManager.setLatest(NotificationLite.m23150j(t9));
        }
        a aVar = new a(subjectSubscriptionManager);
        subjectSubscriptionManager.onAdded = aVar;
        subjectSubscriptionManager.onTerminated = aVar;
        return new C7158b<>(subjectSubscriptionManager, subjectSubscriptionManager);
    }

    /* renamed from: A7 */
    public T m23927A7() {
        Object latest = this.f22476b.getLatest();
        if (NotificationLite.m23148h(latest)) {
            return (T) NotificationLite.m23145e(latest);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: B7 */
    public Object[] m23928B7() {
        Object[] objArr = f22475c;
        Object[] objArrM23929C7 = m23929C7(objArr);
        return objArrM23929C7 == objArr ? new Object[0] : objArrM23929C7;
    }

    /* renamed from: C7 */
    public T[] m23929C7(T[] tArr) {
        Object latest = this.f22476b.getLatest();
        if (!NotificationLite.m23148h(latest)) {
            if (tArr.length > 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
        }
        tArr[0] = NotificationLite.m23145e(latest);
        if (tArr.length > 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    /* renamed from: D7 */
    public boolean m23930D7() {
        return NotificationLite.m23146f(this.f22476b.getLatest());
    }

    /* renamed from: E7 */
    public boolean m23931E7() {
        return NotificationLite.m23147g(this.f22476b.getLatest());
    }

    /* renamed from: F7 */
    public boolean m23932F7() {
        return NotificationLite.m23148h(this.f22476b.getLatest());
    }

    /* renamed from: G7 */
    public int m23933G7() {
        return this.f22476b.observers().length;
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f22476b.getLatest() == null || this.f22476b.active) {
            Object objM23142b = NotificationLite.m23142b();
            for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22476b.terminate(objM23142b)) {
                c7156c.m23908d(objM23142b);
            }
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        if (this.f22476b.getLatest() == null || this.f22476b.active) {
            Object objM23143c = NotificationLite.m23143c(th);
            ArrayList arrayList = null;
            for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22476b.terminate(objM23143c)) {
                try {
                    c7156c.m23908d(objM23143c);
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

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        if (this.f22476b.getLatest() == null || this.f22476b.active) {
            Object objM23150j = NotificationLite.m23150j(t9);
            for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22476b.next(objM23150j)) {
                c7156c.m23908d(objM23150j);
            }
        }
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22476b.observers().length > 0;
    }

    /* renamed from: z7 */
    public Throwable m23934z7() {
        Object latest = this.f22476b.getLatest();
        if (NotificationLite.m23147g(latest)) {
            return NotificationLite.m23144d(latest);
        }
        return null;
    }

    public C7158b(C6842e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager) {
        super(aVar);
        this.f22476b = subjectSubscriptionManager;
    }
}
