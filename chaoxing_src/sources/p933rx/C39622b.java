package p933rx;

import c90.C3167a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32788d;
import e90.C32789e;
import e90.InterfaceC32785a;
import f90.C33015c;
import g90.C33322c;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39672h;
import p933rx.C39625e;
import p933rx.C39673i;
import p933rx.exceptions.C39630a;
import p933rx.exceptions.CompositeException;
import p933rx.functions.Actions;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.operators.C39764h;
import p933rx.internal.operators.C39769i;
import p933rx.internal.operators.C39774j;
import p933rx.internal.operators.C39779k;
import p933rx.internal.operators.C39784l;
import p933rx.internal.operators.C39789m;
import p933rx.internal.operators.CompletableFromEmitter;
import p933rx.internal.operators.CompletableOnSubscribeConcat;
import p933rx.internal.operators.CompletableOnSubscribeConcatArray;
import p933rx.internal.operators.CompletableOnSubscribeConcatIterable;
import p933rx.internal.util.C39919l;
import p933rx.internal.util.UtilityFunctions;
import p933rx.subscriptions.C39946a;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39948c;
import p933rx.subscriptions.C39949d;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39622b {

    /* renamed from: b */
    public static final C39622b f143838b = new C39622b(new k(), false);

    /* renamed from: c */
    public static final C39622b f143839c = new C39622b(new v(), false);

    /* renamed from: a */
    public final j0 f143840a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$a */
    public static class a implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C39625e f143841a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$a$a, reason: collision with other inner class name */
        public class C42283a extends AbstractC39923l<Object> {

            /* renamed from: f */
            public final /* synthetic */ InterfaceC39624d f143842f;

            public C42283a(InterfaceC39624d interfaceC39624d) {
                this.f143842f = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f143842f.onCompleted();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f143842f.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(Object obj) {
            }
        }

        public a(C39625e c39625e) {
            this.f143841a = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160960f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160960f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C42283a c42283a = new C42283a(interfaceC39624d);
            interfaceC39624d.onSubscribe(c42283a);
            this.f143841a.m161157H6(c42283a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$a0 */
    public class a0<T> implements C39673i.t<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f143844a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$a0$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39922k f143846a;

            public a(AbstractC39922k abstractC39922k) {
                this.f143846a = abstractC39922k;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                try {
                    Object objCall = a0.this.f143844a.call();
                    if (objCall == null) {
                        this.f143846a.onError(new NullPointerException("The value supplied is null"));
                    } else {
                        this.f143846a.mo135905g(objCall);
                    }
                } catch (Throwable th2) {
                    this.f143846a.onError(th2);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                this.f143846a.onError(th2);
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143846a.m162242f(interfaceC39924m);
            }
        }

        public a0(InterfaceCallableC39658n interfaceCallableC39658n) {
            this.f143844a = interfaceCallableC39658n;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160961f((AbstractC39922k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160961f(AbstractC39922k<? super T> abstractC39922k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b.this.m160911G0(new a(abstractC39922k));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$b */
    public static class b implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C39673i f143848a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$b$a */
        public class a extends AbstractC39922k<Object> {

            /* renamed from: b */
            public final /* synthetic */ InterfaceC39624d f143849b;

            public a(InterfaceC39624d interfaceC39624d) {
                this.f143849b = interfaceC39624d;
            }

            @Override // p933rx.AbstractC39922k
            /* renamed from: g */
            public void mo135905g(Object obj) {
                this.f143849b.onCompleted();
            }

            @Override // p933rx.AbstractC39922k
            public void onError(Throwable th2) {
                this.f143849b.onError(th2);
            }
        }

        public b(C39673i c39673i) {
            this.f143848a = c39673i;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160962f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160962f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            a aVar = new a(interfaceC39624d);
            interfaceC39624d.onSubscribe(aVar);
            this.f143848a.m161531j0(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$b0 */
    public class b0<T> implements InterfaceCallableC39658n<T> {
        final /* synthetic */ Object val$completionValue;

        public b0(Object obj) {
            this.val$completionValue = obj;
        }

        @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
        public T call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            T t11 = (T) this.val$completionValue;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return t11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$c */
    public static class c implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f143851a;

        /* renamed from: b */
        public final /* synthetic */ long f143852b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f143853c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.b$c$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143854a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC39672h.a f143855b;

            public a(InterfaceC39624d interfaceC39624d, AbstractC39672h.a aVar) {
                this.f143854a = interfaceC39624d;
                this.f143855b = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    this.f143854a.onCompleted();
                } finally {
                    this.f143855b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public c(AbstractC39672h abstractC39672h, long j11, TimeUnit timeUnit) {
            this.f143851a = abstractC39672h;
            this.f143852b = j11;
            this.f143853c = timeUnit;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160963f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160963f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39948c c39948c = new C39948c();
            interfaceC39624d.onSubscribe(c39948c);
            if (!c39948c.isUnsubscribed()) {
                AbstractC39672h.a aVarMo135074a = this.f143851a.mo135074a();
                c39948c.m162407b(aVarMo135074a);
                aVarMo135074a.schedule(new a(interfaceC39624d, aVarMo135074a), this.f143852b, this.f143853c);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$c0 */
    public class c0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f143857a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$c0$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143859a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$c0$a$a, reason: collision with other inner class name */
            public class C42284a implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC39924m f143861a;

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: rx.b$c0$a$a$a, reason: collision with other inner class name */
                public class C42285a implements InterfaceC39645a {

                    /* renamed from: a */
                    public final /* synthetic */ AbstractC39672h.a f143863a;

                    public C42285a(AbstractC39672h.a aVar) {
                        this.f143863a = aVar;
                    }

                    @Override // p933rx.functions.InterfaceC39645a
                    public void call() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            C42284a.this.f143861a.unsubscribe();
                        } finally {
                            this.f143863a.unsubscribe();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }

                public C42284a(InterfaceC39924m interfaceC39924m) {
                    this.f143861a = interfaceC39924m;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    AbstractC39672h.a aVarMo135074a = c0.this.f143857a.mo135074a();
                    aVarMo135074a.schedule(new C42285a(aVarMo135074a));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(InterfaceC39624d interfaceC39624d) {
                this.f143859a = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                this.f143859a.onCompleted();
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                this.f143859a.onError(th2);
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143859a.onSubscribe(C39950e.m162410a(new C42284a(interfaceC39924m)));
            }
        }

        public c0(AbstractC39672h abstractC39672h) {
            this.f143857a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160964f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160964f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b.this.m160911G0(new a(interfaceC39624d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$d */
    public static class d implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f143865a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39659o f143866b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39646b f143867c;

        /* renamed from: d */
        public final /* synthetic */ boolean f143868d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$d$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public InterfaceC39924m f143869a;

            /* renamed from: b */
            public final /* synthetic */ AtomicBoolean f143870b;

            /* renamed from: c */
            public final /* synthetic */ Object f143871c;

            /* renamed from: d */
            public final /* synthetic */ InterfaceC39624d f143872d;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$d$a$a, reason: collision with other inner class name */
            public class C42286a implements InterfaceC39645a {
                public C42286a() {
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a.this.m160966a();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(AtomicBoolean atomicBoolean, Object obj, InterfaceC39624d interfaceC39624d) {
                this.f143870b = atomicBoolean;
                this.f143871c = obj;
                this.f143872d = interfaceC39624d;
            }

            /* renamed from: a */
            public void m160966a() {
                this.f143869a.unsubscribe();
                if (this.f143870b.compareAndSet(false, true)) {
                    try {
                        d.this.f143867c.call(this.f143871c);
                    } catch (Throwable th2) {
                        C33015c.m134136I(th2);
                    }
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                if (d.this.f143868d && this.f143870b.compareAndSet(false, true)) {
                    try {
                        d.this.f143867c.call(this.f143871c);
                    } catch (Throwable th2) {
                        this.f143872d.onError(th2);
                        return;
                    }
                }
                this.f143872d.onCompleted();
                if (d.this.f143868d) {
                    return;
                }
                m160966a();
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                if (d.this.f143868d && this.f143870b.compareAndSet(false, true)) {
                    try {
                        d.this.f143867c.call(this.f143871c);
                    } catch (Throwable th3) {
                        th2 = new CompositeException(Arrays.asList(th2, th3));
                    }
                }
                this.f143872d.onError(th2);
                if (d.this.f143868d) {
                    return;
                }
                m160966a();
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143869a = interfaceC39924m;
                this.f143872d.onSubscribe(C39950e.m162410a(new C42286a()));
            }
        }

        public d(InterfaceCallableC39658n interfaceCallableC39658n, InterfaceC39659o interfaceC39659o, InterfaceC39646b interfaceC39646b, boolean z11) {
            this.f143865a = interfaceCallableC39658n;
            this.f143866b = interfaceC39659o;
            this.f143867c = interfaceC39646b;
            this.f143868d = z11;
        }

        /* renamed from: f */
        public void m160965f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Object objCall = this.f143865a.call();
                try {
                    C39622b c39622b = (C39622b) this.f143866b.call(objCall);
                    if (c39622b != null) {
                        c39622b.m160911G0(new a(new AtomicBoolean(), objCall, interfaceC39624d));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    try {
                        this.f143867c.call(objCall);
                        interfaceC39624d.onSubscribe(C39950e.m162414e());
                        interfaceC39624d.onError(new NullPointerException("The completable supplied is null"));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        C39630a.m161402e(th2);
                        interfaceC39624d.onSubscribe(C39950e.m162414e());
                        interfaceC39624d.onError(new CompositeException(Arrays.asList(new NullPointerException("The completable supplied is null"), th2)));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                } catch (Throwable th3) {
                    try {
                        this.f143867c.call(objCall);
                        C39630a.m161402e(th3);
                        interfaceC39624d.onSubscribe(C39950e.m162414e());
                        interfaceC39624d.onError(th3);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th4) {
                        C39630a.m161402e(th3);
                        C39630a.m161402e(th4);
                        interfaceC39624d.onSubscribe(C39950e.m162414e());
                        interfaceC39624d.onError(new CompositeException(Arrays.asList(th3, th4)));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            } catch (Throwable th5) {
                interfaceC39624d.onSubscribe(C39950e.m162414e());
                interfaceC39624d.onError(th5);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160965f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$d0 */
    public static class d0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Iterable f143875a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$d0$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ AtomicBoolean f143876a;

            /* renamed from: b */
            public final /* synthetic */ C39947b f143877b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC39624d f143878c;

            public a(AtomicBoolean atomicBoolean, C39947b c39947b, InterfaceC39624d interfaceC39624d) {
                this.f143876a = atomicBoolean;
                this.f143877b = c39947b;
                this.f143878c = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                if (this.f143876a.compareAndSet(false, true)) {
                    this.f143877b.unsubscribe();
                    this.f143878c.onCompleted();
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                if (!this.f143876a.compareAndSet(false, true)) {
                    C33015c.m134136I(th2);
                } else {
                    this.f143877b.unsubscribe();
                    this.f143878c.onError(th2);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143877b.m162401a(interfaceC39924m);
            }
        }

        public d0(Iterable iterable) {
            this.f143875a = iterable;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160967f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160967f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39947b c39947b = new C39947b();
            interfaceC39624d.onSubscribe(c39947b);
            try {
                Iterator it = this.f143875a.iterator();
                if (it == null) {
                    interfaceC39624d.onError(new NullPointerException("The iterator returned is null"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                a aVar = new a(atomicBoolean, c39947b, interfaceC39624d);
                boolean z11 = true;
                while (!atomicBoolean.get() && !c39947b.isUnsubscribed()) {
                    try {
                        if (!it.hasNext()) {
                            if (z11) {
                                interfaceC39624d.onCompleted();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        if (!atomicBoolean.get() && !c39947b.isUnsubscribed()) {
                            try {
                                C39622b c39622b = (C39622b) it.next();
                                if (c39622b == null) {
                                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                                    if (atomicBoolean.compareAndSet(false, true)) {
                                        c39947b.unsubscribe();
                                        interfaceC39624d.onError(nullPointerException);
                                    } else {
                                        C33015c.m134136I(nullPointerException);
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                                if (!atomicBoolean.get() && !c39947b.isUnsubscribed()) {
                                    c39622b.m160911G0(aVar);
                                    z11 = false;
                                } else {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return;
                                }
                            } catch (Throwable th2) {
                                if (atomicBoolean.compareAndSet(false, true)) {
                                    c39947b.unsubscribe();
                                    interfaceC39624d.onError(th2);
                                } else {
                                    C33015c.m134136I(th2);
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            }
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } catch (Throwable th3) {
                        if (atomicBoolean.compareAndSet(false, true)) {
                            c39947b.unsubscribe();
                            interfaceC39624d.onError(th3);
                        } else {
                            C33015c.m134136I(th3);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th4) {
                interfaceC39624d.onError(th4);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$e */
    public class e implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f143880a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f143881b;

        public e(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f143880a = countDownLatch;
            this.f143881b = thArr;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143880a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f143881b[0] = th2;
            this.f143880a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$e0 */
    public static class e0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f143883a;

        public e0(InterfaceCallableC39658n interfaceCallableC39658n) {
            this.f143883a = interfaceCallableC39658n;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160968f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160968f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39622b c39622b = (C39622b) this.f143883a.call();
                if (c39622b == null) {
                    interfaceC39624d.onSubscribe(C39950e.m162414e());
                    interfaceC39624d.onError(new NullPointerException("The completable returned is null"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    c39622b.m160911G0(interfaceC39624d);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th2) {
                interfaceC39624d.onSubscribe(C39950e.m162414e());
                interfaceC39624d.onError(th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$f */
    public class f implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f143884a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f143885b;

        public f(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f143884a = countDownLatch;
            this.f143885b = thArr;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143884a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f143885b[0] = th2;
            this.f143884a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$f0 */
    public static class f0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceCallableC39658n f143887a;

        public f0(InterfaceCallableC39658n interfaceCallableC39658n) {
            this.f143887a = interfaceCallableC39658n;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160969f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160969f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC39624d.onSubscribe(C39950e.m162414e());
            try {
                th = (Throwable) this.f143887a.call();
            } catch (Throwable th2) {
                th = th2;
            }
            if (th == null) {
                th = new NullPointerException("The error supplied is null");
            }
            interfaceC39624d.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$g */
    public class g implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f143888a;

        /* renamed from: b */
        public final /* synthetic */ long f143889b;

        /* renamed from: c */
        public final /* synthetic */ TimeUnit f143890c;

        /* renamed from: d */
        public final /* synthetic */ boolean f143891d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$g$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ C39947b f143893a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC39672h.a f143894b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC39624d f143895c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$g$a$a, reason: collision with other inner class name */
            public class C42287a implements InterfaceC39645a {
                public C42287a() {
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f143895c.onCompleted();
                    } finally {
                        a.this.f143894b.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$g$a$b */
            public class b implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ Throwable f143898a;

                public b(Throwable th2) {
                    this.f143898a = th2;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f143895c.onError(this.f143898a);
                    } finally {
                        a.this.f143894b.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public a(C39947b c39947b, AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d) {
                this.f143893a = c39947b;
                this.f143894b = aVar;
                this.f143895c = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                C39947b c39947b = this.f143893a;
                AbstractC39672h.a aVar = this.f143894b;
                C42287a c42287a = new C42287a();
                g gVar = g.this;
                c39947b.m162401a(aVar.schedule(c42287a, gVar.f143889b, gVar.f143890c));
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                if (!g.this.f143891d) {
                    this.f143895c.onError(th2);
                    return;
                }
                C39947b c39947b = this.f143893a;
                AbstractC39672h.a aVar = this.f143894b;
                b bVar = new b(th2);
                g gVar = g.this;
                c39947b.m162401a(aVar.schedule(bVar, gVar.f143889b, gVar.f143890c));
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143893a.m162401a(interfaceC39924m);
                this.f143895c.onSubscribe(this.f143893a);
            }
        }

        public g(AbstractC39672h abstractC39672h, long j11, TimeUnit timeUnit, boolean z11) {
            this.f143888a = abstractC39672h;
            this.f143889b = j11;
            this.f143890c = timeUnit;
            this.f143891d = z11;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160970f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160970f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39947b c39947b = new C39947b();
            AbstractC39672h.a aVarMo135074a = this.f143888a.mo135074a();
            c39947b.m162401a(aVarMo135074a);
            C39622b.this.m160911G0(new a(c39947b, aVarMo135074a, interfaceC39624d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$g0 */
    public static class g0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Throwable f143900a;

        public g0(Throwable th2) {
            this.f143900a = th2;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160971f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160971f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC39624d.onSubscribe(C39950e.m162414e());
            interfaceC39624d.onError(this.f143900a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$h */
    public class h implements InterfaceC39646b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f143901a;

        public h(InterfaceC39646b interfaceC39646b) {
            this.f143901a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160972f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160972f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143901a.call(Notification.m160858d(th2));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$h0 */
    public static class h0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f143903a;

        public h0(InterfaceC39645a interfaceC39645a) {
            this.f143903a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160973f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160973f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39946a c39946a = new C39946a();
            interfaceC39624d.onSubscribe(c39946a);
            try {
                this.f143903a.call();
                if (!c39946a.isUnsubscribed()) {
                    interfaceC39624d.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                if (!c39946a.isUnsubscribed()) {
                    interfaceC39624d.onError(th2);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$i */
    public class i implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39646b f143904a;

        public i(InterfaceC39646b interfaceC39646b) {
            this.f143904a = interfaceC39646b;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143904a.call(Notification.m160856b());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$i0 */
    public static class i0 implements j0 {

        /* renamed from: a */
        public final /* synthetic */ Callable f143906a;

        public i0(Callable callable) {
            this.f143906a = callable;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160974f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160974f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39946a c39946a = new C39946a();
            interfaceC39624d.onSubscribe(c39946a);
            try {
                this.f143906a.call();
                if (!c39946a.isUnsubscribed()) {
                    interfaceC39624d.onCompleted();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                if (!c39946a.isUnsubscribed()) {
                    interfaceC39624d.onError(th2);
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
        public final /* synthetic */ InterfaceC39645a f143907a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39645a f143908b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC39646b f143909c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC39646b f143910d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC39645a f143911e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$j$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143913a;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$j$a$a, reason: collision with other inner class name */
            public class C42288a implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC39924m f143915a;

                public C42288a(InterfaceC39924m interfaceC39924m) {
                    this.f143915a = interfaceC39924m;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        j.this.f143911e.call();
                    } catch (Throwable th2) {
                        C33015c.m134136I(th2);
                    }
                    this.f143915a.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(InterfaceC39624d interfaceC39624d) {
                this.f143913a = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                try {
                    j.this.f143907a.call();
                    this.f143913a.onCompleted();
                    try {
                        j.this.f143908b.call();
                    } catch (Throwable th2) {
                        C33015c.m134136I(th2);
                    }
                } catch (Throwable th3) {
                    this.f143913a.onError(th3);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                try {
                    j.this.f143909c.call(th2);
                } catch (Throwable th3) {
                    th2 = new CompositeException(Arrays.asList(th2, th3));
                }
                this.f143913a.onError(th2);
                try {
                    j.this.f143908b.call();
                } catch (Throwable th4) {
                    C33015c.m134136I(th4);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                try {
                    j.this.f143910d.call(interfaceC39924m);
                    this.f143913a.onSubscribe(C39950e.m162410a(new C42288a(interfaceC39924m)));
                } catch (Throwable th2) {
                    interfaceC39924m.unsubscribe();
                    this.f143913a.onSubscribe(C39950e.m162414e());
                    this.f143913a.onError(th2);
                }
            }
        }

        public j(InterfaceC39645a interfaceC39645a, InterfaceC39645a interfaceC39645a2, InterfaceC39646b interfaceC39646b, InterfaceC39646b interfaceC39646b2, InterfaceC39645a interfaceC39645a3) {
            this.f143907a = interfaceC39645a;
            this.f143908b = interfaceC39645a2;
            this.f143909c = interfaceC39646b;
            this.f143910d = interfaceC39646b2;
            this.f143911e = interfaceC39645a3;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160975f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160975f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b.this.m160911G0(new a(interfaceC39624d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$j0 */
    public interface j0 extends InterfaceC39646b<InterfaceC39624d> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$k0 */
    public interface k0 extends InterfaceC39659o<InterfaceC39624d, InterfaceC39624d> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$l */
    public class l implements InterfaceC39646b<Throwable> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f143917a;

        public l(InterfaceC39645a interfaceC39645a) {
            this.f143917a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160977f(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160977f(Throwable th2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f143917a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$l0 */
    public interface l0 extends InterfaceC39659o<C39622b, C39622b> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$m */
    public class m implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f143919a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f143920b;

        public m(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f143919a = countDownLatch;
            this.f143920b = thArr;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143919a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f143920b[0] = th2;
            this.f143919a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$n */
    public class n implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ CountDownLatch f143922a;

        /* renamed from: b */
        public final /* synthetic */ Throwable[] f143923b;

        public n(CountDownLatch countDownLatch, Throwable[] thArr) {
            this.f143922a = countDownLatch;
            this.f143923b = thArr;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143922a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f143923b[0] = th2;
            this.f143922a.countDown();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$o */
    public class o implements j0 {

        /* renamed from: a */
        public final /* synthetic */ k0 f143925a;

        public o(k0 k0Var) {
            this.f143925a = k0Var;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160978f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160978f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39622b.this.m160911G0(C33015c.m134130C(this.f143925a).call(interfaceC39624d));
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (NullPointerException e11) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e11;
            } catch (Throwable th2) {
                NullPointerException nullPointerExceptionM160871C0 = C39622b.m160871C0(th2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw nullPointerExceptionM160871C0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$p */
    public class p implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f143927a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$p$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39672h.a f143929a;

            /* renamed from: b */
            public final /* synthetic */ InterfaceC39624d f143930b;

            /* renamed from: c */
            public final /* synthetic */ C39919l f143931c;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$p$a$a, reason: collision with other inner class name */
            public class C42289a implements InterfaceC39645a {
                public C42289a() {
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f143930b.onCompleted();
                    } finally {
                        a.this.f143931c.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: rx.b$p$a$b */
            public class b implements InterfaceC39645a {

                /* renamed from: a */
                public final /* synthetic */ Throwable f143934a;

                public b(Throwable th2) {
                    this.f143934a = th2;
                }

                @Override // p933rx.functions.InterfaceC39645a
                public void call() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        a.this.f143930b.onError(this.f143934a);
                    } finally {
                        a.this.f143931c.unsubscribe();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }

            public a(AbstractC39672h.a aVar, InterfaceC39624d interfaceC39624d, C39919l c39919l) {
                this.f143929a = aVar;
                this.f143930b = interfaceC39624d;
                this.f143931c = c39919l;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                this.f143929a.schedule(new C42289a());
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                this.f143929a.schedule(new b(th2));
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143931c.m162238a(interfaceC39924m);
            }
        }

        public p(AbstractC39672h abstractC39672h) {
            this.f143927a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160979f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160979f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39919l c39919l = new C39919l();
            AbstractC39672h.a aVarMo135074a = this.f143927a.mo135074a();
            c39919l.m162238a(aVarMo135074a);
            interfaceC39624d.onSubscribe(c39919l);
            C39622b.this.m160911G0(new a(aVarMo135074a, interfaceC39624d, c39919l));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$q */
    public class q implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f143936a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$q$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143938a;

            public a(InterfaceC39624d interfaceC39624d) {
                this.f143938a = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                this.f143938a.onCompleted();
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                boolean zBooleanValue;
                try {
                    zBooleanValue = ((Boolean) q.this.f143936a.call(th2)).booleanValue();
                } catch (Throwable th3) {
                    C39630a.m161402e(th3);
                    th2 = new CompositeException(Arrays.asList(th2, th3));
                    zBooleanValue = false;
                }
                if (zBooleanValue) {
                    this.f143938a.onCompleted();
                } else {
                    this.f143938a.onError(th2);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143938a.onSubscribe(interfaceC39924m);
            }
        }

        public q(InterfaceC39659o interfaceC39659o) {
            this.f143936a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160980f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160980f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b.this.m160911G0(new a(interfaceC39624d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$r */
    public class r implements j0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39659o f143940a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$r$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143942a;

            /* renamed from: b */
            public final /* synthetic */ C39949d f143943b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.b$r$a$a, reason: collision with other inner class name */
            public class C42290a implements InterfaceC39624d {
                public C42290a() {
                }

                @Override // p933rx.InterfaceC39624d
                public void onCompleted() {
                    a.this.f143942a.onCompleted();
                }

                @Override // p933rx.InterfaceC39624d
                public void onError(Throwable th2) {
                    a.this.f143942a.onError(th2);
                }

                @Override // p933rx.InterfaceC39624d
                public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                    a.this.f143943b.m162409b(interfaceC39924m);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                try {
                    C39622b c39622b = (C39622b) r.this.f143940a.call(th2);
                    if (c39622b == null) {
                        this.f143942a.onError(new CompositeException(Arrays.asList(th2, new NullPointerException("The completable returned is null"))));
                    } else {
                        c39622b.m160911G0(new C42290a());
                    }
                } catch (Throwable th3) {
                    this.f143942a.onError(new CompositeException(Arrays.asList(th2, th3)));
                }
            }

            public a(InterfaceC39624d interfaceC39624d, C39949d c39949d) {
                this.f143942a = interfaceC39624d;
                this.f143943b = c39949d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                this.f143942a.onCompleted();
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143943b.m162409b(interfaceC39924m);
            }
        }

        public r(InterfaceC39659o interfaceC39659o) {
            this.f143940a = interfaceC39659o;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160981f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160981f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39949d c39949d = new C39949d();
            interfaceC39624d.onSubscribe(c39949d);
            C39622b.this.m160911G0(new a(interfaceC39624d, c39949d));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$s */
    public class s implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39948c f143946a;

        public s(C39948c c39948c) {
            this.f143946a = c39948c;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143946a.unsubscribe();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f143946a.m162407b(interfaceC39924m);
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            C33015c.m134136I(th2);
            this.f143946a.unsubscribe();
            C39622b.m160902u(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$t */
    public class t implements InterfaceC39624d {

        /* renamed from: a */
        public boolean f143948a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39645a f143949b;

        /* renamed from: c */
        public final /* synthetic */ C39948c f143950c;

        public t(InterfaceC39645a interfaceC39645a, C39948c c39948c) {
            this.f143949b = interfaceC39645a;
            this.f143950c = c39948c;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            if (this.f143948a) {
                return;
            }
            this.f143948a = true;
            try {
                this.f143949b.call();
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f143950c.m162407b(interfaceC39924m);
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            C33015c.m134136I(th2);
            this.f143950c.unsubscribe();
            C39622b.m160902u(th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.b$u */
    public class u implements InterfaceC39624d {

        /* renamed from: a */
        public boolean f143952a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC39645a f143953b;

        /* renamed from: c */
        public final /* synthetic */ C39948c f143954c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC39646b f143955d;

        public u(InterfaceC39645a interfaceC39645a, C39948c c39948c, InterfaceC39646b interfaceC39646b) {
            this.f143953b = interfaceC39645a;
            this.f143954c = c39948c;
            this.f143955d = interfaceC39646b;
        }

        /* renamed from: a */
        public void m160982a(Throwable th2) {
            try {
                this.f143955d.call(th2);
            } finally {
                try {
                } finally {
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            if (this.f143952a) {
                return;
            }
            this.f143952a = true;
            try {
                this.f143953b.call();
                this.f143954c.unsubscribe();
            } catch (Throwable th2) {
                m160982a(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            if (this.f143952a) {
                C33015c.m134136I(th2);
                C39622b.m160902u(th2);
            } else {
                this.f143952a = true;
                m160982a(th2);
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f143954c.m162407b(interfaceC39924m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$w */
    public static class w implements j0 {

        /* renamed from: a */
        public final /* synthetic */ C39622b[] f143957a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.b$w$a */
        public class a implements InterfaceC39624d {

            /* renamed from: a */
            public final /* synthetic */ AtomicBoolean f143958a;

            /* renamed from: b */
            public final /* synthetic */ C39947b f143959b;

            /* renamed from: c */
            public final /* synthetic */ InterfaceC39624d f143960c;

            public a(AtomicBoolean atomicBoolean, C39947b c39947b, InterfaceC39624d interfaceC39624d) {
                this.f143958a = atomicBoolean;
                this.f143959b = c39947b;
                this.f143960c = interfaceC39624d;
            }

            @Override // p933rx.InterfaceC39624d
            public void onCompleted() {
                if (this.f143958a.compareAndSet(false, true)) {
                    this.f143959b.unsubscribe();
                    this.f143960c.onCompleted();
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onError(Throwable th2) {
                if (!this.f143958a.compareAndSet(false, true)) {
                    C33015c.m134136I(th2);
                } else {
                    this.f143959b.unsubscribe();
                    this.f143960c.onError(th2);
                }
            }

            @Override // p933rx.InterfaceC39624d
            public void onSubscribe(InterfaceC39924m interfaceC39924m) {
                this.f143959b.m162401a(interfaceC39924m);
            }
        }

        public w(C39622b[] c39622bArr) {
            this.f143957a = c39622bArr;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160984f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160984f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39947b c39947b = new C39947b();
            interfaceC39624d.onSubscribe(c39947b);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            a aVar = new a(atomicBoolean, c39947b, interfaceC39624d);
            for (C39622b c39622b : this.f143957a) {
                if (c39947b.isUnsubscribed()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (c39622b == null) {
                    Throwable nullPointerException = new NullPointerException("One of the sources is null");
                    if (atomicBoolean.compareAndSet(false, true)) {
                        c39947b.unsubscribe();
                        interfaceC39624d.onError(nullPointerException);
                    } else {
                        C33015c.m134136I(nullPointerException);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!atomicBoolean.get() && !c39947b.isUnsubscribed()) {
                    c39622b.m160911G0(aVar);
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
    public class x implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39923l f143962a;

        public x(AbstractC39923l abstractC39923l) {
            this.f143962a = abstractC39923l;
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            this.f143962a.onCompleted();
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f143962a.onError(th2);
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f143962a.m162245l(interfaceC39924m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$y */
    public class y implements j0 {

        /* renamed from: a */
        public final /* synthetic */ AbstractC39672h f143964a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.b$y$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC39624d f143966a;

            /* renamed from: b */
            public final /* synthetic */ AbstractC39672h.a f143967b;

            public a(InterfaceC39624d interfaceC39624d, AbstractC39672h.a aVar) {
                this.f143966a = interfaceC39624d;
                this.f143967b = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    C39622b.this.m160911G0(this.f143966a);
                } finally {
                    this.f143967b.unsubscribe();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public y(AbstractC39672h abstractC39672h) {
            this.f143964a = abstractC39672h;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160985f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160985f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC39672h.a aVarMo135074a = this.f143964a.mo135074a();
            aVarMo135074a.schedule(new a(interfaceC39624d, aVarMo135074a));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$z */
    public class z<T> implements C39625e.a<T> {
        public z() {
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160986f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160986f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39622b.this.m160912H0(abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39622b(j0 j0Var) {
        this.f143840a = C33015c.m134133F(j0Var);
    }

    /* renamed from: K0 */
    public static <R> C39622b m160880K0(InterfaceCallableC39658n<R> interfaceCallableC39658n, InterfaceC39659o<? super R, ? extends C39622b> interfaceC39659o, InterfaceC39646b<? super R> interfaceC39646b) {
        return m160881L0(interfaceCallableC39658n, interfaceC39659o, interfaceC39646b, true);
    }

    /* renamed from: Q */
    public static C39622b m160884Q(C39625e<? extends C39622b> c39625e, int i11) {
        return m160886S(c39625e, i11, false);
    }

    /* renamed from: V */
    public static C39622b m160889V(C39625e<? extends C39622b> c39625e, int i11) {
        return m160886S(c39625e, i11, true);
    }

    /* renamed from: l */
    public static C39622b m160897l(C39625e<? extends C39622b> c39625e) {
        return m160898m(c39625e, 2);
    }

    /* renamed from: H0 */
    public final <T> void m160912H0(AbstractC39923l<T> abstractC39923l) {
        m160913I0(abstractC39923l, true);
    }

    /* renamed from: s */
    public final C39622b m160946s(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m160948t(j11, timeUnit, abstractC39672h, false);
    }

    /* renamed from: w0 */
    public final C39622b m160954w0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        return m160958y0(j11, timeUnit, abstractC39672h, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$k */
    public static class k implements j0 {
        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160976f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160976f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC39624d.onSubscribe(C39950e.m162414e());
            interfaceC39624d.onCompleted();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.b$v */
    public static class v implements j0 {
        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m160983f(interfaceC39624d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m160983f(InterfaceC39624d interfaceC39624d) {
            NBSRunnableInstrumentation.preRunMethod(this);
            interfaceC39624d.onSubscribe(C39950e.m162414e());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C0 */
    public static NullPointerException m160871C0(Throwable th2) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th2);
        return nullPointerException;
    }

    /* renamed from: H */
    public static C39622b m160876H(InterfaceC39646b<InterfaceC39623c> interfaceC39646b) {
        return m160900p(new CompletableFromEmitter(interfaceC39646b));
    }

    /* renamed from: Y */
    public static C39622b m160891Y() {
        C39622b c39622b = f143839c;
        j0 j0VarM134133F = C33015c.m134133F(c39622b.f143840a);
        return j0VarM134133F == c39622b.f143840a ? c39622b : new C39622b(j0VarM134133F, false);
    }

    /* renamed from: i */
    public static C39622b m160895i() {
        C39622b c39622b = f143838b;
        j0 j0VarM134133F = C33015c.m134133F(c39622b.f143840a);
        return j0VarM134133F == c39622b.f143840a ? c39622b : new C39622b(j0VarM134133F, false);
    }

    /* renamed from: D0 */
    public final <T> C39625e<T> m160908D0() {
        return C39625e.m161002G6(new z());
    }

    /* renamed from: L */
    public final Throwable m160915L() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m160911G0(new m(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            return thArr[0];
        }
        try {
            countDownLatch.await();
            return thArr[0];
        } catch (InterruptedException e11) {
            throw C39630a.m161400c(e11);
        }
    }

    /* renamed from: g */
    public final void m160930g() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m160911G0(new e(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            Throwable th2 = thArr[0];
            if (th2 != null) {
                C39630a.m161400c(th2);
                return;
            }
            return;
        }
        try {
            countDownLatch.await();
            Throwable th3 = thArr[0];
            if (th3 != null) {
                C39630a.m161400c(th3);
            }
        } catch (InterruptedException e11) {
            throw C39630a.m161400c(e11);
        }
    }

    /* renamed from: n0 */
    public final InterfaceC39924m m160939n0() {
        C39948c c39948c = new C39948c();
        m160911G0(new s(c39948c));
        return c39948c;
    }

    /* renamed from: q0 */
    public final void m160943q0(InterfaceC39624d interfaceC39624d) {
        if (!(interfaceC39624d instanceof C32788d)) {
            interfaceC39624d = new C32788d(interfaceC39624d);
        }
        m160911G0(interfaceC39624d);
    }

    /* renamed from: x */
    public final C39622b m160955x(InterfaceC39646b<Notification<Object>> interfaceC39646b) {
        if (interfaceC39646b != null) {
            return m160959z(Actions.m161407a(), new h(interfaceC39646b), new i(interfaceC39646b), Actions.m161407a(), Actions.m161407a());
        }
        throw new IllegalArgumentException("onNotification is null");
    }

    public C39622b(j0 j0Var, boolean z11) {
        this.f143840a = z11 ? C33015c.m134133F(j0Var) : j0Var;
    }

    /* renamed from: A0 */
    public static C39622b m160870A0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h) {
        m160894g0(timeUnit);
        m160894g0(abstractC39672h);
        return m160900p(new c(abstractC39672h, j11, timeUnit));
    }

    /* renamed from: D */
    public static C39622b m160872D(Throwable th2) {
        m160894g0(th2);
        return m160900p(new g0(th2));
    }

    /* renamed from: E */
    public static C39622b m160873E(InterfaceCallableC39658n<? extends Throwable> interfaceCallableC39658n) {
        m160894g0(interfaceCallableC39658n);
        return m160900p(new f0(interfaceCallableC39658n));
    }

    /* renamed from: F */
    public static C39622b m160874F(InterfaceC39645a interfaceC39645a) {
        m160894g0(interfaceC39645a);
        return m160900p(new h0(interfaceC39645a));
    }

    /* renamed from: G */
    public static C39622b m160875G(Callable<?> callable) {
        m160894g0(callable);
        return m160900p(new i0(callable));
    }

    /* renamed from: I */
    public static C39622b m160877I(Future<?> future) {
        m160894g0(future);
        return m160878J(C39625e.m161099t2(future));
    }

    /* renamed from: J */
    public static C39622b m160878J(C39625e<?> c39625e) {
        m160894g0(c39625e);
        return m160900p(new a(c39625e));
    }

    /* renamed from: K */
    public static C39622b m160879K(C39673i<?> c39673i) {
        m160894g0(c39673i);
        return m160900p(new b(c39673i));
    }

    /* renamed from: L0 */
    public static <R> C39622b m160881L0(InterfaceCallableC39658n<R> interfaceCallableC39658n, InterfaceC39659o<? super R, ? extends C39622b> interfaceC39659o, InterfaceC39646b<? super R> interfaceC39646b, boolean z11) {
        m160894g0(interfaceCallableC39658n);
        m160894g0(interfaceC39659o);
        m160894g0(interfaceC39646b);
        return m160900p(new d(interfaceCallableC39658n, interfaceC39659o, interfaceC39646b, z11));
    }

    /* renamed from: O */
    public static C39622b m160882O(Iterable<? extends C39622b> iterable) {
        m160894g0(iterable);
        return m160900p(new C39784l(iterable));
    }

    /* renamed from: P */
    public static C39622b m160883P(C39625e<? extends C39622b> c39625e) {
        return m160886S(c39625e, Integer.MAX_VALUE, false);
    }

    /* renamed from: R */
    public static C39622b m160885R(C39622b... c39622bArr) {
        m160894g0(c39622bArr);
        if (c39622bArr.length == 0) {
            return m160895i();
        }
        if (c39622bArr.length == 1) {
            return c39622bArr[0];
        }
        return m160900p(new C39769i(c39622bArr));
    }

    /* renamed from: S */
    public static C39622b m160886S(C39625e<? extends C39622b> c39625e, int i11, boolean z11) {
        m160894g0(c39625e);
        if (i11 >= 1) {
            return m160900p(new C39764h(c39625e, i11, z11));
        }
        throw new IllegalArgumentException("maxConcurrency > 0 required but it was " + i11);
    }

    /* renamed from: T */
    public static C39622b m160887T(Iterable<? extends C39622b> iterable) {
        m160894g0(iterable);
        return m160900p(new C39779k(iterable));
    }

    /* renamed from: U */
    public static C39622b m160888U(C39625e<? extends C39622b> c39625e) {
        return m160886S(c39625e, Integer.MAX_VALUE, true);
    }

    /* renamed from: W */
    public static C39622b m160890W(C39622b... c39622bArr) {
        m160894g0(c39622bArr);
        return m160900p(new C39774j(c39622bArr));
    }

    /* renamed from: a */
    public static C39622b m160892a(Iterable<? extends C39622b> iterable) {
        m160894g0(iterable);
        return m160900p(new d0(iterable));
    }

    /* renamed from: b */
    public static C39622b m160893b(C39622b... c39622bArr) {
        m160894g0(c39622bArr);
        if (c39622bArr.length == 0) {
            return m160895i();
        }
        if (c39622bArr.length == 1) {
            return c39622bArr[0];
        }
        return m160900p(new w(c39622bArr));
    }

    /* renamed from: g0 */
    public static <T> T m160894g0(T t11) {
        t11.getClass();
        return t11;
    }

    /* renamed from: k */
    public static C39622b m160896k(Iterable<? extends C39622b> iterable) {
        m160894g0(iterable);
        return m160900p(new CompletableOnSubscribeConcatIterable(iterable));
    }

    /* renamed from: m */
    public static C39622b m160898m(C39625e<? extends C39622b> c39625e, int i11) {
        m160894g0(c39625e);
        if (i11 >= 1) {
            return m160900p(new CompletableOnSubscribeConcat(c39625e, i11));
        }
        throw new IllegalArgumentException("prefetch > 0 required but it was " + i11);
    }

    /* renamed from: n */
    public static C39622b m160899n(C39622b... c39622bArr) {
        m160894g0(c39622bArr);
        if (c39622bArr.length == 0) {
            return m160895i();
        }
        if (c39622bArr.length == 1) {
            return c39622bArr[0];
        }
        return m160900p(new CompletableOnSubscribeConcatArray(c39622bArr));
    }

    /* renamed from: p */
    public static C39622b m160900p(j0 j0Var) {
        m160894g0(j0Var);
        try {
            return new C39622b(j0Var);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C33015c.m134136I(th2);
            throw m160871C0(th2);
        }
    }

    /* renamed from: q */
    public static C39622b m160901q(InterfaceCallableC39658n<? extends C39622b> interfaceCallableC39658n) {
        m160894g0(interfaceCallableC39658n);
        return m160900p(new e0(interfaceCallableC39658n));
    }

    /* renamed from: u */
    public static void m160902u(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    /* renamed from: z0 */
    public static C39622b m160903z0(long j11, TimeUnit timeUnit) {
        return m160870A0(j11, timeUnit, C33322c.m135075a());
    }

    /* renamed from: A */
    public final C39622b m160904A(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b) {
        return m160959z(interfaceC39646b, Actions.m161407a(), Actions.m161407a(), Actions.m161407a(), Actions.m161407a());
    }

    /* renamed from: B */
    public final C39622b m160905B(InterfaceC39645a interfaceC39645a) {
        return m160959z(Actions.m161407a(), new l(interfaceC39645a), interfaceC39645a, Actions.m161407a(), Actions.m161407a());
    }

    /* renamed from: B0 */
    public final <R> R m160906B0(InterfaceC39659o<? super C39622b, R> interfaceC39659o) {
        return interfaceC39659o.call(this);
    }

    /* renamed from: C */
    public final C39622b m160907C(InterfaceC39645a interfaceC39645a) {
        return m160959z(Actions.m161407a(), Actions.m161407a(), Actions.m161407a(), Actions.m161407a(), interfaceC39645a);
    }

    /* renamed from: E0 */
    public final <T> C39673i<T> m160909E0(InterfaceCallableC39658n<? extends T> interfaceCallableC39658n) {
        m160894g0(interfaceCallableC39658n);
        return C39673i.m161506n(new a0(interfaceCallableC39658n));
    }

    /* renamed from: F0 */
    public final <T> C39673i<T> m160910F0(T t11) {
        m160894g0(t11);
        return m160909E0(new b0(t11));
    }

    /* renamed from: G0 */
    public final void m160911G0(InterfaceC39624d interfaceC39624d) {
        m160894g0(interfaceC39624d);
        try {
            C33015c.m134131D(this, this.f143840a).call(interfaceC39624d);
        } catch (NullPointerException e11) {
            throw e11;
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            Throwable thM134129B = C33015c.m134129B(th2);
            C33015c.m134136I(thM134129B);
            throw m160871C0(thM134129B);
        }
    }

    /* renamed from: I0 */
    public final <T> void m160913I0(AbstractC39923l<T> abstractC39923l, boolean z11) {
        m160894g0(abstractC39923l);
        if (z11) {
            try {
                abstractC39923l.onStart();
            } catch (NullPointerException e11) {
                throw e11;
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                Throwable thM134139L = C33015c.m134139L(th2);
                C33015c.m134136I(thM134139L);
                throw m160871C0(thM134139L);
            }
        }
        m160911G0(new x(abstractC39923l));
        C33015c.m134141N(abstractC39923l);
    }

    /* renamed from: J0 */
    public final C39622b m160914J0(AbstractC39672h abstractC39672h) {
        m160894g0(abstractC39672h);
        return m160900p(new c0(abstractC39672h));
    }

    /* renamed from: M */
    public final Throwable m160916M(long j11, TimeUnit timeUnit) {
        m160894g0(timeUnit);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m160911G0(new n(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            return thArr[0];
        }
        try {
            if (countDownLatch.await(j11, timeUnit)) {
                return thArr[0];
            }
            C39630a.m161400c(new TimeoutException());
            return null;
        } catch (InterruptedException e11) {
            throw C39630a.m161400c(e11);
        }
    }

    /* renamed from: N */
    public final C39622b m160917N(k0 k0Var) {
        m160894g0(k0Var);
        return m160900p(new o(k0Var));
    }

    /* renamed from: X */
    public final C39622b m160918X(C39622b c39622b) {
        m160894g0(c39622b);
        return m160885R(this, c39622b);
    }

    /* renamed from: Z */
    public final C39622b m160919Z(AbstractC39672h abstractC39672h) {
        m160894g0(abstractC39672h);
        return m160900p(new p(abstractC39672h));
    }

    /* renamed from: a0 */
    public final C39622b m160920a0() {
        return m160921b0(UtilityFunctions.m162117b());
    }

    /* renamed from: b0 */
    public final C39622b m160921b0(InterfaceC39659o<? super Throwable, Boolean> interfaceC39659o) {
        m160894g0(interfaceC39659o);
        return m160900p(new q(interfaceC39659o));
    }

    /* renamed from: c */
    public final C39622b m160922c(C39622b c39622b) {
        m160894g0(c39622b);
        return m160893b(this, c39622b);
    }

    /* renamed from: c0 */
    public final C39622b m160923c0(InterfaceC39659o<? super Throwable, ? extends C39622b> interfaceC39659o) {
        m160894g0(interfaceC39659o);
        return m160900p(new r(interfaceC39659o));
    }

    /* renamed from: d */
    public final C39622b m160924d(C39622b c39622b) {
        return m160940o(c39622b);
    }

    /* renamed from: d0 */
    public final C39622b m160925d0() {
        return m160878J(m160908D0().m161297e4());
    }

    /* renamed from: e */
    public final <T> C39625e<T> m160926e(C39625e<T> c39625e) {
        m160894g0(c39625e);
        return c39625e.m161378w1(m160908D0());
    }

    /* renamed from: e0 */
    public final C39622b m160927e0(long j11) {
        return m160878J(m160908D0().m161303f4(j11));
    }

    /* renamed from: f */
    public final <T> C39673i<T> m160928f(C39673i<T> c39673i) {
        m160894g0(c39673i);
        return c39673i.m161542r(m160908D0());
    }

    /* renamed from: f0 */
    public final C39622b m160929f0(InterfaceC39659o<? super C39625e<? extends Void>, ? extends C39625e<?>> interfaceC39659o) {
        m160894g0(interfaceC39659o);
        return m160878J(m160908D0().m161318i4(interfaceC39659o));
    }

    /* renamed from: h */
    public final boolean m160931h(long j11, TimeUnit timeUnit) throws InterruptedException {
        Throwable th2;
        m160894g0(timeUnit);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Throwable[] thArr = new Throwable[1];
        m160911G0(new f(countDownLatch, thArr));
        if (countDownLatch.getCount() == 0) {
            Throwable th3 = thArr[0];
            if (th3 != null) {
                C39630a.m161400c(th3);
            }
            return true;
        }
        try {
            boolean zAwait = countDownLatch.await(j11, timeUnit);
            if (zAwait && (th2 = thArr[0]) != null) {
                C39630a.m161400c(th2);
            }
            return zAwait;
        } catch (InterruptedException e11) {
            throw C39630a.m161400c(e11);
        }
    }

    /* renamed from: h0 */
    public final C39622b m160932h0() {
        return m160878J(m160908D0().m161120A4());
    }

    /* renamed from: i0 */
    public final C39622b m160933i0(long j11) {
        return m160878J(m160908D0().m161124B4(j11));
    }

    /* renamed from: j */
    public final C39622b m160934j(l0 l0Var) {
        return (C39622b) m160906B0(l0Var);
    }

    /* renamed from: j0 */
    public final C39622b m160935j0(InterfaceC39660p<Integer, Throwable, Boolean> interfaceC39660p) {
        return m160878J(m160908D0().m161129C4(interfaceC39660p));
    }

    /* renamed from: k0 */
    public final C39622b m160936k0(InterfaceC39659o<? super C39625e<? extends Throwable>, ? extends C39625e<?>> interfaceC39659o) {
        return m160878J(m160908D0().m161136D4(interfaceC39659o));
    }

    /* renamed from: l0 */
    public final C39622b m160937l0(C39622b c39622b) {
        m160894g0(c39622b);
        return m160899n(c39622b, this);
    }

    /* renamed from: m0 */
    public final <T> C39625e<T> m160938m0(C39625e<T> c39625e) {
        m160894g0(c39625e);
        return m160908D0().m161336m5(c39625e);
    }

    /* renamed from: o */
    public final C39622b m160940o(C39622b c39622b) {
        m160894g0(c39622b);
        return m160899n(this, c39622b);
    }

    /* renamed from: o0 */
    public final InterfaceC39924m m160941o0(InterfaceC39645a interfaceC39645a) {
        m160894g0(interfaceC39645a);
        C39948c c39948c = new C39948c();
        m160911G0(new t(interfaceC39645a, c39948c));
        return c39948c;
    }

    /* renamed from: p0 */
    public final InterfaceC39924m m160942p0(InterfaceC39645a interfaceC39645a, InterfaceC39646b<? super Throwable> interfaceC39646b) {
        m160894g0(interfaceC39645a);
        m160894g0(interfaceC39646b);
        C39948c c39948c = new C39948c();
        m160911G0(new u(interfaceC39645a, c39948c, interfaceC39646b));
        return c39948c;
    }

    /* renamed from: r */
    public final C39622b m160944r(long j11, TimeUnit timeUnit) {
        return m160948t(j11, timeUnit, C33322c.m135075a(), false);
    }

    /* renamed from: r0 */
    public final <T> void m160945r0(AbstractC39923l<T> abstractC39923l) {
        abstractC39923l.onStart();
        if (!(abstractC39923l instanceof C32789e)) {
            abstractC39923l = new C32789e(abstractC39923l);
        }
        m160913I0(abstractC39923l, false);
    }

    /* renamed from: s0 */
    public final C39622b m160947s0(AbstractC39672h abstractC39672h) {
        m160894g0(abstractC39672h);
        return m160900p(new y(abstractC39672h));
    }

    /* renamed from: t */
    public final C39622b m160948t(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, boolean z11) {
        m160894g0(timeUnit);
        m160894g0(abstractC39672h);
        return m160900p(new g(abstractC39672h, j11, timeUnit, z11));
    }

    /* renamed from: u0 */
    public final C39622b m160950u0(long j11, TimeUnit timeUnit) {
        return m160958y0(j11, timeUnit, C33322c.m135075a(), null);
    }

    /* renamed from: v */
    public final C39622b m160951v(InterfaceC39645a interfaceC39645a) {
        return m160959z(Actions.m161407a(), Actions.m161407a(), Actions.m161407a(), interfaceC39645a, Actions.m161407a());
    }

    /* renamed from: v0 */
    public final C39622b m160952v0(long j11, TimeUnit timeUnit, C39622b c39622b) {
        m160894g0(c39622b);
        return m160958y0(j11, timeUnit, C33322c.m135075a(), c39622b);
    }

    /* renamed from: w */
    public final C39622b m160953w(InterfaceC39645a interfaceC39645a) {
        return m160959z(Actions.m161407a(), Actions.m161407a(), interfaceC39645a, Actions.m161407a(), Actions.m161407a());
    }

    /* renamed from: x0 */
    public final C39622b m160956x0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, C39622b c39622b) {
        m160894g0(c39622b);
        return m160958y0(j11, timeUnit, abstractC39672h, c39622b);
    }

    /* renamed from: y */
    public final C39622b m160957y(InterfaceC39646b<? super Throwable> interfaceC39646b) {
        return m160959z(Actions.m161407a(), interfaceC39646b, Actions.m161407a(), Actions.m161407a(), Actions.m161407a());
    }

    /* renamed from: y0 */
    public final C39622b m160958y0(long j11, TimeUnit timeUnit, AbstractC39672h abstractC39672h, C39622b c39622b) {
        m160894g0(timeUnit);
        m160894g0(abstractC39672h);
        return m160900p(new C39789m(this, j11, timeUnit, abstractC39672h, c39622b));
    }

    /* renamed from: z */
    public final C39622b m160959z(InterfaceC39646b<? super InterfaceC39924m> interfaceC39646b, InterfaceC39646b<? super Throwable> interfaceC39646b2, InterfaceC39645a interfaceC39645a, InterfaceC39645a interfaceC39645a2, InterfaceC39645a interfaceC39645a3) {
        m160894g0(interfaceC39646b);
        m160894g0(interfaceC39646b2);
        m160894g0(interfaceC39645a);
        m160894g0(interfaceC39645a2);
        m160894g0(interfaceC39645a3);
        return m160900p(new j(interfaceC39645a, interfaceC39645a2, interfaceC39646b2, interfaceC39646b, interfaceC39645a3));
    }

    /* renamed from: t0 */
    public final InterfaceC32785a<Void> m160949t0() {
        C3167a c3167aM5353J = C3167a.m5353J(Long.MAX_VALUE);
        m160945r0(c3167aM5353J);
        return c3167aM5353J;
    }
}
