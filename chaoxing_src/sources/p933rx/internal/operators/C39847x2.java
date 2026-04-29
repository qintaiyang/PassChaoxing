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
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.subjects.UnicastSubject;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39847x2<T, U> implements C39625e.b<C39625e<T>, T> {

    /* renamed from: b */
    public static final Object f145228b = new Object();

    /* renamed from: a */
    public final InterfaceCallableC39658n<? extends C39625e<? extends U>> f145229a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x2$a */
    public static final class a<T, U> extends AbstractC39923l<U> {

        /* renamed from: f */
        public final b<T, U> f145230f;

        /* renamed from: g */
        public boolean f145231g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145231g) {
                return;
            }
            this.f145231g = true;
            this.f145230f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145230f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) throws Throwable {
            if (this.f145231g) {
                return;
            }
            this.f145231g = true;
            this.f145230f.m162024V();
        }

        public a(b<T, U> bVar) {
            this.f145230f = bVar;
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x2$b */
    public static final class b<T, U> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f145232f;

        /* renamed from: g */
        public final Object f145233g = new Object();

        /* renamed from: h */
        public InterfaceC39631f<T> f145234h;

        /* renamed from: i */
        public C39625e<T> f145235i;

        /* renamed from: j */
        public boolean f145236j;

        /* renamed from: k */
        public List<Object> f145237k;

        /* renamed from: l */
        public final C39949d f145238l;

        /* renamed from: m */
        public final InterfaceCallableC39658n<? extends C39625e<? extends U>> f145239m;

        /* renamed from: J */
        public void m162018J() {
            InterfaceC39631f<T> interfaceC39631f = this.f145234h;
            this.f145234h = null;
            this.f145235i = null;
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            this.f145232f.onCompleted();
            unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Q */
        public void m162020Q(List<Object> list) {
            if (list == null) {
                return;
            }
            for (Object obj : list) {
                if (obj == C39847x2.f145228b) {
                    m162023U();
                } else if (NotificationLite.m161593g(obj)) {
                    m162022T(NotificationLite.m161590d(obj));
                    return;
                } else {
                    if (NotificationLite.m161592f(obj)) {
                        m162018J();
                        return;
                    }
                    m162021S(obj);
                }
            }
        }

        /* renamed from: S */
        public void m162021S(T t11) {
            InterfaceC39631f<T> interfaceC39631f = this.f145234h;
            if (interfaceC39631f != null) {
                interfaceC39631f.onNext(t11);
            }
        }

        /* renamed from: T */
        public void m162022T(Throwable th2) {
            InterfaceC39631f<T> interfaceC39631f = this.f145234h;
            this.f145234h = null;
            this.f145235i = null;
            if (interfaceC39631f != null) {
                interfaceC39631f.onError(th2);
            }
            this.f145232f.onError(th2);
            unsubscribe();
        }

        /* renamed from: U */
        public void m162023U() {
            InterfaceC39631f<T> interfaceC39631f = this.f145234h;
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            m162019K();
            this.f145232f.onNext(this.f145235i);
        }

        /* renamed from: V */
        public void m162024V() throws Throwable {
            synchronized (this.f145233g) {
                try {
                    if (this.f145236j) {
                        if (this.f145237k == null) {
                            this.f145237k = new ArrayList();
                        }
                        this.f145237k.add(C39847x2.f145228b);
                        return;
                    }
                    List<Object> list = this.f145237k;
                    this.f145237k = null;
                    boolean z11 = true;
                    this.f145236j = true;
                    boolean z12 = true;
                    while (true) {
                        try {
                            m162020Q(list);
                            if (z12) {
                                m162023U();
                                z12 = false;
                            }
                            try {
                                synchronized (this.f145233g) {
                                    try {
                                        List<Object> list2 = this.f145237k;
                                        this.f145237k = null;
                                        if (list2 == null) {
                                            this.f145236j = false;
                                            return;
                                        } else {
                                            if (this.f145232f.isUnsubscribed()) {
                                                synchronized (this.f145233g) {
                                                    this.f145236j = false;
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
                                                synchronized (this.f145233g) {
                                                    this.f145236j = false;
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
            synchronized (this.f145233g) {
                try {
                    if (this.f145236j) {
                        if (this.f145237k == null) {
                            this.f145237k = new ArrayList();
                        }
                        this.f145237k.add(NotificationLite.m161588b());
                        return;
                    }
                    List<Object> list = this.f145237k;
                    this.f145237k = null;
                    this.f145236j = true;
                    try {
                        m162020Q(list);
                        m162018J();
                    } catch (Throwable th2) {
                        m162022T(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this.f145233g) {
                try {
                    if (this.f145236j) {
                        this.f145237k = Collections.singletonList(NotificationLite.m161589c(th2));
                        return;
                    }
                    this.f145237k = null;
                    this.f145236j = true;
                    m162022T(th2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            synchronized (this.f145233g) {
                try {
                    if (this.f145236j) {
                        if (this.f145237k == null) {
                            this.f145237k = new ArrayList();
                        }
                        this.f145237k.add(t11);
                        return;
                    }
                    List<Object> list = this.f145237k;
                    this.f145237k = null;
                    boolean z11 = true;
                    this.f145236j = true;
                    boolean z12 = true;
                    while (true) {
                        try {
                            m162020Q(list);
                            if (z12) {
                                m162021S(t11);
                                z12 = false;
                            }
                            try {
                                synchronized (this.f145233g) {
                                    try {
                                        List<Object> list2 = this.f145237k;
                                        this.f145237k = null;
                                        if (list2 == null) {
                                            this.f145236j = false;
                                            return;
                                        } else {
                                            if (this.f145232f.isUnsubscribed()) {
                                                synchronized (this.f145233g) {
                                                    this.f145236j = false;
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
                                                synchronized (this.f145233g) {
                                                    this.f145236j = false;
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

        public b(AbstractC39923l<? super C39625e<T>> abstractC39923l, InterfaceCallableC39658n<? extends C39625e<? extends U>> interfaceCallableC39658n) {
            this.f145232f = new C32791g(abstractC39923l);
            C39949d c39949d = new C39949d();
            this.f145238l = c39949d;
            this.f145239m = interfaceCallableC39658n;
            m162245l(c39949d);
        }

        /* renamed from: K */
        public void m162019K() {
            UnicastSubject unicastSubjectM162359w7 = UnicastSubject.m162359w7();
            this.f145234h = unicastSubjectM162359w7;
            this.f145235i = unicastSubjectM162359w7;
            try {
                C39625e<? extends U> c39625eCall = this.f145239m.call();
                a aVar = new a(this);
                this.f145238l.m162409b(aVar);
                c39625eCall.m161157H6(aVar);
            } catch (Throwable th2) {
                this.f145232f.onError(th2);
                unsubscribe();
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39847x2(InterfaceCallableC39658n<? extends C39625e<? extends U>> interfaceCallableC39658n) {
        this.f145229a = interfaceCallableC39658n;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162017f = m162017f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162017f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162017f(AbstractC39923l<? super C39625e<T>> abstractC39923l) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC39923l, this.f145229a);
        abstractC39923l.m162245l(bVar);
        bVar.m162024V();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
