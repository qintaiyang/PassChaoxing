package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeAmb<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final Iterable<? extends C6842e<? extends T>> f20856a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Selection<T> extends AtomicReference<C6898c<T>> {
        final Collection<C6898c<T>> ambSubscribers = new ConcurrentLinkedQueue();

        public void unsubscribeOthers(C6898c<T> c6898c) {
            for (C6898c<T> c6898c2 : this.ambSubscribers) {
                if (c6898c2 != c6898c) {
                    c6898c2.unsubscribe();
                }
            }
            this.ambSubscribers.clear();
        }

        public void unsubscribeLosers() {
            C6898c<T> c6898c = get();
            if (c6898c != null) {
                unsubscribeOthers(c6898c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OnSubscribeAmb$a */
    public class C6896a implements InterfaceC6862a {

        /* renamed from: a */
        public final /* synthetic */ Selection f20857a;

        public C6896a(Selection selection) {
            this.f20857a = selection;
        }

        @Override // p336rx.functions.InterfaceC6862a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6898c<T> c6898c = this.f20857a.get();
            if (c6898c != null) {
                c6898c.unsubscribe();
            }
            OnSubscribeAmb.m23160s(this.f20857a.ambSubscribers);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeAmb$b */
    public class C6897b implements InterfaceC6888g {

        /* renamed from: a */
        public final /* synthetic */ Selection f20859a;

        public C6897b(Selection selection) {
            this.f20859a = selection;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            C6898c<T> c6898c = this.f20859a.get();
            if (c6898c != null) {
                c6898c.m23163Q(j9);
                return;
            }
            for (C6898c<T> c6898c2 : this.f20859a.ambSubscribers) {
                if (!c6898c2.isUnsubscribed()) {
                    if (this.f20859a.get() == c6898c2) {
                        c6898c2.m23163Q(j9);
                        return;
                    }
                    c6898c2.m23163Q(j9);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeAmb$c */
    public static final class C6898c<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super T> f20861f;

        /* renamed from: g */
        public final Selection<T> f20862g;

        /* renamed from: h */
        public boolean f20863h;

        /* renamed from: K */
        public final boolean m23164K() {
            if (this.f20863h) {
                return true;
            }
            if (this.f20862g.get() == this) {
                this.f20863h = true;
                return true;
            }
            if (!this.f20862g.compareAndSet(null, this)) {
                this.f20862g.unsubscribeLosers();
                return false;
            }
            this.f20862g.unsubscribeOthers(this);
            this.f20863h = true;
            return true;
        }

        public C6898c(long j9, AbstractC7140l<? super T> abstractC7140l, Selection<T> selection) {
            this.f20861f = abstractC7140l;
            this.f20862g = selection;
            m23798E(j9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q */
        public void m23163Q(long j9) {
            m23798E(j9);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (m23164K()) {
                this.f20861f.onCompleted();
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            if (m23164K()) {
                this.f20861f.onError(th);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (m23164K()) {
                this.f20861f.onNext(t9);
            }
        }
    }

    /* renamed from: f */
    public static <T> C6842e.a<T> m23151f(Iterable<? extends C6842e<? extends T>> iterable) {
        return new OnSubscribeAmb(iterable);
    }

    /* renamed from: g */
    public static <T> C6842e.a<T> m23152g(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        return m23151f(arrayList);
    }

    /* renamed from: k */
    public static <T> C6842e.a<T> m23153k(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        return m23151f(arrayList);
    }

    /* renamed from: l */
    public static <T> C6842e.a<T> m23154l(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        return m23151f(arrayList);
    }

    /* renamed from: m */
    public static <T> C6842e.a<T> m23155m(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4, C6842e<? extends T> c6842e5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        arrayList.add(c6842e5);
        return m23151f(arrayList);
    }

    /* renamed from: n */
    public static <T> C6842e.a<T> m23156n(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4, C6842e<? extends T> c6842e5, C6842e<? extends T> c6842e6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        arrayList.add(c6842e5);
        arrayList.add(c6842e6);
        return m23151f(arrayList);
    }

    /* renamed from: o */
    public static <T> C6842e.a<T> m23157o(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4, C6842e<? extends T> c6842e5, C6842e<? extends T> c6842e6, C6842e<? extends T> c6842e7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        arrayList.add(c6842e5);
        arrayList.add(c6842e6);
        arrayList.add(c6842e7);
        return m23151f(arrayList);
    }

    /* renamed from: p */
    public static <T> C6842e.a<T> m23158p(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4, C6842e<? extends T> c6842e5, C6842e<? extends T> c6842e6, C6842e<? extends T> c6842e7, C6842e<? extends T> c6842e8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        arrayList.add(c6842e5);
        arrayList.add(c6842e6);
        arrayList.add(c6842e7);
        arrayList.add(c6842e8);
        return m23151f(arrayList);
    }

    /* renamed from: q */
    public static <T> C6842e.a<T> m23159q(C6842e<? extends T> c6842e, C6842e<? extends T> c6842e2, C6842e<? extends T> c6842e3, C6842e<? extends T> c6842e4, C6842e<? extends T> c6842e5, C6842e<? extends T> c6842e6, C6842e<? extends T> c6842e7, C6842e<? extends T> c6842e8, C6842e<? extends T> c6842e9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c6842e);
        arrayList.add(c6842e2);
        arrayList.add(c6842e3);
        arrayList.add(c6842e4);
        arrayList.add(c6842e5);
        arrayList.add(c6842e6);
        arrayList.add(c6842e7);
        arrayList.add(c6842e8);
        arrayList.add(c6842e9);
        return m23151f(arrayList);
    }

    public OnSubscribeAmb(Iterable<? extends C6842e<? extends T>> iterable) {
        this.f20856a = iterable;
    }

    /* renamed from: s */
    public static <T> void m23160s(Collection<C6898c<T>> collection) {
        if (!collection.isEmpty()) {
            Iterator<C6898c<T>> it = collection.iterator();
            while (it.hasNext()) {
                it.next().unsubscribe();
            }
            collection.clear();
        }
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23161r((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: r */
    public void m23161r(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Selection selection = new Selection();
        abstractC7140l.m23799l(C7167e.m23964a(new C6896a(selection)));
        for (C6842e<? extends T> c6842e : this.f20856a) {
            if (abstractC7140l.isUnsubscribed()) {
                break;
            }
            C6898c<T> c6898c = new C6898c<>(0L, abstractC7140l, selection);
            selection.ambSubscribers.add(c6898c);
            C6898c<T> c6898c2 = selection.get();
            if (c6898c2 != null) {
                selection.unsubscribeOthers(c6898c2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            c6842e.m22711H6(c6898c);
        }
        if (abstractC7140l.isUnsubscribed()) {
            m23160s(selection.ambSubscribers);
        }
        abstractC7140l.setProducer(new C6897b(selection));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
