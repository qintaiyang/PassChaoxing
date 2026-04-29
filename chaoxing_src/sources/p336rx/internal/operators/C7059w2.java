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
import p336rx.subjects.UnicastSubject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.w2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7059w2<T, U> implements C6842e.b<C6842e<T>, T> {

    /* renamed from: b */
    public static final Object f21958b = new Object();

    /* renamed from: a */
    public final C6842e<U> f21959a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w2$a */
    public static final class a<T, U> extends AbstractC7140l<U> {

        /* renamed from: f */
        public final b<T> f21960f;

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f21960f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21960f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) throws Throwable {
            this.f21960f.m23559V();
        }

        public a(b<T> bVar) {
            this.f21960f = bVar;
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.w2$b */
    public static final class b<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f21961f;

        /* renamed from: g */
        public final Object f21962g = new Object();

        /* renamed from: h */
        public InterfaceC6848f<T> f21963h;

        /* renamed from: i */
        public C6842e<T> f21964i;

        /* renamed from: j */
        public boolean f21965j;

        /* renamed from: k */
        public List<Object> f21966k;

        /* renamed from: J */
        public void m23553J() {
            InterfaceC6848f<T> interfaceC6848f = this.f21963h;
            this.f21963h = null;
            this.f21964i = null;
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            this.f21961f.onCompleted();
            unsubscribe();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: Q */
        public void m23555Q(List<Object> list) {
            if (list == null) {
                return;
            }
            for (Object obj : list) {
                if (obj == C7059w2.f21958b) {
                    m23558U();
                } else if (NotificationLite.m23147g(obj)) {
                    m23557T(NotificationLite.m23144d(obj));
                    return;
                } else {
                    if (NotificationLite.m23146f(obj)) {
                        m23553J();
                        return;
                    }
                    m23556S(obj);
                }
            }
        }

        /* renamed from: S */
        public void m23556S(T t9) {
            InterfaceC6848f<T> interfaceC6848f = this.f21963h;
            if (interfaceC6848f != null) {
                interfaceC6848f.onNext(t9);
            }
        }

        /* renamed from: T */
        public void m23557T(Throwable th) {
            InterfaceC6848f<T> interfaceC6848f = this.f21963h;
            this.f21963h = null;
            this.f21964i = null;
            if (interfaceC6848f != null) {
                interfaceC6848f.onError(th);
            }
            this.f21961f.onError(th);
            unsubscribe();
        }

        /* renamed from: U */
        public void m23558U() {
            InterfaceC6848f<T> interfaceC6848f = this.f21963h;
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            m23554K();
            this.f21961f.onNext(this.f21964i);
        }

        /* renamed from: V */
        public void m23559V() throws Throwable {
            synchronized (this.f21962g) {
                try {
                    if (this.f21965j) {
                        if (this.f21966k == null) {
                            this.f21966k = new ArrayList();
                        }
                        this.f21966k.add(C7059w2.f21958b);
                        return;
                    }
                    List<Object> list = this.f21966k;
                    this.f21966k = null;
                    boolean z9 = true;
                    this.f21965j = true;
                    boolean z10 = true;
                    while (true) {
                        try {
                            m23555Q(list);
                            if (z10) {
                                m23558U();
                                z10 = false;
                            }
                            try {
                                synchronized (this.f21962g) {
                                    try {
                                        List<Object> list2 = this.f21966k;
                                        this.f21966k = null;
                                        if (list2 == null) {
                                            this.f21965j = false;
                                            return;
                                        } else {
                                            if (this.f21961f.isUnsubscribed()) {
                                                synchronized (this.f21962g) {
                                                    this.f21965j = false;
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
                                                synchronized (this.f21962g) {
                                                    this.f21965j = false;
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
            synchronized (this.f21962g) {
                try {
                    if (this.f21965j) {
                        if (this.f21966k == null) {
                            this.f21966k = new ArrayList();
                        }
                        this.f21966k.add(NotificationLite.m23142b());
                        return;
                    }
                    List<Object> list = this.f21966k;
                    this.f21966k = null;
                    this.f21965j = true;
                    try {
                        m23555Q(list);
                        m23553J();
                    } catch (Throwable th) {
                        m23557T(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this.f21962g) {
                try {
                    if (this.f21965j) {
                        this.f21966k = Collections.singletonList(NotificationLite.m23143c(th));
                        return;
                    }
                    this.f21966k = null;
                    this.f21965j = true;
                    m23557T(th);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            synchronized (this.f21962g) {
                try {
                    if (this.f21965j) {
                        if (this.f21966k == null) {
                            this.f21966k = new ArrayList();
                        }
                        this.f21966k.add(t9);
                        return;
                    }
                    List<Object> list = this.f21966k;
                    this.f21966k = null;
                    boolean z9 = true;
                    this.f21965j = true;
                    boolean z10 = true;
                    while (true) {
                        try {
                            m23555Q(list);
                            if (z10) {
                                m23556S(t9);
                                z10 = false;
                            }
                            try {
                                synchronized (this.f21962g) {
                                    try {
                                        List<Object> list2 = this.f21966k;
                                        this.f21966k = null;
                                        if (list2 == null) {
                                            this.f21965j = false;
                                            return;
                                        } else {
                                            if (this.f21961f.isUnsubscribed()) {
                                                synchronized (this.f21962g) {
                                                    this.f21965j = false;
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
                                                synchronized (this.f21962g) {
                                                    this.f21965j = false;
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

        public b(AbstractC7140l<? super C6842e<T>> abstractC7140l) {
            this.f21961f = new C5820g(abstractC7140l);
        }

        /* renamed from: K */
        public void m23554K() {
            UnicastSubject unicastSubjectM23913w7 = UnicastSubject.m23913w7();
            this.f21963h = unicastSubjectM23913w7;
            this.f21964i = unicastSubjectM23913w7;
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7059w2(C6842e<U> c6842e) {
        this.f21959a = c6842e;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23552f = m23552f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23552f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23552f(AbstractC7140l<? super C6842e<T>> abstractC7140l) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(abstractC7140l);
        a aVar = new a(bVar);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.m23799l(aVar);
        bVar.m23559V();
        this.f21959a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
