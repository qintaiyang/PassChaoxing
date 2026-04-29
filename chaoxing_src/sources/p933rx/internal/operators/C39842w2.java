package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.subjects.UnicastSubject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39842w2<T, U> implements C39625e.b<C39625e<T>, T> {

    /* renamed from: b */
    public static final Object f145182b = new Object();

    /* renamed from: a */
    public final C39625e<U> f145183a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w2$a */
    public static final class a<T, U> extends AbstractC39923l<U> {

        /* renamed from: f */
        public final b<T> f145184f;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145184f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145184f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) throws Throwable {
            this.f145184f.m162005V();
        }

        public a(b<T> bVar) {
            this.f145184f = bVar;
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w2$b */
    public static final class b<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f145185f;

        /* renamed from: g */
        public final Object f145186g = new Object();

        /* renamed from: h */
        public InterfaceC39631f<T> f145187h;

        /* renamed from: i */
        public C39625e<T> f145188i;

        /* renamed from: j */
        public boolean f145189j;

        /* renamed from: k */
        public List<Object> f145190k;

        /* renamed from: J */
        public void m161999J() {
            InterfaceC39631f<T> interfaceC39631f = this.f145187h;
            this.f145187h = null;
            this.f145188i = null;
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            this.f145185f.onCompleted();
            unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Q */
        public void m162001Q(List<Object> list) {
            if (list == null) {
                return;
            }
            for (Object obj : list) {
                if (obj == C39842w2.f145182b) {
                    m162004U();
                } else if (NotificationLite.m161593g(obj)) {
                    m162003T(NotificationLite.m161590d(obj));
                    return;
                } else {
                    if (NotificationLite.m161592f(obj)) {
                        m161999J();
                        return;
                    }
                    m162002S(obj);
                }
            }
        }

        /* renamed from: S */
        public void m162002S(T t11) {
            InterfaceC39631f<T> interfaceC39631f = this.f145187h;
            if (interfaceC39631f != null) {
                interfaceC39631f.onNext(t11);
            }
        }

        /* renamed from: T */
        public void m162003T(Throwable th2) {
            InterfaceC39631f<T> interfaceC39631f = this.f145187h;
            this.f145187h = null;
            this.f145188i = null;
            if (interfaceC39631f != null) {
                interfaceC39631f.onError(th2);
            }
            this.f145185f.onError(th2);
            unsubscribe();
        }

        /* renamed from: U */
        public void m162004U() {
            InterfaceC39631f<T> interfaceC39631f = this.f145187h;
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            m162000K();
            this.f145185f.onNext(this.f145188i);
        }

        /* renamed from: V */
        public void m162005V() throws Throwable {
            synchronized (this.f145186g) {
                try {
                    if (this.f145189j) {
                        if (this.f145190k == null) {
                            this.f145190k = new ArrayList();
                        }
                        this.f145190k.add(C39842w2.f145182b);
                        return;
                    }
                    List<Object> list = this.f145190k;
                    this.f145190k = null;
                    boolean z11 = true;
                    this.f145189j = true;
                    boolean z12 = true;
                    while (true) {
                        try {
                            m162001Q(list);
                            if (z12) {
                                m162004U();
                                z12 = false;
                            }
                            try {
                                synchronized (this.f145186g) {
                                    try {
                                        List<Object> list2 = this.f145190k;
                                        this.f145190k = null;
                                        if (list2 == null) {
                                            this.f145189j = false;
                                            return;
                                        } else {
                                            if (this.f145185f.isUnsubscribed()) {
                                                synchronized (this.f145186g) {
                                                    this.f145189j = false;
                                                }
                                                return;
                                            }
                                            list = list2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z11 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (!z11) {
                                                synchronized (this.f145186g) {
                                                    this.f145189j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z11 = false;
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            synchronized (this.f145186g) {
                try {
                    if (this.f145189j) {
                        if (this.f145190k == null) {
                            this.f145190k = new ArrayList();
                        }
                        this.f145190k.add(NotificationLite.m161588b());
                        return;
                    }
                    List<Object> list = this.f145190k;
                    this.f145190k = null;
                    this.f145189j = true;
                    try {
                        m162001Q(list);
                        m161999J();
                    } catch (Throwable th2) {
                        m162003T(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this.f145186g) {
                try {
                    if (this.f145189j) {
                        this.f145190k = Collections.singletonList(NotificationLite.m161589c(th2));
                        return;
                    }
                    this.f145190k = null;
                    this.f145189j = true;
                    m162003T(th2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            synchronized (this.f145186g) {
                try {
                    if (this.f145189j) {
                        if (this.f145190k == null) {
                            this.f145190k = new ArrayList();
                        }
                        this.f145190k.add(t11);
                        return;
                    }
                    List<Object> list = this.f145190k;
                    this.f145190k = null;
                    boolean z11 = true;
                    this.f145189j = true;
                    boolean z12 = true;
                    while (true) {
                        try {
                            m162001Q(list);
                            if (z12) {
                                m162002S(t11);
                                z12 = false;
                            }
                            try {
                                synchronized (this.f145186g) {
                                    try {
                                        List<Object> list2 = this.f145190k;
                                        this.f145190k = null;
                                        if (list2 == null) {
                                            this.f145189j = false;
                                            return;
                                        } else {
                                            if (this.f145185f.isUnsubscribed()) {
                                                synchronized (this.f145186g) {
                                                    this.f145189j = false;
                                                }
                                                return;
                                            }
                                            list = list2;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z11 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (!z11) {
                                                synchronized (this.f145186g) {
                                                    this.f145189j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            z11 = false;
                        }
                    }
                } finally {
                }
            }
        }

        public b(AbstractC39923l<? super C39625e<T>> abstractC39923l) {
            this.f145185f = new C32791g(abstractC39923l);
        }

        /* renamed from: K */
        public void m162000K() {
            UnicastSubject unicastSubjectM162359w7 = UnicastSubject.m162359w7();
            this.f145187h = unicastSubjectM162359w7;
            this.f145188i = unicastSubjectM162359w7;
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39842w2(C39625e<U> c39625e) {
        this.f145183a = c39625e;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161998f = m161998f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161998f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161998f(AbstractC39923l<? super C39625e<T>> abstractC39923l) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l);
        a aVar = new a(bVar);
        abstractC39923l.m162245l(bVar);
        abstractC39923l.m162245l(aVar);
        bVar.m162005V();
        this.f145183a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
