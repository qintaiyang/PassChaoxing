package p336rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.functions.Actions;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.internal.operators.NotificationLite;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class SubjectSubscriptionManager<T> extends AtomicReference<C7155b<T>> implements C6842e.a<T> {
    private static final long serialVersionUID = 6035251036011671568L;
    boolean active;
    volatile Object latest;
    InterfaceC6863b<C7156c<T>> onAdded;
    InterfaceC6863b<C7156c<T>> onStart;
    InterfaceC6863b<C7156c<T>> onTerminated;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.SubjectSubscriptionManager$a */
    public class C7154a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ C7156c f22457a;

        public C7154a(C7156c c7156c) {
            this.f22457a = c7156c;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SubjectSubscriptionManager.this.remove(this.f22457a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.SubjectSubscriptionManager$b */
    public static final class C7155b<T> {

        /* renamed from: c */
        public static final C7156c[] f22459c;

        /* renamed from: d */
        public static final C7155b f22460d;

        /* renamed from: e */
        public static final C7155b f22461e;

        /* renamed from: a */
        public final boolean f22462a;

        /* renamed from: b */
        public final C7156c[] f22463b;

        static {
            C7156c[] c7156cArr = new C7156c[0];
            f22459c = c7156cArr;
            f22460d = new C7155b(true, c7156cArr);
            f22461e = new C7155b(false, c7156cArr);
        }

        /* renamed from: a */
        public C7155b m23903a(C7156c c7156c) {
            C7156c[] c7156cArr = this.f22463b;
            int length = c7156cArr.length;
            C7156c[] c7156cArr2 = new C7156c[length + 1];
            System.arraycopy(c7156cArr, 0, c7156cArr2, 0, length);
            c7156cArr2[length] = c7156c;
            return new C7155b(this.f22462a, c7156cArr2);
        }

        /* renamed from: b */
        public C7155b m23904b(C7156c c7156c) {
            C7156c[] c7156cArr = this.f22463b;
            int length = c7156cArr.length;
            if (length == 1 && c7156cArr[0] == c7156c) {
                return f22461e;
            }
            if (length != 0) {
                int i9 = length - 1;
                C7156c[] c7156cArr2 = new C7156c[i9];
                int i10 = 0;
                for (C7156c c7156c2 : c7156cArr) {
                    if (c7156c2 != c7156c) {
                        if (i10 != i9) {
                            c7156cArr2[i10] = c7156c2;
                            i10++;
                        }
                    }
                }
                if (i10 == 0) {
                    return f22461e;
                }
                if (i10 < i9) {
                    C7156c[] c7156cArr3 = new C7156c[i10];
                    System.arraycopy(c7156cArr2, 0, c7156cArr3, 0, i10);
                    c7156cArr2 = c7156cArr3;
                }
                return new C7155b(this.f22462a, c7156cArr2);
            }
            return this;
        }

        public C7155b(boolean z9, C7156c[] c7156cArr) {
            this.f22462a = z9;
            this.f22463b = c7156cArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.SubjectSubscriptionManager$c */
    public static final class C7156c<T> implements InterfaceC6848f<T> {

        /* renamed from: a */
        public final AbstractC7140l<? super T> f22464a;

        /* renamed from: b */
        public boolean f22465b = true;

        /* renamed from: c */
        public boolean f22466c;

        /* renamed from: d */
        public List<Object> f22467d;

        /* renamed from: e */
        public boolean f22468e;

        /* renamed from: f */
        public volatile boolean f22469f;

        /* renamed from: g */
        public volatile Object f22470g;

        /* renamed from: b */
        public void m23906b(Object obj) throws Throwable {
            synchronized (this) {
                if (this.f22465b && !this.f22466c) {
                    this.f22465b = false;
                    this.f22466c = obj != null;
                    if (obj != null) {
                        m23907c(null, obj);
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x001c A[Catch: all -> 0x0017, TryCatch #1 {all -> 0x0017, blocks: (B:5:0x0005, B:6:0x0009, B:8:0x000f, B:12:0x001c, B:13:0x0020), top: B:39:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m23907c(List<Object> list, Object obj) throws Throwable {
            boolean z9 = true;
            boolean z10 = true;
            while (true) {
                if (list == null) {
                    if (z10) {
                    }
                    synchronized (this) {
                    }
                    throw th;
                }
                try {
                    Iterator<Object> it = list.iterator();
                    while (it.hasNext()) {
                        m23905a(it.next());
                    }
                    if (z10) {
                        m23905a(obj);
                        z10 = false;
                    }
                    try {
                        synchronized (this) {
                            try {
                                list = this.f22467d;
                                this.f22467d = null;
                                if (list == null) {
                                    this.f22466c = false;
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z9 = false;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z9 = false;
                }
                if (!z9) {
                    synchronized (this) {
                        this.f22466c = false;
                    }
                }
                throw th;
            }
        }

        /* renamed from: a */
        public void m23905a(Object obj) {
            if (obj != null) {
                NotificationLite.m23141a(this.f22464a, obj);
            }
        }

        /* renamed from: d */
        public void m23908d(Object obj) {
            if (!this.f22468e) {
                synchronized (this) {
                    try {
                        this.f22465b = false;
                        if (this.f22466c) {
                            if (this.f22467d == null) {
                                this.f22467d = new ArrayList();
                            }
                            this.f22467d.add(obj);
                            return;
                        }
                        this.f22468e = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            NotificationLite.m23141a(this.f22464a, obj);
        }

        /* renamed from: e */
        public InterfaceC6848f<? super T> m23909e() {
            return this.f22464a;
        }

        /* renamed from: f */
        public <I> I m23910f() {
            return (I) this.f22470g;
        }

        /* renamed from: g */
        public void m23911g(Object obj) {
            this.f22470g = obj;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22464a.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22464a.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22464a.onNext(t9);
        }

        public C7156c(AbstractC7140l<? super T> abstractC7140l) {
            this.f22464a = abstractC7140l;
        }
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public SubjectSubscriptionManager() {
        super(C7155b.f22461e);
        this.active = true;
        this.onStart = Actions.m22961a();
        this.onAdded = Actions.m22961a();
        this.onTerminated = Actions.m22961a();
    }

    public void addUnsubscriber(AbstractC7140l<? super T> abstractC7140l, C7156c<T> c7156c) {
        abstractC7140l.m23799l(C7167e.m23964a(new C7154a(c7156c)));
    }

    public void call(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7156c<T> c7156c = new C7156c<>(abstractC7140l);
        addUnsubscriber(abstractC7140l, c7156c);
        this.onStart.call(c7156c);
        if (!abstractC7140l.isUnsubscribed() && add(c7156c) && abstractC7140l.isUnsubscribed()) {
            remove(c7156c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public Object getLatest() {
        return this.latest;
    }

    public void setLatest(Object obj) {
        this.latest = obj;
    }

    public boolean add(C7156c<T> c7156c) {
        C7155b<T> c7155b;
        do {
            c7155b = get();
            if (c7155b.f22462a) {
                this.onTerminated.call(c7156c);
                return false;
            }
        } while (!compareAndSet(c7155b, c7155b.m23903a(c7156c)));
        this.onAdded.call(c7156c);
        return true;
    }

    public C7156c<T>[] next(Object obj) {
        setLatest(obj);
        return get().f22463b;
    }

    public C7156c<T>[] observers() {
        return get().f22463b;
    }

    public void remove(C7156c<T> c7156c) {
        C7155b<T> c7155b;
        C7155b<T> c7155bM23904b;
        do {
            c7155b = get();
            if (c7155b.f22462a || (c7155bM23904b = c7155b.m23904b(c7156c)) == c7155b) {
                return;
            }
        } while (!compareAndSet(c7155b, c7155bM23904b));
    }

    public C7156c<T>[] terminate(Object obj) {
        setLatest(obj);
        this.active = false;
        if (get().f22462a) {
            return C7155b.f22459c;
        }
        return getAndSet(C7155b.f22460d).f22463b;
    }
}
