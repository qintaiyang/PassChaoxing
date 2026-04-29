package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7067y0<T, TOpening, TClosing> implements C6842e.b<List<T>, T> {

    /* renamed from: a */
    public final C6842e<? extends TOpening> f22026a;

    /* renamed from: b */
    public final InterfaceC6876o<? super TOpening, ? extends C6842e<? extends TClosing>> f22027b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y0$a */
    public class a extends AbstractC7140l<TOpening> {

        /* renamed from: f */
        public final /* synthetic */ b f22028f;

        public a(b bVar) {
            this.f22028f = bVar;
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            this.f22028f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f22028f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(TOpening topening) {
            this.f22028f.m23583K(topening);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y0$b */
    public final class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f22030f;

        /* renamed from: g */
        public final List<List<T>> f22031g = new LinkedList();

        /* renamed from: h */
        public boolean f22032h;

        /* renamed from: i */
        public final C7164b f22033i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.y0$b$a */
        public class a extends AbstractC7140l<TClosing> {

            /* renamed from: f */
            public final /* synthetic */ List f22035f;

            public a(List list) {
                this.f22035f = list;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                b.this.f22033i.m23959e(this);
                b.this.m23582J(this.f22035f);
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                b.this.onError(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(TClosing tclosing) {
                b.this.f22033i.m23959e(this);
                b.this.m23582J(this.f22035f);
            }
        }

        /* renamed from: J */
        public void m23582J(List<T> list) {
            boolean z9;
            synchronized (this) {
                try {
                    if (this.f22032h) {
                        return;
                    }
                    Iterator<List<T>> it = this.f22031g.iterator();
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
                        this.f22030f.onNext(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f22032h) {
                            return;
                        }
                        this.f22032h = true;
                        LinkedList linkedList = new LinkedList(this.f22031g);
                        this.f22031g.clear();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            this.f22030f.onNext((List) it.next());
                        }
                        this.f22030f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                C6847a.m22957f(th2, this.f22030f);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            synchronized (this) {
                try {
                    if (this.f22032h) {
                        return;
                    }
                    this.f22032h = true;
                    this.f22031g.clear();
                    this.f22030f.onError(th);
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
                    Iterator<List<T>> it = this.f22031g.iterator();
                    while (it.hasNext()) {
                        it.next().add(t9);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public b(AbstractC7140l<? super List<T>> abstractC7140l) {
            this.f22030f = abstractC7140l;
            C7164b c7164b = new C7164b();
            this.f22033i = c7164b;
            m23799l(c7164b);
        }

        /* renamed from: K */
        public void m23583K(TOpening topening) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    if (this.f22032h) {
                        return;
                    }
                    this.f22031g.add(arrayList);
                    try {
                        C6842e<? extends TClosing> c6842eCall = C7067y0.this.f22027b.call(topening);
                        a aVar = new a(arrayList);
                        this.f22033i.m23955a(aVar);
                        c6842eCall.m22711H6(aVar);
                    } catch (Throwable th) {
                        C6847a.m22957f(th, this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C7067y0(C6842e<? extends TOpening> c6842e, InterfaceC6876o<? super TOpening, ? extends C6842e<? extends TClosing>> interfaceC6876o) {
        this.f22026a = c6842e;
        this.f22027b = interfaceC6876o;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23581f = m23581f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23581f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23581f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(new C5820g(abstractC7140l));
        a aVar = new a(bVar);
        abstractC7140l.m23799l(aVar);
        abstractC7140l.m23799l(bVar);
        this.f22026a.m22711H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
