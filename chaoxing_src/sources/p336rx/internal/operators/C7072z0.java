package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7072z0<T> implements C6842e.b<List<T>, T> {

    /* renamed from: a */
    public final long f22075a;

    /* renamed from: b */
    public final long f22076b;

    /* renamed from: c */
    public final TimeUnit f22077c;

    /* renamed from: d */
    public final int f22078d;

    /* renamed from: e */
    public final AbstractC6889h f22079e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z0$a */
    public final class a extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f22080f;

        /* renamed from: g */
        public final AbstractC6889h.a f22081g;

        /* renamed from: h */
        public List<T> f22082h = new ArrayList();

        /* renamed from: i */
        public boolean f22083i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$a$a, reason: collision with other inner class name */
        public class C8022a implements InterfaceC6862a {
            public C8022a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.m23595J();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m23595J() {
            synchronized (this) {
                try {
                    if (this.f22083i) {
                        return;
                    }
                    List<T> list = this.f22082h;
                    this.f22082h = new ArrayList();
                    try {
                        this.f22080f.onNext(list);
                    } catch (Throwable th) {
                        C6847a.m22957f(th, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this) {
                try {
                    if (this.f22083i) {
                        return;
                    }
                    this.f22083i = true;
                    this.f22082h = null;
                    this.f22080f.onError(th);
                    unsubscribe();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            List<T> list;
            synchronized (this) {
                try {
                    if (this.f22083i) {
                        return;
                    }
                    this.f22082h.add(t9);
                    if (this.f22082h.size() == C7072z0.this.f22078d) {
                        list = this.f22082h;
                        this.f22082h = new ArrayList();
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        this.f22080f.onNext(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public a(AbstractC7140l<? super List<T>> abstractC7140l, AbstractC6889h.a aVar) {
            this.f22080f = abstractC7140l;
            this.f22081g = aVar;
        }

        /* renamed from: K */
        public void m23596K() {
            AbstractC6889h.a aVar = this.f22081g;
            C8022a c8022a = new C8022a();
            C7072z0 c7072z0 = C7072z0.this;
            long j9 = c7072z0.f22075a;
            aVar.schedulePeriodically(c8022a, j9, j9, c7072z0.f22077c);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                this.f22081g.unsubscribe();
                synchronized (this) {
                    try {
                        if (this.f22083i) {
                            return;
                        }
                        this.f22083i = true;
                        List<T> list = this.f22082h;
                        this.f22082h = null;
                        this.f22080f.onNext(list);
                        this.f22080f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C6847a.m22957f(th2, this.f22080f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z0$b */
    public final class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f22086f;

        /* renamed from: g */
        public final AbstractC6889h.a f22087g;

        /* renamed from: h */
        public final List<List<T>> f22088h = new LinkedList();

        /* renamed from: i */
        public boolean f22089i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$b$a */
        public class a implements InterfaceC6862a {
            public a() {
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m23599Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$b$b, reason: collision with other inner class name */
        public class C8023b implements InterfaceC6862a {

            /* renamed from: a */
            public final /* synthetic */ List f22092a;

            public C8023b(List list) {
                this.f22092a = list;
            }

            @Override // p336rx.functions.InterfaceC6862a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m23597J(this.f22092a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m23597J(List<T> list) {
            boolean z9;
            synchronized (this) {
                try {
                    if (this.f22089i) {
                        return;
                    }
                    Iterator<List<T>> it = this.f22088h.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z9 = false;
                            break;
                        } else if (it.next() == list) {
                            it.remove();
                            z9 = true;
                            break;
                        }
                    }
                    if (z9) {
                        try {
                            this.f22086f.onNext(list);
                        } catch (Throwable th) {
                            C6847a.m22957f(th, this);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f22089i) {
                            return;
                        }
                        this.f22089i = true;
                        LinkedList linkedList = new LinkedList(this.f22088h);
                        this.f22088h.clear();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            this.f22086f.onNext((List) it.next());
                        }
                        this.f22086f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C6847a.m22957f(th2, this.f22086f);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this) {
                try {
                    if (this.f22089i) {
                        return;
                    }
                    this.f22089i = true;
                    this.f22088h.clear();
                    this.f22086f.onError(th);
                    unsubscribe();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            synchronized (this) {
                try {
                    if (this.f22089i) {
                        return;
                    }
                    Iterator<List<T>> it = this.f22088h.iterator();
                    LinkedList linkedList = null;
                    while (it.hasNext()) {
                        List<T> next = it.next();
                        next.add(t9);
                        if (next.size() == C7072z0.this.f22078d) {
                            it.remove();
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                            }
                            linkedList.add(next);
                        }
                    }
                    if (linkedList != null) {
                        Iterator it2 = linkedList.iterator();
                        while (it2.hasNext()) {
                            this.f22086f.onNext((List) it2.next());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public b(AbstractC7140l<? super List<T>> abstractC7140l, AbstractC6889h.a aVar) {
            this.f22086f = abstractC7140l;
            this.f22087g = aVar;
        }

        /* renamed from: K */
        public void m23598K() {
            AbstractC6889h.a aVar = this.f22087g;
            a aVar2 = new a();
            C7072z0 c7072z0 = C7072z0.this;
            long j9 = c7072z0.f22076b;
            aVar.schedulePeriodically(aVar2, j9, j9, c7072z0.f22077c);
        }

        /* renamed from: Q */
        public void m23599Q() {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    if (this.f22089i) {
                        return;
                    }
                    this.f22088h.add(arrayList);
                    AbstractC6889h.a aVar = this.f22087g;
                    C8023b c8023b = new C8023b(arrayList);
                    C7072z0 c7072z0 = C7072z0.this;
                    aVar.schedule(c8023b, c7072z0.f22075a, c7072z0.f22077c);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C7072z0(long j9, long j10, TimeUnit timeUnit, int i9, AbstractC6889h abstractC6889h) {
        this.f22075a = j9;
        this.f22076b = j10;
        this.f22077c = timeUnit;
        this.f22078d = i9;
        this.f22079e = abstractC6889h;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23594f = m23594f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23594f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23594f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC6889h.a aVarMo19979a = this.f22079e.mo19979a();
        C5820g c5820g = new C5820g(abstractC7140l);
        if (this.f22075a == this.f22076b) {
            a aVar = new a(c5820g, aVarMo19979a);
            aVar.m23799l(aVarMo19979a);
            abstractC7140l.m23799l(aVar);
            aVar.m23596K();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        }
        b bVar = new b(c5820g, aVarMo19979a);
        bVar.m23799l(aVarMo19979a);
        abstractC7140l.m23799l(bVar);
        bVar.m23599Q();
        bVar.m23598K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
