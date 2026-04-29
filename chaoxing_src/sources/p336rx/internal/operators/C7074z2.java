package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import e90.C5820g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.functions.InterfaceC6862a;
import p336rx.subjects.UnicastSubject;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7074z2<T> implements C6842e.b<C6842e<T>, T> {

    /* renamed from: f */
    public static final Object f22096f = new Object();

    /* renamed from: a */
    public final long f22097a;

    /* renamed from: b */
    public final long f22098b;

    /* renamed from: c */
    public final TimeUnit f22099c;

    /* renamed from: d */
    public final AbstractC6889h f22100d;

    /* renamed from: e */
    public final int f22101e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$b */
    public final class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f22105f;

        /* renamed from: g */
        public final AbstractC6889h.a f22106g;

        /* renamed from: i */
        public List<Object> f22108i;

        /* renamed from: j */
        public boolean f22109j;

        /* renamed from: h */
        public final Object f22107h = new Object();

        /* renamed from: k */
        public volatile d<T> f22110k = d.m23615c();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$b$a */
        public class a implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ C7074z2 f22112a;

            public a(C7074z2 c7074z2) {
                this.f22112a = c7074z2;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (b.this.f22110k.f22125a == null) {
                    b.this.unsubscribe();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$b$b, reason: collision with other inner class name */
        public class C8024b implements InterfaceC6862a {
            public C8024b() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m23608T();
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
        public boolean m23605K(List<Object> list) {
            if (list == null) {
                return true;
            }
            Iterator<Object> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next == C7074z2.f22096f) {
                    if (!m23609U()) {
                        return false;
                    }
                } else {
                    if (NotificationLite.m23147g(next)) {
                        m23607S(NotificationLite.m23144d(next));
                        break;
                    }
                    if (NotificationLite.m23146f(next)) {
                        m23604J();
                        break;
                    }
                    if (!m23606Q(next)) {
                        return false;
                    }
                }
            }
        }

        public b(AbstractC7140l<? super C6842e<T>> abstractC7140l, AbstractC6889h.a aVar) {
            this.f22105f = new C5820g(abstractC7140l);
            this.f22106g = aVar;
            abstractC7140l.m23799l(C7167e.m23964a(new a(C7074z2.this)));
        }

        /* renamed from: J */
        public void m23604J() {
            InterfaceC6848f<T> interfaceC6848f = this.f22110k.f22125a;
            this.f22110k = this.f22110k.m23616a();
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            this.f22105f.onCompleted();
            unsubscribe();
        }

        /* renamed from: Q */
        public boolean m23606Q(T t9) {
            d<T> dVarM23618d;
            d<T> dVar = this.f22110k;
            if (dVar.f22125a == null) {
                if (!m23609U()) {
                    return false;
                }
                dVar = this.f22110k;
            }
            dVar.f22125a.onNext(t9);
            if (dVar.f22127c == C7074z2.this.f22101e - 1) {
                dVar.f22125a.onCompleted();
                dVarM23618d = dVar.m23616a();
            } else {
                dVarM23618d = dVar.m23618d();
            }
            this.f22110k = dVarM23618d;
            return true;
        }

        /* renamed from: S */
        public void m23607S(Throwable th) {
            InterfaceC6848f<T> interfaceC6848f = this.f22110k.f22125a;
            this.f22110k = this.f22110k.m23616a();
            if (interfaceC6848f != null) {
                interfaceC6848f.onError(th);
            }
            this.f22105f.onError(th);
            unsubscribe();
        }

        /* renamed from: T */
        public void m23608T() throws Throwable {
            boolean z9;
            List<Object> list;
            synchronized (this.f22107h) {
                try {
                    if (this.f22109j) {
                        if (this.f22108i == null) {
                            this.f22108i = new ArrayList();
                        }
                        this.f22108i.add(C7074z2.f22096f);
                        return;
                    }
                    boolean z10 = true;
                    this.f22109j = true;
                    try {
                        if (!m23609U()) {
                            synchronized (this.f22107h) {
                                this.f22109j = false;
                            }
                            return;
                        }
                        do {
                            try {
                                synchronized (this.f22107h) {
                                    try {
                                        list = this.f22108i;
                                        if (list == null) {
                                            this.f22109j = false;
                                            return;
                                        }
                                        this.f22108i = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        z10 = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                z9 = z10;
                                th = th3;
                                if (z9) {
                                    throw th;
                                }
                                synchronized (this.f22107h) {
                                    this.f22109j = false;
                                }
                                throw th;
                            }
                        } while (m23605K(list));
                        synchronized (this.f22107h) {
                            this.f22109j = false;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z9 = false;
                    }
                } finally {
                }
            }
        }

        /* renamed from: U */
        public boolean m23609U() {
            InterfaceC6848f<T> interfaceC6848f = this.f22110k.f22125a;
            if (interfaceC6848f != null) {
                interfaceC6848f.onCompleted();
            }
            if (this.f22105f.isUnsubscribed()) {
                this.f22110k = this.f22110k.m23616a();
                unsubscribe();
                return false;
            }
            UnicastSubject unicastSubjectM23913w7 = UnicastSubject.m23913w7();
            this.f22110k = this.f22110k.m23617b(unicastSubjectM23913w7, unicastSubjectM23913w7);
            this.f22105f.onNext(unicastSubjectM23913w7);
            return true;
        }

        /* renamed from: V */
        public void m23610V() {
            AbstractC6889h.a aVar = this.f22106g;
            C8024b c8024b = new C8024b();
            C7074z2 c7074z2 = C7074z2.this;
            aVar.schedulePeriodically(c8024b, 0L, c7074z2.f22097a, c7074z2.f22099c);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            synchronized (this.f22107h) {
                try {
                    if (this.f22109j) {
                        if (this.f22108i == null) {
                            this.f22108i = new ArrayList();
                        }
                        this.f22108i.add(NotificationLite.m23142b());
                        return;
                    }
                    List<Object> list = this.f22108i;
                    this.f22108i = null;
                    this.f22109j = true;
                    try {
                        m23605K(list);
                        m23604J();
                    } catch (Throwable th) {
                        m23607S(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this.f22107h) {
                try {
                    if (this.f22109j) {
                        this.f22108i = Collections.singletonList(NotificationLite.m23143c(th));
                        return;
                    }
                    this.f22108i = null;
                    this.f22109j = true;
                    m23607S(th);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) throws Throwable {
            List<Object> list;
            synchronized (this.f22107h) {
                try {
                    if (this.f22109j) {
                        if (this.f22108i == null) {
                            this.f22108i = new ArrayList();
                        }
                        this.f22108i.add(t9);
                        return;
                    }
                    boolean z9 = true;
                    this.f22109j = true;
                    try {
                        if (!m23606Q(t9)) {
                            synchronized (this.f22107h) {
                                this.f22109j = false;
                            }
                            return;
                        }
                        do {
                            try {
                                synchronized (this.f22107h) {
                                    try {
                                        list = this.f22108i;
                                        if (list == null) {
                                            this.f22109j = false;
                                            return;
                                        }
                                        this.f22108i = null;
                                    } catch (Throwable th) {
                                        th = th;
                                        z9 = false;
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (!z9) {
                                                synchronized (this.f22107h) {
                                                    this.f22109j = false;
                                                }
                                            }
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } while (m23605K(list));
                        synchronized (this.f22107h) {
                            this.f22109j = false;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z9 = false;
                    }
                } finally {
                }
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$c */
    public final class c extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f22115f;

        /* renamed from: g */
        public final AbstractC6889h.a f22116g;

        /* renamed from: h */
        public final Object f22117h;

        /* renamed from: i */
        public final List<a<T>> f22118i;

        /* renamed from: j */
        public boolean f22119j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$c$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.m23613Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z2$c$b */
        public class b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ a f22122a;

            public b(a aVar) {
                this.f22122a = aVar;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c.this.m23614S(this.f22122a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(AbstractC7140l<? super C6842e<T>> abstractC7140l, AbstractC6889h.a aVar) {
            super(abstractC7140l);
            this.f22115f = abstractC7140l;
            this.f22116g = aVar;
            this.f22117h = new Object();
            this.f22118i = new LinkedList();
        }

        /* renamed from: K */
        public void m23612K() {
            AbstractC6889h.a aVar = this.f22116g;
            a aVar2 = new a();
            C7074z2 c7074z2 = C7074z2.this;
            long j9 = c7074z2.f22098b;
            aVar.schedulePeriodically(aVar2, j9, j9, c7074z2.f22099c);
        }

        /* renamed from: S */
        public void m23614S(a<T> aVar) {
            boolean z9;
            synchronized (this.f22117h) {
                try {
                    if (this.f22119j) {
                        return;
                    }
                    Iterator<a<T>> it = this.f22118i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z9 = false;
                            break;
                        } else if (it.next() == aVar) {
                            it.remove();
                            z9 = true;
                            break;
                        }
                    }
                    if (z9) {
                        aVar.f22102a.onCompleted();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            synchronized (this.f22117h) {
                try {
                    if (this.f22119j) {
                        return;
                    }
                    this.f22119j = true;
                    ArrayList arrayList = new ArrayList(this.f22118i);
                    this.f22118i.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).f22102a.onCompleted();
                    }
                    this.f22115f.onCompleted();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this.f22117h) {
                try {
                    if (this.f22119j) {
                        return;
                    }
                    this.f22119j = true;
                    ArrayList arrayList = new ArrayList(this.f22118i);
                    this.f22118i.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).f22102a.onError(th);
                    }
                    this.f22115f.onError(th);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            synchronized (this.f22117h) {
                try {
                    if (this.f22119j) {
                        return;
                    }
                    ArrayList<a> arrayList = new ArrayList(this.f22118i);
                    Iterator<a<T>> it = this.f22118i.iterator();
                    while (it.hasNext()) {
                        a<T> next = it.next();
                        int i9 = next.f22104c + 1;
                        next.f22104c = i9;
                        if (i9 == C7074z2.this.f22101e) {
                            it.remove();
                        }
                    }
                    for (a aVar : arrayList) {
                        aVar.f22102a.onNext(t9);
                        if (aVar.f22104c == C7074z2.this.f22101e) {
                            aVar.f22102a.onCompleted();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: J */
        public a<T> m23611J() {
            UnicastSubject unicastSubjectM23913w7 = UnicastSubject.m23913w7();
            return new a<>(unicastSubjectM23913w7, unicastSubjectM23913w7);
        }

        /* renamed from: Q */
        public void m23613Q() {
            a<T> aVarM23611J = m23611J();
            synchronized (this.f22117h) {
                try {
                    if (this.f22119j) {
                        return;
                    }
                    this.f22118i.add(aVarM23611J);
                    try {
                        this.f22115f.onNext(aVarM23611J.f22103b);
                        AbstractC6889h.a aVar = this.f22116g;
                        b bVar = new b(aVarM23611J);
                        C7074z2 c7074z2 = C7074z2.this;
                        aVar.schedule(bVar, c7074z2.f22097a, c7074z2.f22099c);
                    } catch (Throwable th) {
                        onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$d */
    public static final class d<T> {

        /* renamed from: d */
        public static final d<Object> f22124d = new d<>(null, null, 0);

        /* renamed from: a */
        public final InterfaceC6848f<T> f22125a;

        /* renamed from: b */
        public final C6842e<T> f22126b;

        /* renamed from: c */
        public final int f22127c;

        /* renamed from: c */
        public static <T> d<T> m23615c() {
            return (d<T>) f22124d;
        }

        /* renamed from: b */
        public d<T> m23617b(InterfaceC6848f<T> interfaceC6848f, C6842e<T> c6842e) {
            return new d<>(interfaceC6848f, c6842e, 0);
        }

        /* renamed from: d */
        public d<T> m23618d() {
            return new d<>(this.f22125a, this.f22126b, this.f22127c + 1);
        }

        public d(InterfaceC6848f<T> interfaceC6848f, C6842e<T> c6842e, int i9) {
            this.f22125a = interfaceC6848f;
            this.f22126b = c6842e;
            this.f22127c = i9;
        }

        /* renamed from: a */
        public d<T> m23616a() {
            return m23615c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z2$a */
    public static final class a<T> {

        /* renamed from: a */
        public final InterfaceC6848f<T> f22102a;

        /* renamed from: b */
        public final C6842e<T> f22103b;

        /* renamed from: c */
        public int f22104c;

        public a(InterfaceC6848f<T> interfaceC6848f, C6842e<T> c6842e) {
            this.f22102a = new C5819f(interfaceC6848f);
            this.f22103b = c6842e;
        }
    }

    public C7074z2(long j9, long j10, TimeUnit timeUnit, int i9, AbstractC6889h abstractC6889h) {
        this.f22097a = j9;
        this.f22098b = j10;
        this.f22099c = timeUnit;
        this.f22101e = i9;
        this.f22100d = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23603f = m23603f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23603f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23603f(AbstractC7140l<? super C6842e<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f22100d.mo19979a();
        if (this.f22097a == this.f22098b) {
            b bVar = new b(abstractC7140l, aVarMo19979a);
            bVar.m23799l(aVarMo19979a);
            bVar.m23610V();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bVar;
        }
        c cVar = new c(abstractC7140l, aVarMo19979a);
        cVar.m23799l(aVarMo19979a);
        cVar.m23613Q();
        cVar.m23612K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
