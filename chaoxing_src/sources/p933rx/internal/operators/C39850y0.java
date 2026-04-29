package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39850y0<T, TOpening, TClosing> implements C39625e.b<List<T>, T> {

    /* renamed from: a */
    public final C39625e<? extends TOpening> f145250a;

    /* renamed from: b */
    public final InterfaceC39659o<? super TOpening, ? extends C39625e<? extends TClosing>> f145251b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y0$a */
    public class a extends AbstractC39923l<TOpening> {

        /* renamed from: f */
        public final /* synthetic */ b f145252f;

        public a(b bVar) {
            this.f145252f = bVar;
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f145252f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f145252f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(TOpening topening) {
            this.f145252f.m162029K(topening);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.y0$b */
    public final class b extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f145254f;

        /* renamed from: g */
        public final List<List<T>> f145255g = new LinkedList();

        /* renamed from: h */
        public boolean f145256h;

        /* renamed from: i */
        public final C39947b f145257i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.y0$b$a */
        public class a extends AbstractC39923l<TClosing> {

            /* renamed from: f */
            public final /* synthetic */ List f145259f;

            public a(List list) {
                this.f145259f = list;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                b.this.f145257i.m162405e(this);
                b.this.m162028J(this.f145259f);
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                b.this.onError(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(TClosing tclosing) {
                b.this.f145257i.m162405e(this);
                b.this.m162028J(this.f145259f);
            }
        }

        /* renamed from: J */
        public void m162028J(List<T> list) {
            boolean z11;
            synchronized (this) {
                try {
                    if (this.f145256h) {
                        return;
                    }
                    Iterator<List<T>> it = this.f145255g.iterator();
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
                        this.f145254f.onNext(list);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            try {
                synchronized (this) {
                    try {
                        if (this.f145256h) {
                            return;
                        }
                        this.f145256h = true;
                        LinkedList linkedList = new LinkedList(this.f145255g);
                        this.f145255g.clear();
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            this.f145254f.onNext((List) it.next());
                        }
                        this.f145254f.onCompleted();
                        unsubscribe();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                C39630a.m161403f(th3, this.f145254f);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            synchronized (this) {
                try {
                    if (this.f145256h) {
                        return;
                    }
                    this.f145256h = true;
                    this.f145255g.clear();
                    this.f145254f.onError(th2);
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
                    Iterator<List<T>> it = this.f145255g.iterator();
                    while (it.hasNext()) {
                        it.next().add(t11);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public b(AbstractC39923l<? super List<T>> abstractC39923l) {
            this.f145254f = abstractC39923l;
            C39947b c39947b = new C39947b();
            this.f145257i = c39947b;
            m162245l(c39947b);
        }

        /* renamed from: K */
        public void m162029K(TOpening topening) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    if (this.f145256h) {
                        return;
                    }
                    this.f145255g.add(arrayList);
                    try {
                        C39625e<? extends TClosing> c39625eCall = C39850y0.this.f145251b.call(topening);
                        a aVar = new a(arrayList);
                        this.f145257i.m162401a(aVar);
                        c39625eCall.m161157H6(aVar);
                    } catch (Throwable th2) {
                        C39630a.m161403f(th2, this);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public C39850y0(C39625e<? extends TOpening> c39625e, InterfaceC39659o<? super TOpening, ? extends C39625e<? extends TClosing>> interfaceC39659o) {
        this.f145250a = c39625e;
        this.f145251b = interfaceC39659o;
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM162027f = m162027f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM162027f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m162027f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        b bVar = new b(new C32791g(abstractC39923l));
        a aVar = new a(bVar);
        abstractC39923l.m162245l(aVar);
        abstractC39923l.m162245l(bVar);
        this.f145250a.m161157H6(aVar);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }
}
