package p336rx;

import c90.C2689a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5817d;
import e90.C5818e;
import e90.InterfaceC5814a;
import f90.C5874c;
import g90.C5930c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC6889h;
import p336rx.C6842e;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.exceptions.CompositeException;
import p336rx.functions.Actions;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.operators.C6981h;
import p336rx.internal.operators.C6986i;
import p336rx.internal.operators.C6991j;
import p336rx.internal.operators.C6996k;
import p336rx.internal.operators.C7001l;
import p336rx.internal.operators.C7006m;
import p336rx.internal.operators.CompletableFromEmitter;
import p336rx.internal.operators.CompletableOnSubscribeConcat;
import p336rx.internal.operators.CompletableOnSubscribeConcatArray;
import p336rx.internal.operators.CompletableOnSubscribeConcatIterable;
import p336rx.internal.util.C7136l;
import p336rx.internal.util.UtilityFunctions;
import p336rx.subscriptions.C7163a;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7165c;
import p336rx.subscriptions.C7166d;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6839b {

    /* renamed from: b */
    public static final C6839b f20614b = new C6839b(new k(), false);

    /* renamed from: c */
    public static final C6839b f20615c = new C6839b(new v(), false);

    /* renamed from: a */
    public final j0 f20616a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$a */
    public static class a implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C6842e f20617a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$a$a, reason: collision with other inner class name */
        public class C7995a extends AbstractC7140l<Object> {

            /* renamed from: f */
            public final /* synthetic */ InterfaceC6841d f20618f;

            public C7995a(InterfaceC6841d interfaceC6841d) {
                this.f20618f = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f20618f.onCompleted();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f20618f.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(Object obj) {
            }
        }

        public a(C6842e c6842e) {
            this.f20617a = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22514f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22514f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7995a c7995a = new C7995a(interfaceC6841d);
            interfaceC6841d.onSubscribe(c7995a);
            this.f20617a.m22711H6(c7995a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$a0 */
    public class a0<T> implements C6890i.t<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f20620a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$a0$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ AbstractC7139k f20622a;

            public a(AbstractC7139k abstractC7139k) {
                this.f20622a = abstractC7139k;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                try {
                    Object objCall = a0.this.f20620a.call();
                    if (objCall == null) {
                        this.f20622a.onError(new NullPointerException("The value supplied is null"));
                    } else {
                        this.f20622a.mo20180g(objCall);
                    }
                } catch (Throwable th) {
                    this.f20622a.onError(th);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                this.f20622a.onError(th);
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20622a.m23796f(interfaceC7141m);
            }
        }

        public a0(InterfaceCallableC6875n interfaceCallableC6875n) {
            this.f20620a = interfaceCallableC6875n;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22515f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22515f(AbstractC7139k<? super T> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b.this.m22465G0(new a(abstractC7139k));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$b */
    public static class b implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C6890i f20624a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$b$a */
        public class a extends AbstractC7139k<Object> {

            /* renamed from: b */
            public final /* synthetic */ InterfaceC6841d f20625b;

            public a(InterfaceC6841d interfaceC6841d) {
                this.f20625b = interfaceC6841d;
            }

            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(Object obj) {
                this.f20625b.onCompleted();
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                this.f20625b.onError(th);
            }
        }

        public b(C6890i c6890i) {
            this.f20624a = c6890i;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22516f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22516f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(interfaceC6841d);
            interfaceC6841d.onSubscribe(aVar);
            this.f20624a.m23085j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$b0 */
    public class b0<T> implements InterfaceCallableC6875n<T> {
        final /* synthetic */ Object val$completionValue;

        public b0(Object obj) {
            this.val$completionValue = obj;
        }

        @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
        public T call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t9 = (T) this.val$completionValue;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$c */
    public static class c implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20627a;

        /* renamed from: b */
        public final /* synthetic */ long f20628b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f20629c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.b$c$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20630a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC6889h.a f20631b;

            public a(InterfaceC6841d interfaceC6841d, AbstractC6889h.a aVar) {
                this.f20630a = interfaceC6841d;
                this.f20631b = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    this.f20630a.onCompleted();
                } finally {
                    this.f20631b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public c(AbstractC6889h abstractC6889h, long j9, TimeUnit timeUnit) {
            this.f20627a = abstractC6889h;
            this.f20628b = j9;
            this.f20629c = timeUnit;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22517f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22517f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7165c c7165c = new C7165c();
            interfaceC6841d.onSubscribe(c7165c);
            if (!c7165c.isUnsubscribed()) {
                AbstractC6889h.a aVarMo19979a = this.f20627a.mo19979a();
                c7165c.m23961b(aVarMo19979a);
                aVarMo19979a.schedule(new a(interfaceC6841d, aVarMo19979a), this.f20628b, this.f20629c);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$c0 */
    public class c0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20633a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$c0$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20635a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$c0$a$a, reason: collision with other inner class name */
            public class C7996a implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC7141m f20637a;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: rx.b$c0$a$a$a, reason: collision with other inner class name */
                public class C7997a implements InterfaceC6862a {

                    /* renamed from: a */
                    public final /* synthetic */ AbstractC6889h.a f20639a;

                    public C7997a(AbstractC6889h.a aVar) {
                        this.f20639a = aVar;
                    }

                    @Override // p336rx.functions.InterfaceC6862a
                    public void call() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            C7996a.this.f20637a.unsubscribe();
                        } finally {
                            this.f20639a.unsubscribe();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }

                public C7996a(InterfaceC7141m interfaceC7141m) {
                    this.f20637a = interfaceC7141m;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AbstractC6889h.a aVarMo19979a = c0.this.f20633a.mo19979a();
                    aVarMo19979a.schedule(new C7997a(aVarMo19979a));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(InterfaceC6841d interfaceC6841d) {
                this.f20635a = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                this.f20635a.onCompleted();
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                this.f20635a.onError(th);
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20635a.onSubscribe(C7167e.m23964a(new C7996a(interfaceC7141m)));
            }
        }

        public c0(AbstractC6889h abstractC6889h) {
            this.f20633a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22518f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22518f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b.this.m22465G0(new a(interfaceC6841d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$d */
    public static class d implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f20641a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6876o f20642b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6863b f20643c;

        /* renamed from: d */
        public final /* synthetic */ boolean f20644d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$d$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public InterfaceC7141m f20645a;

            /* renamed from: b */
            public final /* synthetic */ AtomicBoolean f20646b;

            /* renamed from: c */
            public final /* synthetic */ Object f20647c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC6841d f20648d;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$d$a$a, reason: collision with other inner class name */
            public class C7998a implements InterfaceC6862a {
                public C7998a() {
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a.this.m22520a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(AtomicBoolean atomicBoolean, Object obj, InterfaceC6841d interfaceC6841d) {
                this.f20646b = atomicBoolean;
                this.f20647c = obj;
                this.f20648d = interfaceC6841d;
            }

            /* renamed from: a */
            public void m22520a() {
                this.f20645a.unsubscribe();
                if (this.f20646b.compareAndSet(false, true)) {
                    try {
                        d.this.f20643c.call(this.f20647c);
                    } catch (Throwable th) {
                        C5874c.m19755I(th);
                    }
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                if (d.this.f20644d && this.f20646b.compareAndSet(false, true)) {
                    try {
                        d.this.f20643c.call(this.f20647c);
                    } catch (Throwable th) {
                        this.f20648d.onError(th);
                        return;
                    }
                }
                this.f20648d.onCompleted();
                if (d.this.f20644d) {
                    return;
                }
                m22520a();
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                if (d.this.f20644d && this.f20646b.compareAndSet(false, true)) {
                    try {
                        d.this.f20643c.call(this.f20647c);
                    } catch (Throwable th2) {
                        th = new CompositeException(Arrays.asList(th, th2));
                    }
                }
                this.f20648d.onError(th);
                if (d.this.f20644d) {
                    return;
                }
                m22520a();
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20645a = interfaceC7141m;
                this.f20648d.onSubscribe(C7167e.m23964a(new C7998a()));
            }
        }

        public d(InterfaceCallableC6875n interfaceCallableC6875n, InterfaceC6876o interfaceC6876o, InterfaceC6863b interfaceC6863b, boolean z9) {
            this.f20641a = interfaceCallableC6875n;
            this.f20642b = interfaceC6876o;
            this.f20643c = interfaceC6863b;
            this.f20644d = z9;
        }

        /* renamed from: f */
        public void m22519f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Object objCall = this.f20641a.call();
                try {
                    C6839b c6839b = (C6839b) this.f20642b.call(objCall);
                    if (c6839b != null) {
                        c6839b.m22465G0(new a(new AtomicBoolean(), objCall, interfaceC6841d));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        this.f20643c.call(objCall);
                        interfaceC6841d.onSubscribe(C7167e.m23968e());
                        interfaceC6841d.onError(new NullPointerException("The completable supplied is null"));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th) {
                        C6847a.m22956e(th);
                        interfaceC6841d.onSubscribe(C7167e.m23968e());
                        interfaceC6841d.onError(new CompositeException(Arrays.asList(new NullPointerException("The completable supplied is null"), th)));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                } catch (Throwable th2) {
                    try {
                        this.f20643c.call(objCall);
                        C6847a.m22956e(th2);
                        interfaceC6841d.onSubscribe(C7167e.m23968e());
                        interfaceC6841d.onError(th2);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th3) {
                        C6847a.m22956e(th2);
                        C6847a.m22956e(th3);
                        interfaceC6841d.onSubscribe(C7167e.m23968e());
                        interfaceC6841d.onError(new CompositeException(Arrays.asList(th2, th3)));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            } catch (Throwable th4) {
                interfaceC6841d.onSubscribe(C7167e.m23968e());
                interfaceC6841d.onError(th4);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22519f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$d0 */
    public static class d0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Iterable f20651a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$d0$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ AtomicBoolean f20652a;

            /* renamed from: b */
            public final /* synthetic */ C7164b f20653b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC6841d f20654c;

            public a(AtomicBoolean atomicBoolean, C7164b c7164b, InterfaceC6841d interfaceC6841d) {
                this.f20652a = atomicBoolean;
                this.f20653b = c7164b;
                this.f20654c = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                if (this.f20652a.compareAndSet(false, true)) {
                    this.f20653b.unsubscribe();
                    this.f20654c.onCompleted();
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                if (!this.f20652a.compareAndSet(false, true)) {
                    C5874c.m19755I(th);
                } else {
                    this.f20653b.unsubscribe();
                    this.f20654c.onError(th);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20653b.m23955a(interfaceC7141m);
            }
        }

        public d0(Iterable iterable) {
            this.f20651a = iterable;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22521f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22521f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7164b c7164b = new C7164b();
            interfaceC6841d.onSubscribe(c7164b);
            try {
                Iterator it = this.f20651a.iterator();
                if (it == null) {
                    interfaceC6841d.onError(new NullPointerException("The iterator returned is null"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                a aVar = new a(atomicBoolean, c7164b, interfaceC6841d);
                boolean z9 = true;
                while (!atomicBoolean.get() && !c7164b.isUnsubscribed()) {
                    try {
                        if (!it.hasNext()) {
                            if (z9) {
                                interfaceC6841d.onCompleted();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (!atomicBoolean.get() && !c7164b.isUnsubscribed()) {
                            try {
                                C6839b c6839b = (C6839b) it.next();
                                if (c6839b == null) {
                                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                                    if (atomicBoolean.compareAndSet(false, true)) {
                                        c7164b.unsubscribe();
                                        interfaceC6841d.onError(nullPointerException);
                                    } else {
                                        C5874c.m19755I(nullPointerException);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                if (!atomicBoolean.get() && !c7164b.isUnsubscribed()) {
                                    c6839b.m22465G0(aVar);
                                    z9 = false;
                                } else {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                            } catch (Throwable th) {
                                if (atomicBoolean.compareAndSet(false, true)) {
                                    c7164b.unsubscribe();
                                    interfaceC6841d.onError(th);
                                } else {
                                    C5874c.m19755I(th);
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } catch (Throwable th2) {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            c7164b.unsubscribe();
                            interfaceC6841d.onError(th2);
                        } else {
                            C5874c.m19755I(th2);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th3) {
                interfaceC6841d.onError(th3);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$e */
    public class e implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f20656a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f20657b;

        public e(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f20656a = countDownLatch;
            this.f20657b = thArr;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20656a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f20657b[0] = th;
            this.f20656a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$e0 */
    public static class e0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f20659a;

        public e0(InterfaceCallableC6875n interfaceCallableC6875n) {
            this.f20659a = interfaceCallableC6875n;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22522f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22522f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6839b c6839b = (C6839b) this.f20659a.call();
                if (c6839b == null) {
                    interfaceC6841d.onSubscribe(C7167e.m23968e());
                    interfaceC6841d.onError(new NullPointerException("The completable returned is null"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    c6839b.m22465G0(interfaceC6841d);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th) {
                interfaceC6841d.onSubscribe(C7167e.m23968e());
                interfaceC6841d.onError(th);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$f */
    public class f implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f20660a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f20661b;

        public f(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f20660a = countDownLatch;
            this.f20661b = thArr;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20660a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f20661b[0] = th;
            this.f20660a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$f0 */
    public static class f0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC6875n f20663a;

        public f0(InterfaceCallableC6875n interfaceCallableC6875n) {
            this.f20663a = interfaceCallableC6875n;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22523f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22523f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC6841d.onSubscribe(C7167e.m23968e());
            try {
                th = (Throwable) this.f20663a.call();
            } catch (Throwable th) {
                th = th;
            }
            if (th == null) {
                th = new NullPointerException("The error supplied is null");
            }
            interfaceC6841d.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$g */
    public class g implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20664a;

        /* renamed from: b */
        public final /* synthetic */ long f20665b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f20666c;

        /* renamed from: d */
        public final /* synthetic */ boolean f20667d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$g$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ C7164b f20669a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC6889h.a f20670b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC6841d f20671c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$g$a$a, reason: collision with other inner class name */
            public class C7999a implements InterfaceC6862a {
                public C7999a() {
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f20671c.onCompleted();
                    } finally {
                        a.this.f20670b.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$g$a$b */
            public class b implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ Throwable f20674a;

                public b(Throwable th) {
                    this.f20674a = th;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f20671c.onError(this.f20674a);
                    } finally {
                        a.this.f20670b.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public a(C7164b c7164b, AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d) {
                this.f20669a = c7164b;
                this.f20670b = aVar;
                this.f20671c = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                C7164b c7164b = this.f20669a;
                AbstractC6889h.a aVar = this.f20670b;
                C7999a c7999a = new C7999a();
                g gVar = g.this;
                c7164b.m23955a(aVar.schedule(c7999a, gVar.f20665b, gVar.f20666c));
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                if (!g.this.f20667d) {
                    this.f20671c.onError(th);
                    return;
                }
                C7164b c7164b = this.f20669a;
                AbstractC6889h.a aVar = this.f20670b;
                b bVar = new b(th);
                g gVar = g.this;
                c7164b.m23955a(aVar.schedule(bVar, gVar.f20665b, gVar.f20666c));
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20669a.m23955a(interfaceC7141m);
                this.f20671c.onSubscribe(this.f20669a);
            }
        }

        public g(AbstractC6889h abstractC6889h, long j9, TimeUnit timeUnit, boolean z9) {
            this.f20664a = abstractC6889h;
            this.f20665b = j9;
            this.f20666c = timeUnit;
            this.f20667d = z9;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22524f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22524f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7164b c7164b = new C7164b();
            AbstractC6889h.a aVarMo19979a = this.f20664a.mo19979a();
            c7164b.m23955a(aVarMo19979a);
            C6839b.this.m22465G0(new a(c7164b, aVarMo19979a, interfaceC6841d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$g0 */
    public static class g0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Throwable f20676a;

        public g0(Throwable th) {
            this.f20676a = th;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22525f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22525f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC6841d.onSubscribe(C7167e.m23968e());
            interfaceC6841d.onError(this.f20676a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$h */
    public class h implements InterfaceC6863b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20677a;

        public h(InterfaceC6863b interfaceC6863b) {
            this.f20677a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22526f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22526f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20677a.call(Notification.m22412d(th));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$h0 */
    public static class h0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f20679a;

        public h0(InterfaceC6862a interfaceC6862a) {
            this.f20679a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22527f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22527f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7163a c7163a = new C7163a();
            interfaceC6841d.onSubscribe(c7163a);
            try {
                this.f20679a.call();
                if (!c7163a.isUnsubscribed()) {
                    interfaceC6841d.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                if (!c7163a.isUnsubscribed()) {
                    interfaceC6841d.onError(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$i */
    public class i implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6863b f20680a;

        public i(InterfaceC6863b interfaceC6863b) {
            this.f20680a = interfaceC6863b;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20680a.call(Notification.m22410b());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$i0 */
    public static class i0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Callable f20682a;

        public i0(Callable callable) {
            this.f20682a = callable;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22528f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22528f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7163a c7163a = new C7163a();
            interfaceC6841d.onSubscribe(c7163a);
            try {
                this.f20682a.call();
                if (!c7163a.isUnsubscribed()) {
                    interfaceC6841d.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th) {
                if (!c7163a.isUnsubscribed()) {
                    interfaceC6841d.onError(th);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$j */
    public class j implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f20683a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6862a f20684b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC6863b f20685c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6863b f20686d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC6862a f20687e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$j$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20689a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$j$a$a, reason: collision with other inner class name */
            public class C8000a implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC7141m f20691a;

                public C8000a(InterfaceC7141m interfaceC7141m) {
                    this.f20691a = interfaceC7141m;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        j.this.f20687e.call();
                    } catch (Throwable th) {
                        C5874c.m19755I(th);
                    }
                    this.f20691a.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(InterfaceC6841d interfaceC6841d) {
                this.f20689a = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                try {
                    j.this.f20683a.call();
                    this.f20689a.onCompleted();
                    try {
                        j.this.f20684b.call();
                    } catch (Throwable th) {
                        C5874c.m19755I(th);
                    }
                } catch (Throwable th2) {
                    this.f20689a.onError(th2);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                try {
                    j.this.f20685c.call(th);
                } catch (Throwable th2) {
                    th = new CompositeException(Arrays.asList(th, th2));
                }
                this.f20689a.onError(th);
                try {
                    j.this.f20684b.call();
                } catch (Throwable th3) {
                    C5874c.m19755I(th3);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                try {
                    j.this.f20686d.call(interfaceC7141m);
                    this.f20689a.onSubscribe(C7167e.m23964a(new C8000a(interfaceC7141m)));
                } catch (Throwable th) {
                    interfaceC7141m.unsubscribe();
                    this.f20689a.onSubscribe(C7167e.m23968e());
                    this.f20689a.onError(th);
                }
            }
        }

        public j(InterfaceC6862a interfaceC6862a, InterfaceC6862a interfaceC6862a2, InterfaceC6863b interfaceC6863b, InterfaceC6863b interfaceC6863b2, InterfaceC6862a interfaceC6862a3) {
            this.f20683a = interfaceC6862a;
            this.f20684b = interfaceC6862a2;
            this.f20685c = interfaceC6863b;
            this.f20686d = interfaceC6863b2;
            this.f20687e = interfaceC6862a3;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22529f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22529f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b.this.m22465G0(new a(interfaceC6841d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$j0 */
    public interface j0 extends InterfaceC6863b<InterfaceC6841d> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$k0 */
    public interface k0 extends InterfaceC6876o<InterfaceC6841d, InterfaceC6841d> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$l */
    public class l implements InterfaceC6863b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f20693a;

        public l(InterfaceC6862a interfaceC6862a) {
            this.f20693a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22531f(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22531f(Throwable th) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f20693a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$l0 */
    public interface l0 extends InterfaceC6876o<C6839b, C6839b> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$m */
    public class m implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f20695a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f20696b;

        public m(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f20695a = countDownLatch;
            this.f20696b = thArr;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20695a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f20696b[0] = th;
            this.f20695a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$n */
    public class n implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f20698a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f20699b;

        public n(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f20698a = countDownLatch;
            this.f20699b = thArr;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20698a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f20699b[0] = th;
            this.f20698a.countDown();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$o */
    public class o implements j0 {

        /* renamed from: a */
        public final /* synthetic */ k0 f20701a;

        public o(k0 k0Var) {
            this.f20701a = k0Var;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22532f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22532f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C6839b.this.m22465G0(C5874c.m19749C(this.f20701a).call(interfaceC6841d));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (NullPointerException e10) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e10;
            } catch (Throwable th) {
                NullPointerException nullPointerExceptionM22425C0 = C6839b.m22425C0(th);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw nullPointerExceptionM22425C0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$p */
    public class p implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20703a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$p$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ AbstractC6889h.a f20705a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC6841d f20706b;

            /* renamed from: c */
            public final /* synthetic */ C7136l f20707c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$p$a$a, reason: collision with other inner class name */
            public class C8001a implements InterfaceC6862a {
                public C8001a() {
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f20706b.onCompleted();
                    } finally {
                        a.this.f20707c.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$p$a$b */
            public class b implements InterfaceC6862a {

                /* renamed from: a */
                public final /* synthetic */ Throwable f20710a;

                public b(Throwable th) {
                    this.f20710a = th;
                }

                @Override // p336rx.functions.InterfaceC6862a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f20706b.onError(this.f20710a);
                    } finally {
                        a.this.f20707c.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public a(AbstractC6889h.a aVar, InterfaceC6841d interfaceC6841d, C7136l c7136l) {
                this.f20705a = aVar;
                this.f20706b = interfaceC6841d;
                this.f20707c = c7136l;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                this.f20705a.schedule(new C8001a());
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                this.f20705a.schedule(new b(th));
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20707c.m23792a(interfaceC7141m);
            }
        }

        public p(AbstractC6889h abstractC6889h) {
            this.f20703a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22533f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22533f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7136l c7136l = new C7136l();
            AbstractC6889h.a aVarMo19979a = this.f20703a.mo19979a();
            c7136l.m23792a(aVarMo19979a);
            interfaceC6841d.onSubscribe(c7136l);
            C6839b.this.m22465G0(new a(aVarMo19979a, interfaceC6841d, c7136l));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$q */
    public class q implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f20712a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$q$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20714a;

            public a(InterfaceC6841d interfaceC6841d) {
                this.f20714a = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                this.f20714a.onCompleted();
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                boolean zBooleanValue;
                try {
                    zBooleanValue = ((Boolean) q.this.f20712a.call(th)).booleanValue();
                } catch (Throwable th2) {
                    C6847a.m22956e(th2);
                    th = new CompositeException(Arrays.asList(th, th2));
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    this.f20714a.onCompleted();
                } else {
                    this.f20714a.onError(th);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20714a.onSubscribe(interfaceC7141m);
            }
        }

        public q(InterfaceC6876o interfaceC6876o) {
            this.f20712a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22534f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22534f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b.this.m22465G0(new a(interfaceC6841d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$r */
    public class r implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6876o f20716a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$r$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20718a;

            /* renamed from: b */
            public final /* synthetic */ C7166d f20719b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.b$r$a$a, reason: collision with other inner class name */
            public class C8002a implements InterfaceC6841d {
                public C8002a() {
                }

                @Override // p336rx.InterfaceC6841d
                public void onCompleted() {
                    a.this.f20718a.onCompleted();
                }

                @Override // p336rx.InterfaceC6841d
                public void onError(Throwable th) {
                    a.this.f20718a.onError(th);
                }

                @Override // p336rx.InterfaceC6841d
                public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                    a.this.f20719b.m23963b(interfaceC7141m);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                try {
                    C6839b c6839b = (C6839b) r.this.f20716a.call(th);
                    if (c6839b == null) {
                        this.f20718a.onError(new CompositeException(Arrays.asList(th, new NullPointerException("The completable returned is null"))));
                    } else {
                        c6839b.m22465G0(new C8002a());
                    }
                } catch (Throwable th2) {
                    this.f20718a.onError(new CompositeException(Arrays.asList(th, th2)));
                }
            }

            public a(InterfaceC6841d interfaceC6841d, C7166d c7166d) {
                this.f20718a = interfaceC6841d;
                this.f20719b = c7166d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                this.f20718a.onCompleted();
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20719b.m23963b(interfaceC7141m);
            }
        }

        public r(InterfaceC6876o interfaceC6876o) {
            this.f20716a = interfaceC6876o;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22535f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22535f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7166d c7166d = new C7166d();
            interfaceC6841d.onSubscribe(c7166d);
            C6839b.this.m22465G0(new a(interfaceC6841d, c7166d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$s */
    public class s implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7165c f20722a;

        public s(C7165c c7165c) {
            this.f20722a = c7165c;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20722a.unsubscribe();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20722a.m23961b(interfaceC7141m);
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            C5874c.m19755I(th);
            this.f20722a.unsubscribe();
            C6839b.m22456u(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$t */
    public class t implements InterfaceC6841d {

        /* renamed from: a */
        public boolean f20724a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6862a f20725b;

        /* renamed from: c */
        public final /* synthetic */ C7165c f20726c;

        public t(InterfaceC6862a interfaceC6862a, C7165c c7165c) {
            this.f20725b = interfaceC6862a;
            this.f20726c = c7165c;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            if (this.f20724a) {
                return;
            }
            this.f20724a = true;
            try {
                this.f20725b.call();
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20726c.m23961b(interfaceC7141m);
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            C5874c.m19755I(th);
            this.f20726c.unsubscribe();
            C6839b.m22456u(th);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$u */
    public class u implements InterfaceC6841d {

        /* renamed from: a */
        public boolean f20728a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6862a f20729b;

        /* renamed from: c */
        public final /* synthetic */ C7165c f20730c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6863b f20731d;

        public u(InterfaceC6862a interfaceC6862a, C7165c c7165c, InterfaceC6863b interfaceC6863b) {
            this.f20729b = interfaceC6862a;
            this.f20730c = c7165c;
            this.f20731d = interfaceC6863b;
        }

        /* renamed from: a */
        public void m22536a(Throwable th) {
            try {
                this.f20731d.call(th);
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            if (this.f20728a) {
                return;
            }
            this.f20728a = true;
            try {
                this.f20729b.call();
                this.f20730c.unsubscribe();
            } catch (Throwable th) {
                m22536a(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            if (this.f20728a) {
                C5874c.m19755I(th);
                C6839b.m22456u(th);
            } else {
                this.f20728a = true;
                m22536a(th);
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20730c.m23961b(interfaceC7141m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$w */
    public static class w implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C6839b[] f20733a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$w$a */
        public class a implements InterfaceC6841d {

            /* renamed from: a */
            public final /* synthetic */ AtomicBoolean f20734a;

            /* renamed from: b */
            public final /* synthetic */ C7164b f20735b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC6841d f20736c;

            public a(AtomicBoolean atomicBoolean, C7164b c7164b, InterfaceC6841d interfaceC6841d) {
                this.f20734a = atomicBoolean;
                this.f20735b = c7164b;
                this.f20736c = interfaceC6841d;
            }

            @Override // p336rx.InterfaceC6841d
            public void onCompleted() {
                if (this.f20734a.compareAndSet(false, true)) {
                    this.f20735b.unsubscribe();
                    this.f20736c.onCompleted();
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onError(Throwable th) {
                if (!this.f20734a.compareAndSet(false, true)) {
                    C5874c.m19755I(th);
                } else {
                    this.f20735b.unsubscribe();
                    this.f20736c.onError(th);
                }
            }

            @Override // p336rx.InterfaceC6841d
            public void onSubscribe(InterfaceC7141m interfaceC7141m) {
                this.f20735b.m23955a(interfaceC7141m);
            }
        }

        public w(C6839b[] c6839bArr) {
            this.f20733a = c6839bArr;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22538f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22538f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7164b c7164b = new C7164b();
            interfaceC6841d.onSubscribe(c7164b);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            a aVar = new a(atomicBoolean, c7164b, interfaceC6841d);
            for (C6839b c6839b : this.f20733a) {
                if (c7164b.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (c6839b == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        c7164b.unsubscribe();
                        interfaceC6841d.onError(nullPointerException);
                    } else {
                        C5874c.m19755I(nullPointerException);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!atomicBoolean.get() && !c7164b.isUnsubscribed()) {
                    c6839b.m22465G0(aVar);
                } else {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$x */
    public class x implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ AbstractC7140l f20738a;

        public x(AbstractC7140l abstractC7140l) {
            this.f20738a = abstractC7140l;
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            this.f20738a.onCompleted();
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f20738a.onError(th);
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f20738a.m23799l(interfaceC7141m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$y */
    public class y implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC6889h f20740a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.b$y$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC6841d f20742a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC6889h.a f20743b;

            public a(InterfaceC6841d interfaceC6841d, AbstractC6889h.a aVar) {
                this.f20742a = interfaceC6841d;
                this.f20743b = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C6839b.this.m22465G0(this.f20742a);
                } finally {
                    this.f20743b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public y(AbstractC6889h abstractC6889h) {
            this.f20740a = abstractC6889h;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22539f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22539f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC6889h.a aVarMo19979a = this.f20740a.mo19979a();
            aVarMo19979a.schedule(new a(interfaceC6841d, aVarMo19979a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$z */
    public class z<T> implements C6842e.a<T> {
        public z() {
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22540f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22540f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6839b.this.m22466H0(abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C6839b(j0 j0Var) {
        this.f20616a = C5874c.m19752F(j0Var);
    }

    /* renamed from: K0 */
    public static <R> C6839b m22434K0(InterfaceCallableC6875n<R> interfaceCallableC6875n, InterfaceC6876o<? super R, ? extends C6839b> interfaceC6876o, InterfaceC6863b<? super R> interfaceC6863b) {
        return m22435L0(interfaceCallableC6875n, interfaceC6876o, interfaceC6863b, true);
    }

    /* renamed from: Q */
    public static C6839b m22438Q(C6842e<? extends C6839b> c6842e, int i9) {
        return m22440S(c6842e, i9, false);
    }

    /* renamed from: V */
    public static C6839b m22443V(C6842e<? extends C6839b> c6842e, int i9) {
        return m22440S(c6842e, i9, true);
    }

    /* renamed from: l */
    public static C6839b m22451l(C6842e<? extends C6839b> c6842e) {
        return m22452m(c6842e, 2);
    }

    /* renamed from: H0 */
    public final <T> void m22466H0(AbstractC7140l<T> abstractC7140l) {
        m22467I0(abstractC7140l, true);
    }

    /* renamed from: s */
    public final C6839b m22500s(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m22502t(j9, timeUnit, abstractC6889h, false);
    }

    /* renamed from: w0 */
    public final C6839b m22508w0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        return m22512y0(j9, timeUnit, abstractC6889h, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$k */
    public static class k implements j0 {
        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22530f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22530f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC6841d.onSubscribe(C7167e.m23968e());
            interfaceC6841d.onCompleted();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$v */
    public static class v implements j0 {
        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m22537f(interfaceC6841d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m22537f(InterfaceC6841d interfaceC6841d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC6841d.onSubscribe(C7167e.m23968e());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C0 */
    public static NullPointerException m22425C0(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    /* renamed from: H */
    public static C6839b m22430H(InterfaceC6863b<InterfaceC6840c> interfaceC6863b) {
        return m22454p(new CompletableFromEmitter(interfaceC6863b));
    }

    /* renamed from: Y */
    public static C6839b m22445Y() {
        C6839b c6839b = f20615c;
        j0 j0VarM19752F = C5874c.m19752F(c6839b.f20616a);
        return j0VarM19752F == c6839b.f20616a ? c6839b : new C6839b(j0VarM19752F, false);
    }

    /* renamed from: i */
    public static C6839b m22449i() {
        C6839b c6839b = f20614b;
        j0 j0VarM19752F = C5874c.m19752F(c6839b.f20616a);
        return j0VarM19752F == c6839b.f20616a ? c6839b : new C6839b(j0VarM19752F, false);
    }

    /* renamed from: D0 */
    public final <T> C6842e<T> m22462D0() {
        return C6842e.m22556G6(new z());
    }

    /* renamed from: L */
    public final Throwable m22469L() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m22465G0(new m(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            return thArr[0];
        }
        try {
            countDownLatch.await();
            return thArr[0];
        } catch (InterruptedException e10) {
            throw C6847a.m22954c(e10);
        }
    }

    /* renamed from: g */
    public final void m22484g() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m22465G0(new e(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            Throwable th = thArr[0];
            if (th != null) {
                C6847a.m22954c(th);
                return;
            }
            return;
        }
        try {
            countDownLatch.await();
            Throwable th2 = thArr[0];
            if (th2 != null) {
                C6847a.m22954c(th2);
            }
        } catch (InterruptedException e10) {
            throw C6847a.m22954c(e10);
        }
    }

    /* renamed from: n0 */
    public final InterfaceC7141m m22493n0() {
        C7165c c7165c = new C7165c();
        m22465G0(new s(c7165c));
        return c7165c;
    }

    /* renamed from: q0 */
    public final void m22497q0(InterfaceC6841d interfaceC6841d) {
        if (!(interfaceC6841d instanceof C5817d)) {
            interfaceC6841d = new C5817d(interfaceC6841d);
        }
        m22465G0(interfaceC6841d);
    }

    /* renamed from: x */
    public final C6839b m22509x(InterfaceC6863b<Notification<Object>> interfaceC6863b) {
        if (interfaceC6863b != null) {
            return m22513z(Actions.m22961a(), new h(interfaceC6863b), new i(interfaceC6863b), Actions.m22961a(), Actions.m22961a());
        }
        throw new IllegalArgumentException("onNotification is null");
    }

    public C6839b(j0 j0Var, boolean z9) {
        this.f20616a = z9 ? C5874c.m19752F(j0Var) : j0Var;
    }

    /* renamed from: A0 */
    public static C6839b m22424A0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h) {
        m22448g0(timeUnit);
        m22448g0(abstractC6889h);
        return m22454p(new c(abstractC6889h, j9, timeUnit));
    }

    /* renamed from: D */
    public static C6839b m22426D(Throwable th) {
        m22448g0(th);
        return m22454p(new g0(th));
    }

    /* renamed from: E */
    public static C6839b m22427E(InterfaceCallableC6875n<? extends Throwable> interfaceCallableC6875n) {
        m22448g0(interfaceCallableC6875n);
        return m22454p(new f0(interfaceCallableC6875n));
    }

    /* renamed from: F */
    public static C6839b m22428F(InterfaceC6862a interfaceC6862a) {
        m22448g0(interfaceC6862a);
        return m22454p(new h0(interfaceC6862a));
    }

    /* renamed from: G */
    public static C6839b m22429G(Callable<?> callable) {
        m22448g0(callable);
        return m22454p(new i0(callable));
    }

    /* renamed from: I */
    public static C6839b m22431I(Future<?> future) {
        m22448g0(future);
        return m22432J(C6842e.m22653t2(future));
    }

    /* renamed from: J */
    public static C6839b m22432J(C6842e<?> c6842e) {
        m22448g0(c6842e);
        return m22454p(new a(c6842e));
    }

    /* renamed from: K */
    public static C6839b m22433K(C6890i<?> c6890i) {
        m22448g0(c6890i);
        return m22454p(new b(c6890i));
    }

    /* renamed from: L0 */
    public static <R> C6839b m22435L0(InterfaceCallableC6875n<R> interfaceCallableC6875n, InterfaceC6876o<? super R, ? extends C6839b> interfaceC6876o, InterfaceC6863b<? super R> interfaceC6863b, boolean z9) {
        m22448g0(interfaceCallableC6875n);
        m22448g0(interfaceC6876o);
        m22448g0(interfaceC6863b);
        return m22454p(new d(interfaceCallableC6875n, interfaceC6876o, interfaceC6863b, z9));
    }

    /* renamed from: O */
    public static C6839b m22436O(Iterable<? extends C6839b> iterable) {
        m22448g0(iterable);
        return m22454p(new C7001l(iterable));
    }

    /* renamed from: P */
    public static C6839b m22437P(C6842e<? extends C6839b> c6842e) {
        return m22440S(c6842e, Integer.MAX_VALUE, false);
    }

    /* renamed from: R */
    public static C6839b m22439R(C6839b... c6839bArr) {
        m22448g0(c6839bArr);
        if (c6839bArr.length == 0) {
            return m22449i();
        }
        if (c6839bArr.length == 1) {
            return c6839bArr[0];
        }
        return m22454p(new C6986i(c6839bArr));
    }

    /* renamed from: S */
    public static C6839b m22440S(C6842e<? extends C6839b> c6842e, int i9, boolean z9) {
        m22448g0(c6842e);
        if (i9 >= 1) {
            return m22454p(new C6981h(c6842e, i9, z9));
        }
        throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i9);
    }

    /* renamed from: T */
    public static C6839b m22441T(Iterable<? extends C6839b> iterable) {
        m22448g0(iterable);
        return m22454p(new C6996k(iterable));
    }

    /* renamed from: U */
    public static C6839b m22442U(C6842e<? extends C6839b> c6842e) {
        return m22440S(c6842e, Integer.MAX_VALUE, true);
    }

    /* renamed from: W */
    public static C6839b m22444W(C6839b... c6839bArr) {
        m22448g0(c6839bArr);
        return m22454p(new C6991j(c6839bArr));
    }

    /* renamed from: a */
    public static C6839b m22446a(Iterable<? extends C6839b> iterable) {
        m22448g0(iterable);
        return m22454p(new d0(iterable));
    }

    /* renamed from: b */
    public static C6839b m22447b(C6839b... c6839bArr) {
        m22448g0(c6839bArr);
        if (c6839bArr.length == 0) {
            return m22449i();
        }
        if (c6839bArr.length == 1) {
            return c6839bArr[0];
        }
        return m22454p(new w(c6839bArr));
    }

    /* renamed from: g0 */
    public static <T> T m22448g0(T t9) {
        t9.getClass();
        return t9;
    }

    /* renamed from: k */
    public static C6839b m22450k(Iterable<? extends C6839b> iterable) {
        m22448g0(iterable);
        return m22454p(new CompletableOnSubscribeConcatIterable(iterable));
    }

    /* renamed from: m */
    public static C6839b m22452m(C6842e<? extends C6839b> c6842e, int i9) {
        m22448g0(c6842e);
        if (i9 >= 1) {
            return m22454p(new CompletableOnSubscribeConcat(c6842e, i9));
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i9);
    }

    /* renamed from: n */
    public static C6839b m22453n(C6839b... c6839bArr) {
        m22448g0(c6839bArr);
        if (c6839bArr.length == 0) {
            return m22449i();
        }
        if (c6839bArr.length == 1) {
            return c6839bArr[0];
        }
        return m22454p(new CompletableOnSubscribeConcatArray(c6839bArr));
    }

    /* renamed from: p */
    public static C6839b m22454p(j0 j0Var) {
        m22448g0(j0Var);
        try {
            return new C6839b(j0Var);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            C5874c.m19755I(th);
            throw m22425C0(th);
        }
    }

    /* renamed from: q */
    public static C6839b m22455q(InterfaceCallableC6875n<? extends C6839b> interfaceCallableC6875n) {
        m22448g0(interfaceCallableC6875n);
        return m22454p(new e0(interfaceCallableC6875n));
    }

    /* renamed from: u */
    public static void m22456u(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    /* renamed from: z0 */
    public static C6839b m22457z0(long j9, TimeUnit timeUnit) {
        return m22424A0(j9, timeUnit, C5930c.m19980a());
    }

    /* renamed from: A */
    public final C6839b m22458A(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b) {
        return m22513z(interfaceC6863b, Actions.m22961a(), Actions.m22961a(), Actions.m22961a(), Actions.m22961a());
    }

    /* renamed from: B */
    public final C6839b m22459B(InterfaceC6862a interfaceC6862a) {
        return m22513z(Actions.m22961a(), new l(interfaceC6862a), interfaceC6862a, Actions.m22961a(), Actions.m22961a());
    }

    /* renamed from: B0 */
    public final <R> R m22460B0(InterfaceC6876o<? super C6839b, R> interfaceC6876o) {
        return interfaceC6876o.call(this);
    }

    /* renamed from: C */
    public final C6839b m22461C(InterfaceC6862a interfaceC6862a) {
        return m22513z(Actions.m22961a(), Actions.m22961a(), Actions.m22961a(), Actions.m22961a(), interfaceC6862a);
    }

    /* renamed from: E0 */
    public final <T> C6890i<T> m22463E0(InterfaceCallableC6875n<? extends T> interfaceCallableC6875n) {
        m22448g0(interfaceCallableC6875n);
        return C6890i.m23060n(new a0(interfaceCallableC6875n));
    }

    /* renamed from: F0 */
    public final <T> C6890i<T> m22464F0(T t9) {
        m22448g0(t9);
        return m22463E0(new b0(t9));
    }

    /* renamed from: G0 */
    public final void m22465G0(InterfaceC6841d interfaceC6841d) {
        m22448g0(interfaceC6841d);
        try {
            C5874c.m19750D(this, this.f20616a).call(interfaceC6841d);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            C6847a.m22956e(th);
            Throwable thM19748B = C5874c.m19748B(th);
            C5874c.m19755I(thM19748B);
            throw m22425C0(thM19748B);
        }
    }

    /* renamed from: I0 */
    public final <T> void m22467I0(AbstractC7140l<T> abstractC7140l, boolean z9) {
        m22448g0(abstractC7140l);
        if (z9) {
            try {
                abstractC7140l.onStart();
            } catch (NullPointerException e10) {
                throw e10;
            } catch (Throwable th) {
                C6847a.m22956e(th);
                Throwable thM19758L = C5874c.m19758L(th);
                C5874c.m19755I(thM19758L);
                throw m22425C0(thM19758L);
            }
        }
        m22465G0(new x(abstractC7140l));
        C5874c.m19760N(abstractC7140l);
    }

    /* renamed from: J0 */
    public final C6839b m22468J0(AbstractC6889h abstractC6889h) {
        m22448g0(abstractC6889h);
        return m22454p(new c0(abstractC6889h));
    }

    /* renamed from: M */
    public final Throwable m22470M(long j9, TimeUnit timeUnit) {
        m22448g0(timeUnit);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m22465G0(new n(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            return thArr[0];
        }
        try {
            if (countDownLatch.await(j9, timeUnit)) {
                return thArr[0];
            }
            C6847a.m22954c(new TimeoutException());
            return null;
        } catch (InterruptedException e10) {
            throw C6847a.m22954c(e10);
        }
    }

    /* renamed from: N */
    public final C6839b m22471N(k0 k0Var) {
        m22448g0(k0Var);
        return m22454p(new o(k0Var));
    }

    /* renamed from: X */
    public final C6839b m22472X(C6839b c6839b) {
        m22448g0(c6839b);
        return m22439R(this, c6839b);
    }

    /* renamed from: Z */
    public final C6839b m22473Z(AbstractC6889h abstractC6889h) {
        m22448g0(abstractC6889h);
        return m22454p(new p(abstractC6889h));
    }

    /* renamed from: a0 */
    public final C6839b m22474a0() {
        return m22475b0(UtilityFunctions.m23671b());
    }

    /* renamed from: b0 */
    public final C6839b m22475b0(InterfaceC6876o<? super Throwable, Boolean> interfaceC6876o) {
        m22448g0(interfaceC6876o);
        return m22454p(new q(interfaceC6876o));
    }

    /* renamed from: c */
    public final C6839b m22476c(C6839b c6839b) {
        m22448g0(c6839b);
        return m22447b(this, c6839b);
    }

    /* renamed from: c0 */
    public final C6839b m22477c0(InterfaceC6876o<? super Throwable, ? extends C6839b> interfaceC6876o) {
        m22448g0(interfaceC6876o);
        return m22454p(new r(interfaceC6876o));
    }

    /* renamed from: d */
    public final C6839b m22478d(C6839b c6839b) {
        return m22494o(c6839b);
    }

    /* renamed from: d0 */
    public final C6839b m22479d0() {
        return m22432J(m22462D0().m22851e4());
    }

    /* renamed from: e */
    public final <T> C6842e<T> m22480e(C6842e<T> c6842e) {
        m22448g0(c6842e);
        return c6842e.m22932w1(m22462D0());
    }

    /* renamed from: e0 */
    public final C6839b m22481e0(long j9) {
        return m22432J(m22462D0().m22857f4(j9));
    }

    /* renamed from: f */
    public final <T> C6890i<T> m22482f(C6890i<T> c6890i) {
        m22448g0(c6890i);
        return c6890i.m23096r(m22462D0());
    }

    /* renamed from: f0 */
    public final C6839b m22483f0(InterfaceC6876o<? super C6842e<? extends Void>, ? extends C6842e<?>> interfaceC6876o) {
        m22448g0(interfaceC6876o);
        return m22432J(m22462D0().m22872i4(interfaceC6876o));
    }

    /* renamed from: h */
    public final boolean m22485h(long j9, TimeUnit timeUnit) throws InterruptedException {
        Throwable th;
        m22448g0(timeUnit);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m22465G0(new f(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            Throwable th2 = thArr[0];
            if (th2 != null) {
                C6847a.m22954c(th2);
            }
            return true;
        }
        try {
            boolean zAwait = countDownLatch.await(j9, timeUnit);
            if (zAwait && (th = thArr[0]) != null) {
                C6847a.m22954c(th);
            }
            return zAwait;
        } catch (InterruptedException e10) {
            throw C6847a.m22954c(e10);
        }
    }

    /* renamed from: h0 */
    public final C6839b m22486h0() {
        return m22432J(m22462D0().m22674A4());
    }

    /* renamed from: i0 */
    public final C6839b m22487i0(long j9) {
        return m22432J(m22462D0().m22678B4(j9));
    }

    /* renamed from: j */
    public final C6839b m22488j(l0 l0Var) {
        return (C6839b) m22460B0(l0Var);
    }

    /* renamed from: j0 */
    public final C6839b m22489j0(InterfaceC6877p<Integer, Throwable, Boolean> interfaceC6877p) {
        return m22432J(m22462D0().m22683C4(interfaceC6877p));
    }

    /* renamed from: k0 */
    public final C6839b m22490k0(InterfaceC6876o<? super C6842e<? extends Throwable>, ? extends C6842e<?>> interfaceC6876o) {
        return m22432J(m22462D0().m22690D4(interfaceC6876o));
    }

    /* renamed from: l0 */
    public final C6839b m22491l0(C6839b c6839b) {
        m22448g0(c6839b);
        return m22453n(c6839b, this);
    }

    /* renamed from: m0 */
    public final <T> C6842e<T> m22492m0(C6842e<T> c6842e) {
        m22448g0(c6842e);
        return m22462D0().m22890m5(c6842e);
    }

    /* renamed from: o */
    public final C6839b m22494o(C6839b c6839b) {
        m22448g0(c6839b);
        return m22453n(this, c6839b);
    }

    /* renamed from: o0 */
    public final InterfaceC7141m m22495o0(InterfaceC6862a interfaceC6862a) {
        m22448g0(interfaceC6862a);
        C7165c c7165c = new C7165c();
        m22465G0(new t(interfaceC6862a, c7165c));
        return c7165c;
    }

    /* renamed from: p0 */
    public final InterfaceC7141m m22496p0(InterfaceC6862a interfaceC6862a, InterfaceC6863b<? super Throwable> interfaceC6863b) {
        m22448g0(interfaceC6862a);
        m22448g0(interfaceC6863b);
        C7165c c7165c = new C7165c();
        m22465G0(new u(interfaceC6862a, c7165c, interfaceC6863b));
        return c7165c;
    }

    /* renamed from: r */
    public final C6839b m22498r(long j9, TimeUnit timeUnit) {
        return m22502t(j9, timeUnit, C5930c.m19980a(), false);
    }

    /* renamed from: r0 */
    public final <T> void m22499r0(AbstractC7140l<T> abstractC7140l) {
        abstractC7140l.onStart();
        if (!(abstractC7140l instanceof C5818e)) {
            abstractC7140l = new C5818e(abstractC7140l);
        }
        m22467I0(abstractC7140l, false);
    }

    /* renamed from: s0 */
    public final C6839b m22501s0(AbstractC6889h abstractC6889h) {
        m22448g0(abstractC6889h);
        return m22454p(new y(abstractC6889h));
    }

    /* renamed from: t */
    public final C6839b m22502t(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, boolean z9) {
        m22448g0(timeUnit);
        m22448g0(abstractC6889h);
        return m22454p(new g(abstractC6889h, j9, timeUnit, z9));
    }

    /* renamed from: u0 */
    public final C6839b m22504u0(long j9, TimeUnit timeUnit) {
        return m22512y0(j9, timeUnit, C5930c.m19980a(), null);
    }

    /* renamed from: v */
    public final C6839b m22505v(InterfaceC6862a interfaceC6862a) {
        return m22513z(Actions.m22961a(), Actions.m22961a(), Actions.m22961a(), interfaceC6862a, Actions.m22961a());
    }

    /* renamed from: v0 */
    public final C6839b m22506v0(long j9, TimeUnit timeUnit, C6839b c6839b) {
        m22448g0(c6839b);
        return m22512y0(j9, timeUnit, C5930c.m19980a(), c6839b);
    }

    /* renamed from: w */
    public final C6839b m22507w(InterfaceC6862a interfaceC6862a) {
        return m22513z(Actions.m22961a(), Actions.m22961a(), interfaceC6862a, Actions.m22961a(), Actions.m22961a());
    }

    /* renamed from: x0 */
    public final C6839b m22510x0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, C6839b c6839b) {
        m22448g0(c6839b);
        return m22512y0(j9, timeUnit, abstractC6889h, c6839b);
    }

    /* renamed from: y */
    public final C6839b m22511y(InterfaceC6863b<? super Throwable> interfaceC6863b) {
        return m22513z(Actions.m22961a(), interfaceC6863b, Actions.m22961a(), Actions.m22961a(), Actions.m22961a());
    }

    /* renamed from: y0 */
    public final C6839b m22512y0(long j9, TimeUnit timeUnit, AbstractC6889h abstractC6889h, C6839b c6839b) {
        m22448g0(timeUnit);
        m22448g0(abstractC6889h);
        return m22454p(new C7006m(this, j9, timeUnit, abstractC6889h, c6839b));
    }

    /* renamed from: z */
    public final C6839b m22513z(InterfaceC6863b<? super InterfaceC7141m> interfaceC6863b, InterfaceC6863b<? super Throwable> interfaceC6863b2, InterfaceC6862a interfaceC6862a, InterfaceC6862a interfaceC6862a2, InterfaceC6862a interfaceC6862a3) {
        m22448g0(interfaceC6863b);
        m22448g0(interfaceC6863b2);
        m22448g0(interfaceC6862a);
        m22448g0(interfaceC6862a2);
        m22448g0(interfaceC6862a3);
        return m22454p(new j(interfaceC6862a, interfaceC6862a2, interfaceC6863b2, interfaceC6863b, interfaceC6862a3));
    }

    /* renamed from: t0 */
    public final InterfaceC5814a<Void> m22503t0() {
        C2689a c2689aM2234J = C2689a.m2234J(Long.MAX_VALUE);
        m22499r0(c2689aM2234J);
        return c2689aM2234J;
    }
}
