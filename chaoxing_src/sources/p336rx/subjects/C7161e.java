package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import g90.C5931d;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.C6842e;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.internal.operators.NotificationLite;
import p336rx.subjects.SubjectSubscriptionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subjects.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7161e<T> extends AbstractC7160d<T, T> {

    /* renamed from: b */
    public final SubjectSubscriptionManager<T> f22481b;

    /* renamed from: c */
    public final AbstractC6889h.a f22482c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$a */
    public static class a implements InterfaceC6863b<SubjectSubscriptionManager.C7156c<T>> {

        /* renamed from: a */
        public final /* synthetic */ SubjectSubscriptionManager f22483a;

        public a(SubjectSubscriptionManager subjectSubscriptionManager) {
            this.f22483a = subjectSubscriptionManager;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23945f((SubjectSubscriptionManager.C7156c) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23945f(SubjectSubscriptionManager.C7156c<T> c7156c) throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            c7156c.m23906b(this.f22483a.getLatest());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$b */
    public class b implements InterfaceC6862a {
        public b() {
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7161e.this.m23942x7();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$c */
    public class c implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ Throwable f22485a;

        public c(Throwable th) {
            this.f22485a = th;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7161e.this.m23943y7(this.f22485a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.e$d */
    public class d implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ Object f22487a;

        public d(Object obj) {
            this.f22487a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7161e.this.m23944z7(this.f22487a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: w7 */
    public static <T> C7161e<T> m23938w7(C5931d c5931d) {
        SubjectSubscriptionManager subjectSubscriptionManager = new SubjectSubscriptionManager();
        a aVar = new a(subjectSubscriptionManager);
        subjectSubscriptionManager.onAdded = aVar;
        subjectSubscriptionManager.onTerminated = aVar;
        return new C7161e<>(subjectSubscriptionManager, subjectSubscriptionManager, c5931d);
    }

    /* renamed from: A7 */
    public void m23939A7(long j9) {
        this.f22482c.schedule(new b(), j9, TimeUnit.MILLISECONDS);
    }

    /* renamed from: B7 */
    public void m23940B7(Throwable th, long j9) {
        this.f22482c.schedule(new c(th), j9, TimeUnit.MILLISECONDS);
    }

    /* renamed from: C7 */
    public void m23941C7(T t9, long j9) {
        this.f22482c.schedule(new d(t9), j9, TimeUnit.MILLISECONDS);
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        m23939A7(0L);
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        m23940B7(th, 0L);
    }

    @Override // p336rx.InterfaceC6848f
    public void onNext(T t9) {
        m23941C7(t9, 0L);
    }

    @Override // p336rx.subjects.AbstractC7160d
    /* renamed from: u7 */
    public boolean mo23122u7() {
        return this.f22481b.observers().length > 0;
    }

    /* renamed from: x7 */
    public void m23942x7() {
        SubjectSubscriptionManager<T> subjectSubscriptionManager = this.f22481b;
        if (subjectSubscriptionManager.active) {
            for (SubjectSubscriptionManager.C7156c<T> c7156c : subjectSubscriptionManager.terminate(NotificationLite.m23142b())) {
                c7156c.onCompleted();
            }
        }
    }

    /* renamed from: y7 */
    public void m23943y7(Throwable th) {
        SubjectSubscriptionManager<T> subjectSubscriptionManager = this.f22481b;
        if (subjectSubscriptionManager.active) {
            for (SubjectSubscriptionManager.C7156c<T> c7156c : subjectSubscriptionManager.terminate(NotificationLite.m23143c(th))) {
                c7156c.onError(th);
            }
        }
    }

    /* renamed from: z7 */
    public void m23944z7(T t9) {
        for (SubjectSubscriptionManager.C7156c<T> c7156c : this.f22481b.observers()) {
            c7156c.onNext(t9);
        }
    }

    public C7161e(C6842e.a<T> aVar, SubjectSubscriptionManager<T> subjectSubscriptionManager, C5931d c5931d) {
        super(aVar);
        this.f22481b = subjectSubscriptionManager;
        this.f22482c = c5931d.mo19979a();
    }
}
