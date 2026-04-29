package p336rx.observables;

import b90.InterfaceC2631a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import f90.C5874c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC6888g;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.functions.InterfaceC6863b;
import p336rx.functions.InterfaceC6864c;
import p336rx.functions.InterfaceC6865d;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6878q;
import p336rx.functions.InterfaceCallableC6875n;
import p336rx.internal.operators.BufferUntilSubscriber;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@InterfaceC2631a
/* renamed from: rx.observables.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7148a<S, T> implements C6842e.a<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$a */
    public static class a implements InterfaceC6878q<S, Long, InterfaceC6848f<C6842e<? extends T>>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6865d f22369a;

        public a(InterfaceC6865d interfaceC6865d) {
            this.f22369a = interfaceC6865d;
        }

        /* renamed from: f */
        public S m23825f(S s9, Long l9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22369a.mo22998h(s9, l9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s9;
        }

        @Override // p336rx.functions.InterfaceC6878q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Object mo22987h(Object obj, Long l9, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM23825f = m23825f(obj, l9, (InterfaceC6848f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM23825f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$b */
    public static class b implements InterfaceC6878q<S, Long, InterfaceC6848f<C6842e<? extends T>>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6865d f22370a;

        public b(InterfaceC6865d interfaceC6865d) {
            this.f22370a = interfaceC6865d;
        }

        /* renamed from: f */
        public S m23826f(S s9, Long l9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22370a.mo22998h(s9, l9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s9;
        }

        @Override // p336rx.functions.InterfaceC6878q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Object mo22987h(Object obj, Long l9, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM23826f = m23826f(obj, l9, (InterfaceC6848f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM23826f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$c */
    public static class c implements InterfaceC6878q<Void, Long, InterfaceC6848f<C6842e<? extends T>>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f22371a;

        public c(InterfaceC6864c interfaceC6864c) {
            this.f22371a = interfaceC6864c;
        }

        /* renamed from: f */
        public Void m23827f(Void r22, Long l9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22371a.mo23000j(l9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r22;
        }

        @Override // p336rx.functions.InterfaceC6878q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Void mo22987h(Void r12, Long l9, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23827f = m23827f(r12, l9, (InterfaceC6848f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23827f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$d */
    public static class d implements InterfaceC6878q<Void, Long, InterfaceC6848f<C6842e<? extends T>>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6864c f22372a;

        public d(InterfaceC6864c interfaceC6864c) {
            this.f22372a = interfaceC6864c;
        }

        /* renamed from: f */
        public Void m23828f(Void r12, Long l9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22372a.mo23000j(l9, interfaceC6848f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p336rx.functions.InterfaceC6878q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Void mo22987h(Void r12, Long l9, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM23828f = m23828f(r12, l9, (InterfaceC6848f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM23828f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$e */
    public static class e implements InterfaceC6863b<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6862a f22373a;

        public e(InterfaceC6862a interfaceC6862a) {
            this.f22373a = interfaceC6862a;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23829f(r12);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23829f(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f22373a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$f */
    public class f extends AbstractC7140l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC7140l f22374f;

        /* renamed from: g */
        public final /* synthetic */ i f22375g;

        public f(AbstractC7140l abstractC7140l, i iVar) {
            this.f22374f = abstractC7140l;
            this.f22375g = iVar;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22374f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22374f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22374f.onNext(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void setProducer(InterfaceC6888g interfaceC6888g) {
            this.f22375g.m23836f(interfaceC6888g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$g */
    public class g implements InterfaceC6876o<C6842e<T>, C6842e<T>> {
        public g() {
        }

        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<T> c6842eM23830f = m23830f((C6842e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM23830f;
        }

        /* renamed from: f */
        public C6842e<T> m23830f(C6842e<T> c6842e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6842e<T> c6842eM22729L3 = c6842e.m22729L3();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6842eM22729L3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$h */
    public static final class h<S, T> extends AbstractC7148a<S, T> {

        /* renamed from: a */
        public final InterfaceCallableC6875n<? extends S> f22378a;

        /* renamed from: b */
        public final InterfaceC6878q<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>, ? extends S> f22379b;

        /* renamed from: c */
        public final InterfaceC6863b<? super S> f22380c;

        public h(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6878q<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>, ? extends S> interfaceC6878q, InterfaceC6863b<? super S> interfaceC6863b) {
            this.f22378a = interfaceCallableC6875n;
            this.f22379b = interfaceC6878q;
            this.f22380c = interfaceC6863b;
        }

        @Override // p336rx.observables.AbstractC7148a
        /* renamed from: p */
        public S mo23822p() {
            InterfaceCallableC6875n<? extends S> interfaceCallableC6875n = this.f22378a;
            if (interfaceCallableC6875n == null) {
                return null;
            }
            return interfaceCallableC6875n.call();
        }

        @Override // p336rx.observables.AbstractC7148a
        /* renamed from: q */
        public S mo23823q(S s9, long j9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f) {
            return this.f22379b.mo22987h(s9, Long.valueOf(j9), interfaceC6848f);
        }

        @Override // p336rx.observables.AbstractC7148a
        /* renamed from: r */
        public void mo23824r(S s9) {
            InterfaceC6863b<? super S> interfaceC6863b = this.f22380c;
            if (interfaceC6863b != null) {
                interfaceC6863b.call(s9);
            }
        }

        @Override // p336rx.observables.AbstractC7148a, p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.m23821f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public h(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6878q<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>, ? extends S> interfaceC6878q) {
            this(interfaceCallableC6875n, interfaceC6878q, null);
        }

        public h(InterfaceC6878q<S, Long, InterfaceC6848f<C6842e<? extends T>>, S> interfaceC6878q, InterfaceC6863b<? super S> interfaceC6863b) {
            this(null, interfaceC6878q, interfaceC6863b);
        }

        public h(InterfaceC6878q<S, Long, InterfaceC6848f<C6842e<? extends T>>, S> interfaceC6878q) {
            this(null, interfaceC6878q, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$i */
    public static final class i<S, T> implements InterfaceC6888g, InterfaceC7141m, InterfaceC6848f<C6842e<? extends T>> {

        /* renamed from: b */
        public final AbstractC7148a<S, T> f22382b;

        /* renamed from: e */
        public boolean f22385e;

        /* renamed from: f */
        public boolean f22386f;

        /* renamed from: g */
        public S f22387g;

        /* renamed from: h */
        public final j<C6842e<T>> f22388h;

        /* renamed from: i */
        public boolean f22389i;

        /* renamed from: j */
        public List<Long> f22390j;

        /* renamed from: k */
        public InterfaceC6888g f22391k;

        /* renamed from: l */
        public long f22392l;

        /* renamed from: d */
        public final C7164b f22384d = new C7164b();

        /* renamed from: c */
        public final C5819f<C6842e<? extends T>> f22383c = new C5819f<>(this);

        /* renamed from: a */
        public final AtomicBoolean f22381a = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.observables.a$i$a */
        public class a extends AbstractC7140l<T> {

            /* renamed from: f */
            public long f22393f;

            /* renamed from: g */
            public final /* synthetic */ long f22394g;

            /* renamed from: h */
            public final /* synthetic */ BufferUntilSubscriber f22395h;

            public a(long j9, BufferUntilSubscriber bufferUntilSubscriber) {
                this.f22394g = j9;
                this.f22395h = bufferUntilSubscriber;
                this.f22393f = j9;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f22395h.onCompleted();
                long j9 = this.f22393f;
                if (j9 > 0) {
                    i.this.m23835e(j9);
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f22395h.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) {
                this.f22393f--;
                this.f22395h.onNext(t9);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.observables.a$i$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC7140l f22397a;

            public b(AbstractC7140l abstractC7140l) {
                this.f22397a = abstractC7140l;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                i.this.f22384d.m23959e(this.f22397a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public void m23831a() {
            this.f22384d.unsubscribe();
            try {
                this.f22382b.mo23824r(this.f22387g);
            } catch (Throwable th) {
                m23832b(th);
            }
        }

        /* renamed from: b */
        public final void m23832b(Throwable th) {
            if (this.f22385e) {
                C5874c.m19755I(th);
                return;
            }
            this.f22385e = true;
            this.f22388h.onError(th);
            m23831a();
        }

        /* renamed from: c */
        public void m23833c(long j9) {
            this.f22387g = this.f22382b.mo23823q(this.f22387g, j9, this.f22383c);
        }

        @Override // p336rx.InterfaceC6848f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(C6842e<? extends T> c6842e) {
            if (this.f22386f) {
                throw new IllegalStateException("onNext called multiple times!");
            }
            this.f22386f = true;
            if (this.f22385e) {
                return;
            }
            m23837g(c6842e);
        }

        /* renamed from: e */
        public void m23835e(long j9) {
            if (j9 == 0) {
                return;
            }
            if (j9 < 0) {
                throw new IllegalStateException("Request can't be negative! " + j9);
            }
            synchronized (this) {
                try {
                    if (this.f22389i) {
                        List arrayList = this.f22390j;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.f22390j = arrayList;
                        }
                        arrayList.add(Long.valueOf(j9));
                        return;
                    }
                    this.f22389i = true;
                    if (m23838h(j9)) {
                        return;
                    }
                    while (true) {
                        synchronized (this) {
                            try {
                                List<Long> list = this.f22390j;
                                if (list == null) {
                                    this.f22389i = false;
                                    return;
                                }
                                this.f22390j = null;
                                Iterator<Long> it = list.iterator();
                                while (it.hasNext()) {
                                    if (m23838h(it.next().longValue())) {
                                        return;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                } finally {
                }
            }
        }

        /* renamed from: f */
        public void m23836f(InterfaceC6888g interfaceC6888g) {
            if (this.f22391k != null) {
                throw new IllegalStateException("setConcatProducer may be called at most once!");
            }
            this.f22391k = interfaceC6888g;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22381a.get();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f22385e) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.f22385e = true;
            this.f22388h.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (this.f22385e) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.f22385e = true;
            this.f22388h.onError(th);
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            boolean z9;
            if (j9 == 0) {
                return;
            }
            if (j9 < 0) {
                throw new IllegalStateException("Request can't be negative! " + j9);
            }
            synchronized (this) {
                try {
                    z9 = true;
                    if (this.f22389i) {
                        List arrayList = this.f22390j;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.f22390j = arrayList;
                        }
                        arrayList.add(Long.valueOf(j9));
                    } else {
                        this.f22389i = true;
                        z9 = false;
                    }
                } finally {
                }
            }
            this.f22391k.request(j9);
            if (z9 || m23838h(j9)) {
                return;
            }
            while (true) {
                synchronized (this) {
                    try {
                        List<Long> list = this.f22390j;
                        if (list == null) {
                            this.f22389i = false;
                            return;
                        }
                        this.f22390j = null;
                        Iterator<Long> it = list.iterator();
                        while (it.hasNext()) {
                            if (m23838h(it.next().longValue())) {
                                return;
                            }
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (this.f22381a.compareAndSet(false, true)) {
                synchronized (this) {
                    try {
                        if (!this.f22389i) {
                            this.f22389i = true;
                            m23831a();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            this.f22390j = arrayList;
                            arrayList.add(0L);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public i(AbstractC7148a<S, T> abstractC7148a, S s9, j<C6842e<T>> jVar) {
            this.f22382b = abstractC7148a;
            this.f22387g = s9;
            this.f22388h = jVar;
        }

        /* renamed from: g */
        public final void m23837g(C6842e<? extends T> c6842e) {
            BufferUntilSubscriber bufferUntilSubscriberM23121w7 = BufferUntilSubscriber.m23121w7();
            a aVar = new a(this.f22392l, bufferUntilSubscriberM23121w7);
            this.f22384d.m23955a(aVar);
            c6842e.m22732M1(new b(aVar)).m22902p5(aVar);
            this.f22388h.onNext(bufferUntilSubscriberM23121w7);
        }

        /* renamed from: h */
        public boolean m23838h(long j9) {
            if (isUnsubscribed()) {
                m23831a();
                return true;
            }
            try {
                this.f22386f = false;
                this.f22392l = j9;
                m23833c(j9);
                if (!this.f22385e || this.f22384d.m23958d()) {
                    if (!isUnsubscribed()) {
                        if (this.f22386f) {
                            return false;
                        }
                        m23832b(new IllegalStateException("No events emitted!"));
                        return true;
                    }
                }
                m23831a();
                return true;
            } catch (Throwable th) {
                m23832b(th);
                return true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$j */
    public static final class j<T> extends C6842e<T> implements InterfaceC6848f<T> {

        /* renamed from: b */
        public final a<T> f22399b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.observables.a$j$a */
        public static final class a<T> implements C6842e.a<T> {

            /* renamed from: a */
            public AbstractC7140l<? super T> f22400a;

            @Override // p336rx.functions.InterfaceC6863b
            public /* bridge */ /* synthetic */ void call(Object obj) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m23840f((AbstractC7140l) obj);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m23840f(AbstractC7140l<? super T> abstractC7140l) {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (this) {
                    try {
                        if (this.f22400a == null) {
                            this.f22400a = abstractC7140l;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            abstractC7140l.onError(new IllegalStateException("There can be only one subscriber"));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    } catch (Throwable th) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th;
                    }
                }
            }
        }

        /* renamed from: u7 */
        public static <T> j<T> m23839u7() {
            return new j<>(new a());
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22399b.f22400a.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22399b.f22400a.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            this.f22399b.f22400a.onNext(t9);
        }

        public j(a<T> aVar) {
            super(aVar);
            this.f22399b = aVar;
        }
    }

    /* renamed from: p */
    public abstract S mo23822p();

    /* renamed from: q */
    public abstract S mo23823q(S s9, long j9, InterfaceC6848f<C6842e<? extends T>> interfaceC6848f);

    /* renamed from: g */
    public static <S, T> AbstractC7148a<S, T> m23815g(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6865d<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>> interfaceC6865d) {
        return new h(interfaceCallableC6875n, new a(interfaceC6865d));
    }

    /* renamed from: k */
    public static <S, T> AbstractC7148a<S, T> m23816k(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6865d<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>> interfaceC6865d, InterfaceC6863b<? super S> interfaceC6863b) {
        return new h(interfaceCallableC6875n, new b(interfaceC6865d), interfaceC6863b);
    }

    /* renamed from: l */
    public static <S, T> AbstractC7148a<S, T> m23817l(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6878q<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>, ? extends S> interfaceC6878q) {
        return new h(interfaceCallableC6875n, interfaceC6878q);
    }

    /* renamed from: m */
    public static <S, T> AbstractC7148a<S, T> m23818m(InterfaceCallableC6875n<? extends S> interfaceCallableC6875n, InterfaceC6878q<? super S, Long, ? super InterfaceC6848f<C6842e<? extends T>>, ? extends S> interfaceC6878q, InterfaceC6863b<? super S> interfaceC6863b) {
        return new h(interfaceCallableC6875n, interfaceC6878q, interfaceC6863b);
    }

    /* renamed from: n */
    public static <T> AbstractC7148a<Void, T> m23819n(InterfaceC6864c<Long, ? super InterfaceC6848f<C6842e<? extends T>>> interfaceC6864c) {
        return new h(new c(interfaceC6864c));
    }

    /* renamed from: o */
    public static <T> AbstractC7148a<Void, T> m23820o(InterfaceC6864c<Long, ? super InterfaceC6848f<C6842e<? extends T>>> interfaceC6864c, InterfaceC6862a interfaceC6862a) {
        return new h(new d(interfaceC6864c), new e(interfaceC6862a));
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23821f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public final void m23821f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            S sMo23822p = mo23822p();
            j jVarM23839u7 = j.m23839u7();
            i iVar = new i(this, sMo23822p, jVarM23839u7);
            f fVar = new f(abstractC7140l, iVar);
            jVarM23839u7.m22729L3().m22795X0(new g()).m22711H6(fVar);
            abstractC7140l.m23799l(fVar);
            abstractC7140l.m23799l(iVar);
            abstractC7140l.setProducer(iVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            abstractC7140l.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: r */
    public void mo23824r(S s9) {
    }
}
