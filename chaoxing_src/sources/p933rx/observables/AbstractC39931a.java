package p933rx.observables;

import b90.InterfaceC2931a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import f90.C33015c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39671g;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.functions.InterfaceC39646b;
import p933rx.functions.InterfaceC39647c;
import p933rx.functions.InterfaceC39648d;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39661q;
import p933rx.functions.InterfaceCallableC39658n;
import p933rx.internal.operators.BufferUntilSubscriber;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@InterfaceC2931a
/* renamed from: rx.observables.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39931a<S, T> implements C39625e.a<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$a */
    public static class a implements InterfaceC39661q<S, Long, InterfaceC39631f<C39625e<? extends T>>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39648d f145593a;

        public a(InterfaceC39648d interfaceC39648d) {
            this.f145593a = interfaceC39648d;
        }

        /* renamed from: f */
        public S m162271f(S s11, Long l11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145593a.mo161444h(s11, l11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s11;
        }

        @Override // p933rx.functions.InterfaceC39661q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Object mo161433h(Object obj, Long l11, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM162271f = m162271f(obj, l11, (InterfaceC39631f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM162271f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$b */
    public static class b implements InterfaceC39661q<S, Long, InterfaceC39631f<C39625e<? extends T>>, S> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39648d f145594a;

        public b(InterfaceC39648d interfaceC39648d) {
            this.f145594a = interfaceC39648d;
        }

        /* renamed from: f */
        public S m162272f(S s11, Long l11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145594a.mo161444h(s11, l11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return s11;
        }

        @Override // p933rx.functions.InterfaceC39661q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Object mo161433h(Object obj, Long l11, Object obj2) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Object objM162272f = m162272f(obj, l11, (InterfaceC39631f) obj2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return objM162272f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$c */
    public static class c implements InterfaceC39661q<Void, Long, InterfaceC39631f<C39625e<? extends T>>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f145595a;

        public c(InterfaceC39647c interfaceC39647c) {
            this.f145595a = interfaceC39647c;
        }

        /* renamed from: f */
        public Void m162273f(Void r22, Long l11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145595a.mo161446j(l11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return r22;
        }

        @Override // p933rx.functions.InterfaceC39661q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Void mo161433h(Void r12, Long l11, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM162273f = m162273f(r12, l11, (InterfaceC39631f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM162273f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$d */
    public static class d implements InterfaceC39661q<Void, Long, InterfaceC39631f<C39625e<? extends T>>, Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39647c f145596a;

        public d(InterfaceC39647c interfaceC39647c) {
            this.f145596a = interfaceC39647c;
        }

        /* renamed from: f */
        public Void m162274f(Void r12, Long l11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145596a.mo161446j(l11, interfaceC39631f);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p933rx.functions.InterfaceC39661q
        /* renamed from: h */
        public /* bridge */ /* synthetic */ Void mo161433h(Void r12, Long l11, Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM162274f = m162274f(r12, l11, (InterfaceC39631f) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM162274f;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$e */
    public static class e implements InterfaceC39646b<Void> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39645a f145597a;

        public e(InterfaceC39645a interfaceC39645a) {
            this.f145597a = interfaceC39645a;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m162275f(r12);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m162275f(Void r12) {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.f145597a.call();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$f */
    public class f extends AbstractC39923l<T> {

        /* renamed from: f */
        public final /* synthetic */ AbstractC39923l f145598f;

        /* renamed from: g */
        public final /* synthetic */ i f145599g;

        public f(AbstractC39923l abstractC39923l, i iVar) {
            this.f145598f = abstractC39923l;
            this.f145599g = iVar;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145598f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145598f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145598f.onNext(t11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void setProducer(InterfaceC39671g interfaceC39671g) {
            this.f145599g.m162282f(interfaceC39671g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$g */
    public class g implements InterfaceC39659o<C39625e<T>, C39625e<T>> {
        public g() {
        }

        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<T> c39625eM162276f = m162276f((C39625e) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM162276f;
        }

        /* renamed from: f */
        public C39625e<T> m162276f(C39625e<T> c39625e) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39625e<T> c39625eM161175L3 = c39625e.m161175L3();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39625eM161175L3;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.observables.a$h */
    public static final class h<S, T> extends AbstractC39931a<S, T> {

        /* renamed from: a */
        public final InterfaceCallableC39658n<? extends S> f145602a;

        /* renamed from: b */
        public final InterfaceC39661q<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>, ? extends S> f145603b;

        /* renamed from: c */
        public final InterfaceC39646b<? super S> f145604c;

        public h(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39661q<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>, ? extends S> interfaceC39661q, InterfaceC39646b<? super S> interfaceC39646b) {
            this.f145602a = interfaceCallableC39658n;
            this.f145603b = interfaceC39661q;
            this.f145604c = interfaceC39646b;
        }

        @Override // p933rx.observables.AbstractC39931a
        /* renamed from: p */
        public S mo162268p() {
            InterfaceCallableC39658n<? extends S> interfaceCallableC39658n = this.f145602a;
            if (interfaceCallableC39658n == null) {
                return null;
            }
            return interfaceCallableC39658n.call();
        }

        @Override // p933rx.observables.AbstractC39931a
        /* renamed from: q */
        public S mo162269q(S s11, long j11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f) {
            return this.f145603b.mo161433h(s11, Long.valueOf(j11), interfaceC39631f);
        }

        @Override // p933rx.observables.AbstractC39931a
        /* renamed from: r */
        public void mo162270r(S s11) {
            InterfaceC39646b<? super S> interfaceC39646b = this.f145604c;
            if (interfaceC39646b != null) {
                interfaceC39646b.call(s11);
            }
        }

        @Override // p933rx.observables.AbstractC39931a, p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.m162267f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public h(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39661q<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>, ? extends S> interfaceC39661q) {
            this(interfaceCallableC39658n, interfaceC39661q, null);
        }

        public h(InterfaceC39661q<S, Long, InterfaceC39631f<C39625e<? extends T>>, S> interfaceC39661q, InterfaceC39646b<? super S> interfaceC39646b) {
            this(null, interfaceC39661q, interfaceC39646b);
        }

        public h(InterfaceC39661q<S, Long, InterfaceC39631f<C39625e<? extends T>>, S> interfaceC39661q) {
            this(null, interfaceC39661q, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$i */
    public static final class i<S, T> implements InterfaceC39671g, InterfaceC39924m, InterfaceC39631f<C39625e<? extends T>> {

        /* renamed from: b */
        public final AbstractC39931a<S, T> f145606b;

        /* renamed from: e */
        public boolean f145609e;

        /* renamed from: f */
        public boolean f145610f;

        /* renamed from: g */
        public S f145611g;

        /* renamed from: h */
        public final j<C39625e<T>> f145612h;

        /* renamed from: i */
        public boolean f145613i;

        /* renamed from: j */
        public List<Long> f145614j;

        /* renamed from: k */
        public InterfaceC39671g f145615k;

        /* renamed from: l */
        public long f145616l;

        /* renamed from: d */
        public final C39947b f145608d = new C39947b();

        /* renamed from: c */
        public final C32790f<C39625e<? extends T>> f145607c = new C32790f<>(this);

        /* renamed from: a */
        public final AtomicBoolean f145605a = new AtomicBoolean();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.observables.a$i$a */
        public class a extends AbstractC39923l<T> {

            /* renamed from: f */
            public long f145617f;

            /* renamed from: g */
            public final /* synthetic */ long f145618g;

            /* renamed from: h */
            public final /* synthetic */ BufferUntilSubscriber f145619h;

            public a(long j11, BufferUntilSubscriber bufferUntilSubscriber) {
                this.f145618g = j11;
                this.f145619h = bufferUntilSubscriber;
                this.f145617f = j11;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f145619h.onCompleted();
                long j11 = this.f145617f;
                if (j11 > 0) {
                    i.this.m162281e(j11);
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f145619h.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) {
                this.f145617f--;
                this.f145619h.onNext(t11);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.observables.a$i$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ AbstractC39923l f145621a;

            public b(AbstractC39923l abstractC39923l) {
                this.f145621a = abstractC39923l;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                i.this.f145608d.m162405e(this.f145621a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: a */
        public void m162277a() {
            this.f145608d.unsubscribe();
            try {
                this.f145606b.mo162270r(this.f145611g);
            } catch (Throwable th2) {
                m162278b(th2);
            }
        }

        /* renamed from: b */
        public final void m162278b(Throwable th2) {
            if (this.f145609e) {
                C33015c.m134136I(th2);
                return;
            }
            this.f145609e = true;
            this.f145612h.onError(th2);
            m162277a();
        }

        /* renamed from: c */
        public void m162279c(long j11) {
            this.f145611g = this.f145606b.mo162269q(this.f145611g, j11, this.f145607c);
        }

        @Override // p933rx.InterfaceC39631f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(C39625e<? extends T> c39625e) {
            if (this.f145610f) {
                throw new IllegalStateException("onNext called multiple times!");
            }
            this.f145610f = true;
            if (this.f145609e) {
                return;
            }
            m162283g(c39625e);
        }

        /* renamed from: e */
        public void m162281e(long j11) {
            if (j11 == 0) {
                return;
            }
            if (j11 < 0) {
                throw new IllegalStateException("Request can't be negative! " + j11);
            }
            synchronized (this) {
                try {
                    if (this.f145613i) {
                        List arrayList = this.f145614j;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.f145614j = arrayList;
                        }
                        arrayList.add(Long.valueOf(j11));
                        return;
                    }
                    this.f145613i = true;
                    if (m162284h(j11)) {
                        return;
                    }
                    while (true) {
                        synchronized (this) {
                            try {
                                List<Long> list = this.f145614j;
                                if (list == null) {
                                    this.f145613i = false;
                                    return;
                                }
                                this.f145614j = null;
                                Iterator<Long> it = list.iterator();
                                while (it.hasNext()) {
                                    if (m162284h(it.next().longValue())) {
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
        public void m162282f(InterfaceC39671g interfaceC39671g) {
            if (this.f145615k != null) {
                throw new IllegalStateException("setConcatProducer may be called at most once!");
            }
            this.f145615k = interfaceC39671g;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145605a.get();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (this.f145609e) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.f145609e = true;
            this.f145612h.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (this.f145609e) {
                throw new IllegalStateException("Terminal event already emitted.");
            }
            this.f145609e = true;
            this.f145612h.onError(th2);
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            boolean z11;
            if (j11 == 0) {
                return;
            }
            if (j11 < 0) {
                throw new IllegalStateException("Request can't be negative! " + j11);
            }
            synchronized (this) {
                try {
                    z11 = true;
                    if (this.f145613i) {
                        List arrayList = this.f145614j;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.f145614j = arrayList;
                        }
                        arrayList.add(Long.valueOf(j11));
                    } else {
                        this.f145613i = true;
                        z11 = false;
                    }
                } finally {
                }
            }
            this.f145615k.request(j11);
            if (z11 || m162284h(j11)) {
                return;
            }
            while (true) {
                synchronized (this) {
                    try {
                        List<Long> list = this.f145614j;
                        if (list == null) {
                            this.f145613i = false;
                            return;
                        }
                        this.f145614j = null;
                        Iterator<Long> it = list.iterator();
                        while (it.hasNext()) {
                            if (m162284h(it.next().longValue())) {
                                return;
                            }
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (this.f145605a.compareAndSet(false, true)) {
                synchronized (this) {
                    try {
                        if (!this.f145613i) {
                            this.f145613i = true;
                            m162277a();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            this.f145614j = arrayList;
                            arrayList.add(0L);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public i(AbstractC39931a<S, T> abstractC39931a, S s11, j<C39625e<T>> jVar) {
            this.f145606b = abstractC39931a;
            this.f145611g = s11;
            this.f145612h = jVar;
        }

        /* renamed from: g */
        public final void m162283g(C39625e<? extends T> c39625e) {
            BufferUntilSubscriber bufferUntilSubscriberM161567w7 = BufferUntilSubscriber.m161567w7();
            a aVar = new a(this.f145616l, bufferUntilSubscriberM161567w7);
            this.f145608d.m162401a(aVar);
            c39625e.m161178M1(new b(aVar)).m161348p5(aVar);
            this.f145612h.onNext(bufferUntilSubscriberM161567w7);
        }

        /* renamed from: h */
        public boolean m162284h(long j11) {
            if (isUnsubscribed()) {
                m162277a();
                return true;
            }
            try {
                this.f145610f = false;
                this.f145616l = j11;
                m162279c(j11);
                if (!this.f145609e || this.f145608d.m162404d()) {
                    if (!isUnsubscribed()) {
                        if (this.f145610f) {
                            return false;
                        }
                        m162278b(new IllegalStateException("No events emitted!"));
                        return true;
                    }
                }
                m162277a();
                return true;
            } catch (Throwable th2) {
                m162278b(th2);
                return true;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.observables.a$j */
    public static final class j<T> extends C39625e<T> implements InterfaceC39631f<T> {

        /* renamed from: b */
        public final a<T> f145623b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.observables.a$j$a */
        public static final class a<T> implements C39625e.a<T> {

            /* renamed from: a */
            public AbstractC39923l<? super T> f145624a;

            @Override // p933rx.functions.InterfaceC39646b
            public /* bridge */ /* synthetic */ void call(Object obj) {
                NBSRunnableInstrumentation.preRunMethod(this);
                m162286f((AbstractC39923l) obj);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: f */
            public void m162286f(AbstractC39923l<? super T> abstractC39923l) {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (this) {
                    try {
                        if (this.f145624a == null) {
                            this.f145624a = abstractC39923l;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            abstractC39923l.onError(new IllegalStateException("There can be only one subscriber"));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }
        }

        /* renamed from: u7 */
        public static <T> j<T> m162285u7() {
            return new j<>(new a());
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145623b.f145624a.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145623b.f145624a.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f145623b.f145624a.onNext(t11);
        }

        public j(a<T> aVar) {
            super(aVar);
            this.f145623b = aVar;
        }
    }

    /* renamed from: p */
    public abstract S mo162268p();

    /* renamed from: q */
    public abstract S mo162269q(S s11, long j11, InterfaceC39631f<C39625e<? extends T>> interfaceC39631f);

    /* renamed from: g */
    public static <S, T> AbstractC39931a<S, T> m162261g(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39648d<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>> interfaceC39648d) {
        return new h(interfaceCallableC39658n, new a(interfaceC39648d));
    }

    /* renamed from: k */
    public static <S, T> AbstractC39931a<S, T> m162262k(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39648d<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>> interfaceC39648d, InterfaceC39646b<? super S> interfaceC39646b) {
        return new h(interfaceCallableC39658n, new b(interfaceC39648d), interfaceC39646b);
    }

    /* renamed from: l */
    public static <S, T> AbstractC39931a<S, T> m162263l(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39661q<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>, ? extends S> interfaceC39661q) {
        return new h(interfaceCallableC39658n, interfaceC39661q);
    }

    /* renamed from: m */
    public static <S, T> AbstractC39931a<S, T> m162264m(InterfaceCallableC39658n<? extends S> interfaceCallableC39658n, InterfaceC39661q<? super S, Long, ? super InterfaceC39631f<C39625e<? extends T>>, ? extends S> interfaceC39661q, InterfaceC39646b<? super S> interfaceC39646b) {
        return new h(interfaceCallableC39658n, interfaceC39661q, interfaceC39646b);
    }

    /* renamed from: n */
    public static <T> AbstractC39931a<Void, T> m162265n(InterfaceC39647c<Long, ? super InterfaceC39631f<C39625e<? extends T>>> interfaceC39647c) {
        return new h(new c(interfaceC39647c));
    }

    /* renamed from: o */
    public static <T> AbstractC39931a<Void, T> m162266o(InterfaceC39647c<Long, ? super InterfaceC39631f<C39625e<? extends T>>> interfaceC39647c, InterfaceC39645a interfaceC39645a) {
        return new h(new d(interfaceC39647c), new e(interfaceC39645a));
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m162267f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public final void m162267f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            S sMo162268p = mo162268p();
            j jVarM162285u7 = j.m162285u7();
            i iVar = new i(this, sMo162268p, jVarM162285u7);
            f fVar = new f(abstractC39923l, iVar);
            jVarM162285u7.m161175L3().m161241X0(new g()).m161157H6(fVar);
            abstractC39923l.m162245l(fVar);
            abstractC39923l.m162245l(iVar);
            abstractC39923l.setProducer(iVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            abstractC39923l.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: r */
    public void mo162270r(S s11) {
    }
}
