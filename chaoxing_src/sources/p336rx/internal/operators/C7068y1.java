package p336rx.internal.operators;

import android.R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import d90.C5747g0;
import d90.C5761n0;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.util.atomic.C7124f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7068y1<R, T> implements C6842e.b<R, T> {

    /* renamed from: c */
    public static final Object f22037c = new Object();

    /* renamed from: a */
    public final InterfaceCallableC6875n<R> f22038a;

    /* renamed from: b */
    public final InterfaceC6877p<R, ? super T, R> f22039b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.y1$a */
    public class a implements InterfaceCallableC6875n<R> {
        final /* synthetic */ Object val$initialValue;

        public a(Object obj) {
            this.val$initialValue = obj;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public R call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            R r9 = (R) this.val$initialValue;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public boolean f22040f;

        /* renamed from: g */
        public R f22041g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC7140l f22042h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC7140l abstractC7140l, AbstractC7140l abstractC7140l2) {
            super(abstractC7140l);
            this.f22042h = abstractC7140l2;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22042h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22042h.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f22040f) {
                try {
                    t9 = C7068y1.this.f22039b.mo19828j(this.f22041g, t9);
                } catch (Throwable th) {
                    C6847a.m22958g(th, this.f22042h, t9);
                    return;
                }
            } else {
                this.f22040f = true;
            }
            this.f22041g = (R) t9;
            this.f22042h.onNext(t9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$c */
    public class c extends AbstractC7140l<T> {

        /* renamed from: f */
        public R f22044f;

        /* renamed from: g */
        public final /* synthetic */ Object f22045g;

        /* renamed from: h */
        public final /* synthetic */ d f22046h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Object obj, d dVar) {
            this.f22045g = obj;
            this.f22046h = dVar;
            this.f22044f = obj;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22046h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22046h.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            try {
                R rMo19828j = C7068y1.this.f22039b.mo19828j(this.f22044f, t9);
                this.f22044f = rMo19828j;
                this.f22046h.onNext(rMo19828j);
            } catch (Throwable th) {
                C6847a.m22958g(th, this, t9);
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f22046h.setProducer(interfaceC6888g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y1$d */
    public static final class d<R> implements InterfaceC6888g, InterfaceC6848f<R> {

        /* renamed from: a */
        public final AbstractC7140l<? super R> f22048a;

        /* renamed from: b */
        public final Queue<Object> f22049b;

        /* renamed from: c */
        public boolean f22050c;

        /* renamed from: d */
        public boolean f22051d;

        /* renamed from: e */
        public long f22052e;

        /* renamed from: f */
        public final AtomicLong f22053f;

        /* renamed from: g */
        public volatile InterfaceC6888g f22054g;

        /* renamed from: h */
        public volatile boolean f22055h;

        /* renamed from: i */
        public Throwable f22056i;

        /* renamed from: b */
        public void m23586b() {
            synchronized (this) {
                try {
                    if (this.f22050c) {
                        this.f22051d = true;
                    } else {
                        this.f22050c = true;
                        m23587c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22055h = true;
            m23586b();
        }

        /* renamed from: c */
        public void m23587c() {
            AbstractC7140l<? super R> abstractC7140l = this.f22048a;
            Queue<Object> queue = this.f22049b;
            AtomicLong atomicLong = this.f22053f;
            long jM23300i = atomicLong.get();
            while (!m23585a(this.f22055h, queue.isEmpty(), abstractC7140l)) {
                long j9 = 0;
                while (j9 != jM23300i) {
                    boolean z9 = this.f22055h;
                    Object objPoll = queue.poll();
                    boolean z10 = objPoll == null;
                    if (m23585a(z9, z10, abstractC7140l)) {
                        return;
                    }
                    if (z10) {
                        break;
                    }
                    R.attr attrVar = (Object) NotificationLite.m23145e(objPoll);
                    try {
                        abstractC7140l.onNext(attrVar);
                        j9++;
                    } catch (Throwable th) {
                        C6847a.m22958g(th, abstractC7140l, attrVar);
                        return;
                    }
                }
                if (j9 != 0 && jM23300i != Long.MAX_VALUE) {
                    jM23300i = C6946a.m23300i(atomicLong, j9);
                }
                synchronized (this) {
                    try {
                        if (!this.f22051d) {
                            this.f22050c = false;
                            return;
                        }
                        this.f22051d = false;
                    } finally {
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22056i = th;
            this.f22055h = true;
            m23586b();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(R r9) {
            this.f22049b.offer(NotificationLite.m23150j(r9));
            m23586b();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j9);
            }
            if (j9 != 0) {
                C6946a.m23293b(this.f22053f, j9);
                InterfaceC6888g interfaceC6888g = this.f22054g;
                if (interfaceC6888g == null) {
                    synchronized (this.f22053f) {
                        try {
                            interfaceC6888g = this.f22054g;
                            if (interfaceC6888g == null) {
                                this.f22052e = C6946a.m23292a(this.f22052e, j9);
                            }
                        } finally {
                        }
                    }
                }
                if (interfaceC6888g != null) {
                    interfaceC6888g.request(j9);
                }
                m23586b();
            }
        }

        public d(R r9, AbstractC7140l<? super R> abstractC7140l) {
            Queue<Object> c7124f;
            this.f22048a = abstractC7140l;
            if (C5761n0.m19315f()) {
                c7124f = new C5747g0<>();
            } else {
                c7124f = new C7124f<>();
            }
            this.f22049b = c7124f;
            c7124f.offer(NotificationLite.m23150j(r9));
            this.f22053f = new AtomicLong();
        }

        /* renamed from: a */
        public boolean m23585a(boolean z9, boolean z10, AbstractC7140l<? super R> abstractC7140l) {
            if (abstractC7140l.isUnsubscribed()) {
                return true;
            }
            if (z9) {
                Throwable th = this.f22056i;
                if (th != null) {
                    abstractC7140l.onError(th);
                    return true;
                }
                if (z10) {
                    abstractC7140l.onCompleted();
                    return true;
                }
                return false;
            }
            return false;
        }

        public void setProducer(InterfaceC6888g interfaceC6888g) {
            long j9;
            interfaceC6888g.getClass();
            synchronized (this.f22053f) {
                if (this.f22054g == null) {
                    j9 = this.f22052e;
                    if (j9 != Long.MAX_VALUE) {
                        j9--;
                    }
                    this.f22052e = 0L;
                    this.f22054g = interfaceC6888g;
                } else {
                    throw new IllegalStateException("Can't set more than one Producer!");
                }
            }
            if (j9 > 0) {
                interfaceC6888g.request(j9);
            }
            m23586b();
        }
    }

    public C7068y1(R r9, InterfaceC6877p<R, ? super T, R> interfaceC6877p) {
        this((InterfaceCallableC6875n) new a(r9), (InterfaceC6877p) interfaceC6877p);
    }

    public C7068y1(InterfaceCallableC6875n<R> interfaceCallableC6875n, InterfaceC6877p<R, ? super T, R> interfaceC6877p) {
        this.f22038a = interfaceCallableC6875n;
        this.f22039b = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23584f = m23584f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23584f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23584f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        R rCall = this.f22038a.call();
        if (rCall == f22037c) {
            b bVar = new b(abstractC7140l, abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
        d dVar = new d(rCall, abstractC7140l);
        c cVar = new c(rCall, dVar);
        abstractC7140l.m23799l(cVar);
        abstractC7140l.setProducer(dVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }

    public C7068y1(InterfaceC6877p<R, ? super T, R> interfaceC6877p) {
        this(f22037c, interfaceC6877p);
    }
}
