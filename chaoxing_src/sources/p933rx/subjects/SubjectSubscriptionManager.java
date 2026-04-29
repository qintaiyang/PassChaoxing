package p933rx.subjects;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.functions.Actions;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.internal.operators.NotificationLite;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
final class SubjectSubscriptionManager<T> extends AtomicReference<C39938b<T>> implements C39625e.a<T> {
    private static final long serialVersionUID = 6035251036011671568L;
    boolean active;
    volatile Object latest;
    InterfaceC39646b<C39939c<T>> onAdded;
    InterfaceC39646b<C39939c<T>> onStart;
    InterfaceC39646b<C39939c<T>> onTerminated;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.subjects.SubjectSubscriptionManager$a */
    public class C39937a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ C39939c f145681a;

        public C39937a(C39939c c39939c) {
            this.f145681a = c39939c;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SubjectSubscriptionManager.this.remove(this.f145681a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.SubjectSubscriptionManager$b */
    public static final class C39938b<T> {

        /* renamed from: c */
        public static final C39939c[] f145683c;

        /* renamed from: d */
        public static final C39938b f145684d;

        /* renamed from: e */
        public static final C39938b f145685e;

        /* renamed from: a */
        public final boolean f145686a;

        /* renamed from: b */
        public final C39939c[] f145687b;

        static {
            C39939c[] c39939cArr = new C39939c[0];
            f145683c = c39939cArr;
            f145684d = new C39938b(true, c39939cArr);
            f145685e = new C39938b(false, c39939cArr);
        }

        /* renamed from: a */
        public C39938b m162349a(C39939c c39939c) {
            C39939c[] c39939cArr = this.f145687b;
            int length = c39939cArr.length;
            C39939c[] c39939cArr2 = new C39939c[length + 1];
            System.arraycopy(c39939cArr, 0, c39939cArr2, 0, length);
            c39939cArr2[length] = c39939c;
            return new C39938b(this.f145686a, c39939cArr2);
        }

        /* renamed from: b */
        public C39938b m162350b(C39939c c39939c) {
            C39939c[] c39939cArr = this.f145687b;
            int length = c39939cArr.length;
            if (length == 1 && c39939cArr[0] == c39939c) {
                return f145685e;
            }
            if (length != 0) {
                int i11 = length - 1;
                C39939c[] c39939cArr2 = new C39939c[i11];
                int i12 = 0;
                for (C39939c c39939c2 : c39939cArr) {
                    if (c39939c2 != c39939c) {
                        if (i12 != i11) {
                            c39939cArr2[i12] = c39939c2;
                            i12++;
                        }
                    }
                }
                if (i12 == 0) {
                    return f145685e;
                }
                if (i12 < i11) {
                    C39939c[] c39939cArr3 = new C39939c[i12];
                    System.arraycopy(c39939cArr2, 0, c39939cArr3, 0, i12);
                    c39939cArr2 = c39939cArr3;
                }
                return new C39938b(this.f145686a, c39939cArr2);
            }
            return this;
        }

        public C39938b(boolean z11, C39939c[] c39939cArr) {
            this.f145686a = z11;
            this.f145687b = c39939cArr;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subjects.SubjectSubscriptionManager$c */
    public static final class C39939c<T> implements InterfaceC39631f<T> {

        /* renamed from: a */
        public final AbstractC39923l<? super T> f145688a;

        /* renamed from: b */
        public boolean f145689b = true;

        /* renamed from: c */
        public boolean f145690c;

        /* renamed from: d */
        public List<Object> f145691d;

        /* renamed from: e */
        public boolean f145692e;

        /* renamed from: f */
        public volatile boolean f145693f;

        /* renamed from: g */
        public volatile Object f145694g;

        /* renamed from: b */
        public void m162352b(Object obj) throws Throwable {
            synchronized (this) {
                if (this.f145689b && !this.f145690c) {
                    this.f145689b = false;
                    this.f145690c = obj != null;
                    if (obj != null) {
                        m162353c(null, obj);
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
        public void m162353c(List<Object> list, Object obj) throws Throwable {
            boolean z11 = true;
            boolean z12 = true;
            while (true) {
                if (list == null) {
                    if (z12) {
                    }
                    synchronized (this) {
                    }
                    throw th;
                }
                try {
                    Iterator<Object> it = list.iterator();
                    while (it.hasNext()) {
                        m162351a(it.next());
                    }
                    if (z12) {
                        m162351a(obj);
                        z12 = false;
                    }
                    try {
                        synchronized (this) {
                            try {
                                list = this.f145691d;
                                this.f145691d = null;
                                if (list == null) {
                                    this.f145690c = false;
                                    return;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z11 = false;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    z11 = false;
                }
                if (!z11) {
                    synchronized (this) {
                        this.f145690c = false;
                    }
                }
                throw th;
            }
        }

        /* renamed from: a */
        public void m162351a(Object obj) {
            if (obj != null) {
                NotificationLite.m161587a(this.f145688a, obj);
            }
        }

        /* renamed from: d */
        public void m162354d(Object obj) {
            if (!this.f145692e) {
                synchronized (this) {
                    try {
                        this.f145689b = false;
                        if (this.f145690c) {
                            if (this.f145691d == null) {
                                this.f145691d = new ArrayList();
                            }
                            this.f145691d.add(obj);
                            return;
                        }
                        this.f145692e = true;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            NotificationLite.m161587a(this.f145688a, obj);
        }

        /* renamed from: e */
        public InterfaceC39631f<? super T> m162355e() {
            return this.f145688a;
        }

        /* renamed from: f */
        public <I> I m162356f() {
            return (I) this.f145694g;
        }

        /* renamed from: g */
        public void m162357g(Object obj) {
            this.f145694g = obj;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145688a.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145688a.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145688a.onNext(t11);
        }

        public C39939c(AbstractC39923l<? super T> abstractC39923l) {
            this.f145688a = abstractC39923l;
        }
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public SubjectSubscriptionManager() {
        super(C39938b.f145685e);
        this.active = true;
        this.onStart = Actions.m161407a();
        this.onAdded = Actions.m161407a();
        this.onTerminated = Actions.m161407a();
    }

    public void addUnsubscriber(AbstractC39923l<? super T> abstractC39923l, C39939c<T> c39939c) {
        abstractC39923l.m162245l(C39950e.m162410a(new C39937a(c39939c)));
    }

    public void call(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39939c<T> c39939c = new C39939c<>(abstractC39923l);
        addUnsubscriber(abstractC39923l, c39939c);
        this.onStart.call(c39939c);
        if (!abstractC39923l.isUnsubscribed() && add(c39939c) && abstractC39923l.isUnsubscribed()) {
            remove(c39939c);
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public Object getLatest() {
        return this.latest;
    }

    public void setLatest(Object obj) {
        this.latest = obj;
    }

    public boolean add(C39939c<T> c39939c) {
        C39938b<T> c39938b;
        do {
            c39938b = get();
            if (c39938b.f145686a) {
                this.onTerminated.call(c39939c);
                return false;
            }
        } while (!compareAndSet(c39938b, c39938b.m162349a(c39939c)));
        this.onAdded.call(c39939c);
        return true;
    }

    public C39939c<T>[] next(Object obj) {
        setLatest(obj);
        return get().f145687b;
    }

    public C39939c<T>[] observers() {
        return get().f145687b;
    }

    public void remove(C39939c<T> c39939c) {
        C39938b<T> c39938b;
        C39938b<T> c39938bM162350b;
        do {
            c39938b = get();
            if (c39938b.f145686a || (c39938bM162350b = c39938b.m162350b(c39939c)) == c39938b) {
                return;
            }
        } while (!compareAndSet(c39938b, c39938bM162350b));
    }

    public C39939c<T>[] terminate(Object obj) {
        setLatest(obj);
        this.active = false;
        if (get().f145686a) {
            return C39938b.f145683c;
        }
        return getAndSet(C39938b.f145684d).f145687b;
    }
}
