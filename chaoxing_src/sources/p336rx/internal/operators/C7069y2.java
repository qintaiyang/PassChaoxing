package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import e90.C5820g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.functions.InterfaceC6876o;
import p336rx.subjects.UnicastSubject;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7069y2<T, U, V> implements C6842e.b<C6842e<T>, T> {

    /* renamed from: a */
    public final C6842e<? extends U> f22057a;

    /* renamed from: b */
    public final InterfaceC6876o<? super U, ? extends C6842e<? extends V>> f22058b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$a */
    public class a extends AbstractC7140l<U> {

        /* renamed from: f */
        public final /* synthetic */ c f22059f;

        public a(c cVar) {
            this.f22059f = cVar;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22059f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22059f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(U u9) {
            this.f22059f.m23589J(u9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$c */
    public final class c extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super C6842e<T>> f22063f;

        /* renamed from: g */
        public final C7164b f22064g;

        /* renamed from: h */
        public final Object f22065h = new Object();

        /* renamed from: i */
        public final List<b<T>> f22066i = new LinkedList();

        /* renamed from: j */
        public boolean f22067j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.y2$c$a */
        public class a extends AbstractC7140l<V> {

            /* renamed from: f */
            public boolean f22069f = true;

            /* renamed from: g */
            public final /* synthetic */ b f22070g;

            public a(b bVar) {
                this.f22070g = bVar;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                if (this.f22069f) {
                    this.f22069f = false;
                    c.this.m23591Q(this.f22070g);
                    c.this.f22064g.m23959e(this);
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                c.this.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(V v9) {
                onCompleted();
            }
        }

        public c(AbstractC7140l<? super C6842e<T>> abstractC7140l, C7164b c7164b) {
            this.f22063f = new C5820g(abstractC7140l);
            this.f22064g = c7164b;
        }

        /* renamed from: Q */
        public void m23591Q(b<T> bVar) {
            boolean z9;
            synchronized (this.f22065h) {
                try {
                    if (this.f22067j) {
                        return;
                    }
                    Iterator<b<T>> it = this.f22066i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z9 = false;
                            break;
                        } else if (it.next() == bVar) {
                            it.remove();
                            z9 = true;
                            break;
                        }
                    }
                    if (z9) {
                        bVar.f22061a.onCompleted();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                synchronized (this.f22065h) {
                    if (!this.f22067j) {
                        this.f22067j = true;
                        ArrayList arrayList = new ArrayList(this.f22066i);
                        this.f22066i.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).f22061a.onCompleted();
                        }
                        this.f22063f.onCompleted();
                    }
                }
                this.f22064g.unsubscribe();
            } catch (Throwable th) {
                this.f22064g.unsubscribe();
                throw th;
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            try {
                synchronized (this.f22065h) {
                    if (!this.f22067j) {
                        this.f22067j = true;
                        ArrayList arrayList = new ArrayList(this.f22066i);
                        this.f22066i.clear();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).f22061a.onError(th);
                        }
                        this.f22063f.onError(th);
                    }
                }
                this.f22064g.unsubscribe();
            } catch (Throwable th2) {
                this.f22064g.unsubscribe();
                throw th2;
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            synchronized (this.f22065h) {
                try {
                    if (this.f22067j) {
                        return;
                    }
                    Iterator it = new ArrayList(this.f22066i).iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f22061a.onNext(t9);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* renamed from: J */
        public void m23589J(U u9) {
            b<T> bVarM23590K = m23590K();
            synchronized (this.f22065h) {
                try {
                    if (this.f22067j) {
                        return;
                    }
                    this.f22066i.add(bVarM23590K);
                    this.f22063f.onNext(bVarM23590K.f22062b);
                    try {
                        C6842e<? extends V> c6842eCall = C7069y2.this.f22058b.call(u9);
                        a aVar = new a(bVarM23590K);
                        this.f22064g.m23955a(aVar);
                        c6842eCall.m22711H6(aVar);
                    } catch (Throwable th) {
                        onError(th);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: K */
        public b<T> m23590K() {
            UnicastSubject unicastSubjectM23913w7 = UnicastSubject.m23913w7();
            return new b<>(unicastSubjectM23913w7, unicastSubjectM23913w7);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y2$b */
    public static final class b<T> {

        /* renamed from: a */
        public final InterfaceC6848f<T> f22061a;

        /* renamed from: b */
        public final C6842e<T> f22062b;

        public b(InterfaceC6848f<T> interfaceC6848f, C6842e<T> c6842e) {
            this.f22061a = new C5819f(interfaceC6848f);
            this.f22062b = c6842e;
        }
    }

    public C7069y2(C6842e<? extends U> c6842e, InterfaceC6876o<? super U, ? extends C6842e<? extends V>> interfaceC6876o) {
        this.f22057a = c6842e;
        this.f22058b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23588f = m23588f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23588f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23588f(AbstractC7140l<? super C6842e<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        abstractC7140l.m23799l(c7164b);
        c cVar = new c(abstractC7140l, c7164b);
        a aVar = new a(cVar);
        c7164b.m23955a(cVar);
        c7164b.m23955a(aVar);
        this.f22057a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return cVar;
    }
}
