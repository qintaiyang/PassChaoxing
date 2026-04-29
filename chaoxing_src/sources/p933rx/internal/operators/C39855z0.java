package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39855z0<T> implements C39625e.b<List<T>, T> {

    /* renamed from: a */
    public final long f145299a;

    /* renamed from: b */
    public final long f145300b;

    /* renamed from: c */
    public final TimeUnit f145301c;

    /* renamed from: d */
    public final int f145302d;

    /* renamed from: e */
    public final AbstractC39672h f145303e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z0$a */
    public final class a extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f145304f;

        /* renamed from: g */
        public final AbstractC39672h.a f145305g;

        /* renamed from: h */
        public List<T> f145306h = new ArrayList();

        /* renamed from: i */
        public boolean f145307i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$a$a, reason: collision with other inner class name */
        public class C42310a implements InterfaceC39645a {
            public C42310a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a.this.m162041J();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m162041J() {
            synchronized (this) {
                try {
                    if (this.f145307i) {
                        return;
                    }
                    List<T> list = this.f145306h;
                    this.f145306h = new ArrayList();
                    try {
                        this.f145304f.onNext(list);
                    } catch (Throwable th2) {
                        C39630a.m161403f(th2, this);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this) {
                try {
                    if (this.f145307i) {
                        return;
                    }
                    this.f145307i = true;
                    this.f145306h = null;
                    this.f145304f.onError(th2);
                    unsubscribe();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            List<T> list;
            synchronized (this) {
                try {
                    if (this.f145307i) {
                        return;
                    }
                    this.f145306h.add(t11);
                    if (this.f145306h.size() == C39855z0.this.f145302d) {
                        list = this.f145306h;
                        this.f145306h = new ArrayList();
                    } else {
                        list = null;
                    }
                    if (list != null) {
                        this.f145304f.onNext(list);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public a(AbstractC39923l<? super List<T>> abstractC39923l, AbstractC39672h.a aVar) {
            this.f145304f = abstractC39923l;
            this.f145305g = aVar;
        }

        /* renamed from: K */
        public void m162042K() {
            AbstractC39672h.a aVar = this.f145305g;
            C42310a c42310a = new C42310a();
            C39855z0 c39855z0 = C39855z0.this;
            long j11 = c39855z0.f145299a;
            aVar.schedulePeriodically(c42310a, j11, j11, c39855z0.f145301c);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                this.f145305g.unsubscribe();
                synchronized (this) {
                    try {
                        if (this.f145307i) {
                            return;
                        }
                        this.f145307i = true;
                        List<T> list = this.f145306h;
                        this.f145306h = null;
                        this.f145304f.onNext(list);
                        this.f145304f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C39630a.m161403f(th3, this.f145304f);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.z0$b */
    public final class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f145310f;

        /* renamed from: g */
        public final AbstractC39672h.a f145311g;

        /* renamed from: h */
        public final List<List<T>> f145312h = new LinkedList();

        /* renamed from: i */
        public boolean f145313i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$b$a */
        public class a implements InterfaceC39645a {
            public a() {
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m162045Q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: rx.internal.operators.z0$b$b, reason: collision with other inner class name */
        public class C42311b implements InterfaceC39645a {

            /* renamed from: a */
            public final /* synthetic */ List f145316a;

            public C42311b(List list) {
                this.f145316a = list;
            }

            @Override // p933rx.functions.InterfaceC39645a
            public void call() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b.this.m162043J(this.f145316a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* renamed from: J */
        public void m162043J(List<T> list) {
            boolean z11;
            synchronized (this) {
                try {
                    if (this.f145313i) {
                        return;
                    }
                    Iterator<List<T>> it = this.f145312h.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        } else if (it.next() == list) {
                            it.remove();
                            z11 = true;
                            break;
                        }
                    }
                    if (z11) {
                        try {
                            this.f145310f.onNext(list);
                        } catch (Throwable th2) {
                            C39630a.m161403f(th2, this);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f145313i) {
                            return;
                        }
                        this.f145313i = true;
                        LinkedList linkedList = new LinkedList(this.f145312h);
                        this.f145312h.clear();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            this.f145310f.onNext((List) it.next());
                        }
                        this.f145310f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C39630a.m161403f(th3, this.f145310f);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this) {
                try {
                    if (this.f145313i) {
                        return;
                    }
                    this.f145313i = true;
                    this.f145312h.clear();
                    this.f145310f.onError(th2);
                    unsubscribe();
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            synchronized (this) {
                try {
                    if (this.f145313i) {
                        return;
                    }
                    Iterator<List<T>> it = this.f145312h.iterator();
                    LinkedList linkedList = null;
                    while (it.hasNext()) {
                        List<T> next = it.next();
                        next.add(t11);
                        if (next.size() == C39855z0.this.f145302d) {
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
                            this.f145310f.onNext((List) it2.next());
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(AbstractC39923l<? super List<T>> abstractC39923l, AbstractC39672h.a aVar) {
            this.f145310f = abstractC39923l;
            this.f145311g = aVar;
        }

        /* renamed from: K */
        public void m162044K() {
            AbstractC39672h.a aVar = this.f145311g;
            a aVar2 = new a();
            C39855z0 c39855z0 = C39855z0.this;
            long j11 = c39855z0.f145300b;
            aVar.schedulePeriodically(aVar2, j11, j11, c39855z0.f145301c);
        }

        /* renamed from: Q */
        public void m162045Q() {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    if (this.f145313i) {
                        return;
                    }
                    this.f145312h.add(arrayList);
                    AbstractC39672h.a aVar = this.f145311g;
                    C42311b c42311b = new C42311b(arrayList);
                    C39855z0 c39855z0 = C39855z0.this;
                    aVar.schedule(c42311b, c39855z0.f145299a, c39855z0.f145301c);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C39855z0(long j11, long j12, TimeUnit timeUnit, int i11, AbstractC39672h abstractC39672h) {
        this.f145299a = j11;
        this.f145300b = j12;
        this.f145301c = timeUnit;
        this.f145302d = i11;
        this.f145303e = abstractC39672h;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162040f = m162040f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162040f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162040f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39672h.a aVarMo135074a = this.f145303e.mo135074a();
        C32791g c32791g = new C32791g(abstractC39923l);
        if (this.f145299a == this.f145300b) {
            a aVar = new a(c32791g, aVarMo135074a);
            aVar.m162245l(aVarMo135074a);
            abstractC39923l.m162245l(aVar);
            aVar.m162042K();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return aVar;
        }
        b bVar = new b(c32791g, aVarMo135074a);
        bVar.m162245l(aVarMo135074a);
        abstractC39923l.m162245l(bVar);
        bVar.m162045Q();
        bVar.m162044K();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
