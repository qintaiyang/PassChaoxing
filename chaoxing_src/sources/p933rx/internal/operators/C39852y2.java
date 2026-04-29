package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import e90.C32791g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.functions.InterfaceC39659o;
import p933rx.subjects.UnicastSubject;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39852y2<T, U, V> implements C39625e.b<C39625e<T>, T> {

    /* renamed from: a */
    public final C39625e<? extends U> f145281a;

    /* renamed from: b */
    public final InterfaceC39659o<? super U, ? extends C39625e<? extends V>> f145282b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$a */
    public class a extends AbstractC39923l<U> {

        /* renamed from: f */
        public final /* synthetic */ c f145283f;

        public a(c cVar) {
            this.f145283f = cVar;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145283f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145283f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(U u11) {
            this.f145283f.m162035J(u11);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$c */
    public final class c extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super C39625e<T>> f145287f;

        /* renamed from: g */
        public final C39947b f145288g;

        /* renamed from: h */
        public final Object f145289h = new Object();

        /* renamed from: i */
        public final List<b<T>> f145290i = new LinkedList();

        /* renamed from: j */
        public boolean f145291j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.y2$c$a */
        public class a extends AbstractC39923l<V> {

            /* renamed from: f */
            public boolean f145293f = true;

            /* renamed from: g */
            public final /* synthetic */ b f145294g;

            public a(b bVar) {
                this.f145294g = bVar;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                if (this.f145293f) {
                    this.f145293f = false;
                    c.this.m162037Q(this.f145294g);
                    c.this.f145288g.m162405e(this);
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                c.this.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(V v11) {
                onCompleted();
            }
        }

        public c(AbstractC39923l<? super C39625e<T>> abstractC39923l, C39947b c39947b) {
            this.f145287f = new C32791g(abstractC39923l);
            this.f145288g = c39947b;
        }

        /* renamed from: Q */
        public void m162037Q(b<T> bVar) {
            boolean z11;
            synchronized (this.f145289h) {
                try {
                    if (this.f145291j) {
                        return;
                    }
                    Iterator<b<T>> it = this.f145290i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        } else if (it.next() == bVar) {
                            it.remove();
                            z11 = true;
                            break;
                        }
                    }
                    if (z11) {
                        bVar.f145285a.onCompleted();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                synchronized (this.f145289h) {
                    if (!this.f145291j) {
                        this.f145291j = true;
                        ArrayList arrayList = new ArrayList(this.f145290i);
                        this.f145290i.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).f145285a.onCompleted();
                        }
                        this.f145287f.onCompleted();
                    }
                }
                this.f145288g.unsubscribe();
            } catch (Throwable th2) {
                this.f145288g.unsubscribe();
                throw th2;
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            try {
                synchronized (this.f145289h) {
                    if (!this.f145291j) {
                        this.f145291j = true;
                        ArrayList arrayList = new ArrayList(this.f145290i);
                        this.f145290i.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).f145285a.onError(th2);
                        }
                        this.f145287f.onError(th2);
                    }
                }
                this.f145288g.unsubscribe();
            } catch (Throwable th3) {
                this.f145288g.unsubscribe();
                throw th3;
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            synchronized (this.f145289h) {
                try {
                    if (this.f145291j) {
                        return;
                    }
                    Iterator it = new ArrayList(this.f145290i).iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f145285a.onNext(t11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: J */
        public void m162035J(U u11) {
            b<T> bVarM162036K = m162036K();
            synchronized (this.f145289h) {
                try {
                    if (this.f145291j) {
                        return;
                    }
                    this.f145290i.add(bVarM162036K);
                    this.f145287f.onNext(bVarM162036K.f145286b);
                    try {
                        C39625e<? extends V> c39625eCall = C39852y2.this.f145282b.call(u11);
                        a aVar = new a(bVarM162036K);
                        this.f145288g.m162401a(aVar);
                        c39625eCall.m161157H6(aVar);
                    } catch (Throwable th2) {
                        onError(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        /* renamed from: K */
        public b<T> m162036K() {
            UnicastSubject unicastSubjectM162359w7 = UnicastSubject.m162359w7();
            return new b<>(unicastSubjectM162359w7, unicastSubjectM162359w7);
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$b */
    public static final class b<T> {

        /* renamed from: a */
        public final InterfaceC39631f<T> f145285a;

        /* renamed from: b */
        public final C39625e<T> f145286b;

        public b(InterfaceC39631f<T> interfaceC39631f, C39625e<T> c39625e) {
            this.f145285a = new C32790f(interfaceC39631f);
            this.f145286b = c39625e;
        }
    }

    public C39852y2(C39625e<? extends U> c39625e, InterfaceC39659o<? super U, ? extends C39625e<? extends V>> interfaceC39659o) {
        this.f145281a = c39625e;
        this.f145282b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162034f = m162034f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162034f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162034f(AbstractC39923l<? super C39625e<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        abstractC39923l.m162245l(c39947b);
        c cVar = new c(abstractC39923l, c39947b);
        a aVar = new a(cVar);
        c39947b.m162401a(cVar);
        c39947b.m162401a(aVar);
        this.f145281a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
