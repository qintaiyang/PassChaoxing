package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import e90.C32791g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.functions.InterfaceC39645a;
import p933rx.subjects.UnicastSubject;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39857z2<T> implements C39625e.b<C39625e<T>, T> {

    /* renamed from: f */
    public static final Object f145320f = new Object();

    /* renamed from: a */
    public final long f145321a;

    /* renamed from: b */
    public final long f145322b;

    /* renamed from: c */
    public final TimeUnit f145323c;

    /* renamed from: d */
    public final AbstractC39672h f145324d;

    /* renamed from: e */
    public final int f145325e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$b */
    public final class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f145329f;

        /* renamed from: g */
        public final AbstractC39672h.a f145330g;

        /* renamed from: i */
        public List<Object> f145332i;

        /* renamed from: j */
        public boolean f145333j;

        /* renamed from: h */
        public final Object f145331h = new Object();

        /* renamed from: k */
        public volatile d<T> f145334k = d.m162061c();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$b$a */
        public class a implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ C39857z2 f145336a;

            public a(C39857z2 c39857z2) {
                this.f145336a = c39857z2;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.f145334k.f145349a == null) {
                    b.this.unsubscribe();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$b$b, reason: collision with other inner class name */
        public class C42312b implements InterfaceC39645a {
            public C42312b() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m162054T();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x003d, code lost:
        
            return true;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: K */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m162051K(List<Object> list) {
            if (list == null) {
                return true;
            }
            Iterator<Object> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next == C39857z2.f145320f) {
                    if (!m162055U()) {
                        return false;
                    }
                } else {
                    if (NotificationLite.m161593g(next)) {
                        m162053S(NotificationLite.m161590d(next));
                        break;
                    }
                    if (NotificationLite.m161592f(next)) {
                        m162050J();
                        break;
                    }
                    if (!m162052Q(next)) {
                        return false;
                    }
                }
            }
        }

        public b(AbstractC39923l<? super C39625e<T>> abstractC39923l, AbstractC39672h.a aVar) {
            this.f145329f = new C32791g(abstractC39923l);
            this.f145330g = aVar;
            abstractC39923l.m162245l(C39950e.m162410a(new a(C39857z2.this)));
        }

        /* renamed from: J */
        public void m162050J() {
            InterfaceC39631f<T> interfaceC39631f = this.f145334k.f145349a;
            this.f145334k = this.f145334k.m162062a();
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            this.f145329f.onCompleted();
            unsubscribe();
        }

        /* renamed from: Q */
        public boolean m162052Q(T t11) {
            d<T> dVarM162064d;
            d<T> dVar = this.f145334k;
            if (dVar.f145349a == null) {
                if (!m162055U()) {
                    return false;
                }
                dVar = this.f145334k;
            }
            dVar.f145349a.onNext(t11);
            if (dVar.f145351c == C39857z2.this.f145325e - 1) {
                dVar.f145349a.onCompleted();
                dVarM162064d = dVar.m162062a();
            } else {
                dVarM162064d = dVar.m162064d();
            }
            this.f145334k = dVarM162064d;
            return true;
        }

        /* renamed from: S */
        public void m162053S(Throwable th2) {
            InterfaceC39631f<T> interfaceC39631f = this.f145334k.f145349a;
            this.f145334k = this.f145334k.m162062a();
            if (interfaceC39631f != null) {
                interfaceC39631f.onError(th2);
            }
            this.f145329f.onError(th2);
            unsubscribe();
        }

        /* renamed from: T */
        public void m162054T() throws Throwable {
            boolean z11;
            List<Object> list;
            synchronized (this.f145331h) {
                try {
                    if (this.f145333j) {
                        if (this.f145332i == null) {
                            this.f145332i = new ArrayList();
                        }
                        this.f145332i.add(C39857z2.f145320f);
                        return;
                    }
                    boolean z12 = true;
                    this.f145333j = true;
                    try {
                        if (!m162055U()) {
                            synchronized (this.f145331h) {
                                this.f145333j = false;
                            }
                            return;
                        }
                        do {
                            try {
                                synchronized (this.f145331h) {
                                    try {
                                        list = this.f145332i;
                                        if (list == null) {
                                            this.f145333j = false;
                                            return;
                                        }
                                        this.f145332i = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z12 = false;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                z11 = z12;
                                th = th4;
                                if (z11) {
                                    throw th;
                                }
                                synchronized (this.f145331h) {
                                    this.f145333j = false;
                                }
                                throw th;
                            }
                        } while (m162051K(list));
                        synchronized (this.f145331h) {
                            this.f145333j = false;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z11 = false;
                    }
                } finally {
                }
            }
        }

        /* renamed from: U */
        public boolean m162055U() {
            InterfaceC39631f<T> interfaceC39631f = this.f145334k.f145349a;
            if (interfaceC39631f != null) {
                interfaceC39631f.onCompleted();
            }
            if (this.f145329f.isUnsubscribed()) {
                this.f145334k = this.f145334k.m162062a();
                unsubscribe();
                return false;
            }
            UnicastSubject unicastSubjectM162359w7 = UnicastSubject.m162359w7();
            this.f145334k = this.f145334k.m162063b(unicastSubjectM162359w7, unicastSubjectM162359w7);
            this.f145329f.onNext(unicastSubjectM162359w7);
            return true;
        }

        /* renamed from: V */
        public void m162056V() {
            AbstractC39672h.a aVar = this.f145330g;
            C42312b c42312b = new C42312b();
            C39857z2 c39857z2 = C39857z2.this;
            aVar.schedulePeriodically(c42312b, 0L, c39857z2.f145321a, c39857z2.f145323c);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            synchronized (this.f145331h) {
                try {
                    if (this.f145333j) {
                        if (this.f145332i == null) {
                            this.f145332i = new ArrayList();
                        }
                        this.f145332i.add(NotificationLite.m161588b());
                        return;
                    }
                    List<Object> list = this.f145332i;
                    this.f145332i = null;
                    this.f145333j = true;
                    try {
                        m162051K(list);
                        m162050J();
                    } catch (Throwable th2) {
                        m162053S(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this.f145331h) {
                try {
                    if (this.f145333j) {
                        this.f145332i = Collections.singletonList(NotificationLite.m161589c(th2));
                        return;
                    }
                    this.f145332i = null;
                    this.f145333j = true;
                    m162053S(th2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) throws Throwable {
            List<Object> list;
            synchronized (this.f145331h) {
                try {
                    if (this.f145333j) {
                        if (this.f145332i == null) {
                            this.f145332i = new ArrayList();
                        }
                        this.f145332i.add(t11);
                        return;
                    }
                    boolean z11 = true;
                    this.f145333j = true;
                    try {
                        if (!m162052Q(t11)) {
                            synchronized (this.f145331h) {
                                this.f145333j = false;
                            }
                            return;
                        }
                        do {
                            try {
                                synchronized (this.f145331h) {
                                    try {
                                        list = this.f145332i;
                                        if (list == null) {
                                            this.f145333j = false;
                                            return;
                                        }
                                        this.f145332i = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z11 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            if (!z11) {
                                                synchronized (this.f145331h) {
                                                    this.f145333j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } while (m162051K(list));
                        synchronized (this.f145331h) {
                            this.f145333j = false;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z11 = false;
                    }
                } finally {
                }
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$c */
    public final class c extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f145339f;

        /* renamed from: g */
        public final AbstractC39672h.a f145340g;

        /* renamed from: h */
        public final Object f145341h;

        /* renamed from: i */
        public final List<a<T>> f145342i;

        /* renamed from: j */
        public boolean f145343j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$c$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.m162059Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$c$b */
        public class b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ a f145346a;

            public b(a aVar) {
                this.f145346a = aVar;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.m162060S(this.f145346a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(AbstractC39923l<? super C39625e<T>> abstractC39923l, AbstractC39672h.a aVar) {
            super(abstractC39923l);
            this.f145339f = abstractC39923l;
            this.f145340g = aVar;
            this.f145341h = new Object();
            this.f145342i = new LinkedList();
        }

        /* renamed from: K */
        public void m162058K() {
            AbstractC39672h.a aVar = this.f145340g;
            a aVar2 = new a();
            C39857z2 c39857z2 = C39857z2.this;
            long j11 = c39857z2.f145322b;
            aVar.schedulePeriodically(aVar2, j11, j11, c39857z2.f145323c);
        }

        /* renamed from: S */
        public void m162060S(a<T> aVar) {
            boolean z11;
            synchronized (this.f145341h) {
                try {
                    if (this.f145343j) {
                        return;
                    }
                    Iterator<a<T>> it = this.f145342i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        } else if (it.next() == aVar) {
                            it.remove();
                            z11 = true;
                            break;
                        }
                    }
                    if (z11) {
                        aVar.f145326a.onCompleted();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            synchronized (this.f145341h) {
                try {
                    if (this.f145343j) {
                        return;
                    }
                    this.f145343j = true;
                    ArrayList arrayList = new ArrayList(this.f145342i);
                    this.f145342i.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).f145326a.onCompleted();
                    }
                    this.f145339f.onCompleted();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this.f145341h) {
                try {
                    if (this.f145343j) {
                        return;
                    }
                    this.f145343j = true;
                    ArrayList arrayList = new ArrayList(this.f145342i);
                    this.f145342i.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).f145326a.onError(th2);
                    }
                    this.f145339f.onError(th2);
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            synchronized (this.f145341h) {
                try {
                    if (this.f145343j) {
                        return;
                    }
                    ArrayList<a> arrayList = new ArrayList(this.f145342i);
                    Iterator<a<T>> it = this.f145342i.iterator();
                    while (it.hasNext()) {
                        a<T> next = it.next();
                        int i11 = next.f145328c + 1;
                        next.f145328c = i11;
                        if (i11 == C39857z2.this.f145325e) {
                            it.remove();
                        }
                    }
                    for (a aVar : arrayList) {
                        aVar.f145326a.onNext(t11);
                        if (aVar.f145328c == C39857z2.this.f145325e) {
                            aVar.f145326a.onCompleted();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: J */
        public a<T> m162057J() {
            UnicastSubject unicastSubjectM162359w7 = UnicastSubject.m162359w7();
            return new a<>(unicastSubjectM162359w7, unicastSubjectM162359w7);
        }

        /* renamed from: Q */
        public void m162059Q() {
            a<T> aVarM162057J = m162057J();
            synchronized (this.f145341h) {
                try {
                    if (this.f145343j) {
                        return;
                    }
                    this.f145342i.add(aVarM162057J);
                    try {
                        this.f145339f.onNext(aVarM162057J.f145327b);
                        AbstractC39672h.a aVar = this.f145340g;
                        b bVar = new b(aVarM162057J);
                        C39857z2 c39857z2 = C39857z2.this;
                        aVar.schedule(bVar, c39857z2.f145321a, c39857z2.f145323c);
                    } catch (Throwable th2) {
                        onError(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$d */
    public static final class d<T> {

        /* renamed from: d */
        public static final d<Object> f145348d = new d<>(null, null, 0);

        /* renamed from: a */
        public final InterfaceC39631f<T> f145349a;

        /* renamed from: b */
        public final C39625e<T> f145350b;

        /* renamed from: c */
        public final int f145351c;

        /* renamed from: c */
        public static <T> d<T> m162061c() {
            return (d<T>) f145348d;
        }

        /* renamed from: b */
        public d<T> m162063b(InterfaceC39631f<T> interfaceC39631f, C39625e<T> c39625e) {
            return new d<>(interfaceC39631f, c39625e, 0);
        }

        /* renamed from: d */
        public d<T> m162064d() {
            return new d<>(this.f145349a, this.f145350b, this.f145351c + 1);
        }

        public d(InterfaceC39631f<T> interfaceC39631f, C39625e<T> c39625e, int i11) {
            this.f145349a = interfaceC39631f;
            this.f145350b = c39625e;
            this.f145351c = i11;
        }

        /* renamed from: a */
        public d<T> m162062a() {
            return m162061c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$a */
    public static final class a<T> {

        /* renamed from: a */
        public final InterfaceC39631f<T> f145326a;

        /* renamed from: b */
        public final C39625e<T> f145327b;

        /* renamed from: c */
        public int f145328c;

        public a(InterfaceC39631f<T> interfaceC39631f, C39625e<T> c39625e) {
            this.f145326a = new C32790f(interfaceC39631f);
            this.f145327b = c39625e;
        }
    }

    public C39857z2(long j11, long j12, TimeUnit timeUnit, int i11, AbstractC39672h abstractC39672h) {
        this.f145321a = j11;
        this.f145322b = j12;
        this.f145323c = timeUnit;
        this.f145325e = i11;
        this.f145324d = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162049f = m162049f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162049f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162049f(AbstractC39923l<? super C39625e<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f145324d.mo135074a();
        if (this.f145321a == this.f145322b) {
            b bVar = new b(abstractC39923l, aVarMo135074a);
            bVar.m162245l(aVarMo135074a);
            bVar.m162056V();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
        c cVar = new c(abstractC39923l, aVarMo135074a);
        cVar.m162245l(aVarMo135074a);
        cVar.m162059Q();
        cVar.m162058K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
