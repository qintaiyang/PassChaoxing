package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.subjects.UnicastSubject;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.x2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7064x2<T, U> implements C6842e.b<C6842e<T>, T> {

    /* renamed from: b */
    public static final Object f22004b = new Object();

    /* renamed from: a */
    public final InterfaceCallableC6875n<? extends C6842e<? extends U>> f22005a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x2$a */
    public static final class a<T, U> extends AbstractC7140l<U> {

        /* renamed from: f */
        public final b<T, U> f22006f;

        /* renamed from: g */
        public boolean f22007g;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f22007g) {
                return;
            }
            this.f22007g = true;
            this.f22006f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22006f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) throws Throwable {
            if (this.f22007g) {
                return;
            }
            this.f22007g = true;
            this.f22006f.m23578V();
        }

        public a(b<T, U> bVar) {
            this.f22006f = bVar;
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.x2$b */
    public static final class b<T, U> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f22008f;

        /* renamed from: g */
        public final Object f22009g = new Object();

        /* renamed from: h */
        public InterfaceC6848f<T> f22010h;

        /* renamed from: i */
        public C6842e<T> f22011i;

        /* renamed from: j */
        public boolean f22012j;

        /* renamed from: k */
        public List<Object> f22013k;

        /* renamed from: l */
        public final C7166d f22014l;

        /* renamed from: m */
        public final InterfaceCallableC6875n<? extends C6842e<? extends U>> f22015m;

        /* renamed from: J */
        public void m23572J() {
            InterfaceC6848f<T> interfaceC6848f = this.f22010h;
            this.f22010h = null;
            this.f22011i = null;
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            this.f22008f.onCompleted();
            unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Q */
        public void m23574Q(List<Object> list) {
            if (list == null) {
                return;
            }
            for (Object obj : list) {
                if (obj == C7064x2.f22004b) {
                    m23577U();
                } else if (NotificationLite.m23147g(obj)) {
                    m23576T(NotificationLite.m23144d(obj));
                    return;
                } else {
                    if (NotificationLite.m23146f(obj)) {
                        m23572J();
                        return;
                    }
                    m23575S(obj);
                }
            }
        }

        /* renamed from: S */
        public void m23575S(T t9) {
            InterfaceC6848f<T> interfaceC6848f = this.f22010h;
            if (interfaceC6848f != null) {
                interfaceC6848f.onNext(t9);
            }
        }

        /* renamed from: T */
        public void m23576T(Throwable th) {
            InterfaceC6848f<T> interfaceC6848f = this.f22010h;
            this.f22010h = null;
            this.f22011i = null;
            if (interfaceC6848f != null) {
                interfaceC6848f.onError(th);
            }
            this.f22008f.onError(th);
            unsubscribe();
        }

        /* renamed from: U */
        public void m23577U() {
            InterfaceC6848f<T> interfaceC6848f = this.f22010h;
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            m23573K();
            this.f22008f.onNext(this.f22011i);
        }

        /* renamed from: V */
        public void m23578V() throws Throwable {
            synchronized (this.f22009g) {
                try {
                    if (this.f22012j) {
                        if (this.f22013k == null) {
                            this.f22013k = new ArrayList();
                        }
                        this.f22013k.add(C7064x2.f22004b);
                        return;
                    }
                    List<Object> list = this.f22013k;
                    this.f22013k = null;
                    boolean z9 = true;
                    this.f22012j = true;
                    boolean z10 = true;
                    while (true) {
                        try {
                            m23574Q(list);
                            if (z10) {
                                m23577U();
                                z10 = false;
                            }
                            try {
                                synchronized (this.f22009g) {
                                    try {
                                        List<Object> list2 = this.f22013k;
                                        this.f22013k = null;
                                        if (list2 == null) {
                                            this.f22012j = false;
                                            return;
                                        } else {
                                            if (this.f22008f.isUnsubscribed()) {
                                                synchronized (this.f22009g) {
                                                    this.f22012j = false;
                                                }
                                                return;
                                            }
                                            list = list2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        z9 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (!z9) {
                                                synchronized (this.f22009g) {
                                                    this.f22012j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            z9 = false;
                        }
                    }
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            synchronized (this.f22009g) {
                try {
                    if (this.f22012j) {
                        if (this.f22013k == null) {
                            this.f22013k = new ArrayList();
                        }
                        this.f22013k.add(NotificationLite.m23142b());
                        return;
                    }
                    List<Object> list = this.f22013k;
                    this.f22013k = null;
                    this.f22012j = true;
                    try {
                        m23574Q(list);
                        m23572J();
                    } catch (Throwable th) {
                        m23576T(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this.f22009g) {
                try {
                    if (this.f22012j) {
                        this.f22013k = Collections.singletonList(NotificationLite.m23143c(th));
                        return;
                    }
                    this.f22013k = null;
                    this.f22012j = true;
                    m23576T(th);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            synchronized (this.f22009g) {
                try {
                    if (this.f22012j) {
                        if (this.f22013k == null) {
                            this.f22013k = new ArrayList();
                        }
                        this.f22013k.add(t9);
                        return;
                    }
                    List<Object> list = this.f22013k;
                    this.f22013k = null;
                    boolean z9 = true;
                    this.f22012j = true;
                    boolean z10 = true;
                    while (true) {
                        try {
                            m23574Q(list);
                            if (z10) {
                                m23575S(t9);
                                z10 = false;
                            }
                            try {
                                synchronized (this.f22009g) {
                                    try {
                                        List<Object> list2 = this.f22013k;
                                        this.f22013k = null;
                                        if (list2 == null) {
                                            this.f22012j = false;
                                            return;
                                        } else {
                                            if (this.f22008f.isUnsubscribed()) {
                                                synchronized (this.f22009g) {
                                                    this.f22012j = false;
                                                }
                                                return;
                                            }
                                            list = list2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        z9 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (!z9) {
                                                synchronized (this.f22009g) {
                                                    this.f22012j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            z9 = false;
                        }
                    }
                } finally {
                }
            }
        }

        public b(AbstractC7140l<? super C6842e<T>> abstractC7140l, InterfaceCallableC6875n<? extends C6842e<? extends U>> interfaceCallableC6875n) {
            this.f22008f = new C5820g(abstractC7140l);
            C7166d c7166d = new C7166d();
            this.f22014l = c7166d;
            this.f22015m = interfaceCallableC6875n;
            m23799l(c7166d);
        }

        /* renamed from: K */
        public void m23573K() {
            UnicastSubject unicastSubjectM23913w7 = UnicastSubject.m23913w7();
            this.f22010h = unicastSubjectM23913w7;
            this.f22011i = unicastSubjectM23913w7;
            try {
                C6842e<? extends U> c6842eCall = this.f22015m.call();
                a aVar = new a(this);
                this.f22014l.m23963b(aVar);
                c6842eCall.m22711H6(aVar);
            } catch (Throwable th) {
                this.f22008f.onError(th);
                unsubscribe();
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7064x2(InterfaceCallableC6875n<? extends C6842e<? extends U>> interfaceCallableC6875n) {
        this.f22005a = interfaceCallableC6875n;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23571f = m23571f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23571f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23571f(AbstractC7140l<? super C6842e<T>> abstractC7140l) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l, this.f22005a);
        abstractC7140l.m23799l(bVar);
        bVar.m23578V();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
