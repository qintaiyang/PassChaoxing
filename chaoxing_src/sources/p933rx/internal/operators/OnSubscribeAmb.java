package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeAmb<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final Iterable<? extends C39625e<? extends T>> f144080a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Selection<T> extends AtomicReference<C39681c<T>> {
        final Collection<C39681c<T>> ambSubscribers = new ConcurrentLinkedQueue();

        public void unsubscribeOthers(C39681c<T> c39681c) {
            for (C39681c<T> c39681c2 : this.ambSubscribers) {
                if (c39681c2 != c39681c) {
                    c39681c2.unsubscribe();
                }
            }
            this.ambSubscribers.clear();
        }

        public void unsubscribeLosers() {
            C39681c<T> c39681c = get();
            if (c39681c != null) {
                unsubscribeOthers(c39681c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OnSubscribeAmb$a */
    public class C39679a implements InterfaceC39645a {

        /* renamed from: a */
        public final /* synthetic */ Selection f144081a;

        public C39679a(Selection selection) {
            this.f144081a = selection;
        }

        @Override // p933rx.functions.InterfaceC39645a
        public void call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C39681c<T> c39681c = this.f144081a.get();
            if (c39681c != null) {
                c39681c.unsubscribe();
            }
            OnSubscribeAmb.m161606s(this.f144081a.ambSubscribers);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeAmb$b */
    public class C39680b implements InterfaceC39671g {

        /* renamed from: a */
        public final /* synthetic */ Selection f144083a;

        public C39680b(Selection selection) {
            this.f144083a = selection;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            C39681c<T> c39681c = this.f144083a.get();
            if (c39681c != null) {
                c39681c.m161609Q(j11);
                return;
            }
            for (C39681c<T> c39681c2 : this.f144083a.ambSubscribers) {
                if (!c39681c2.isUnsubscribed()) {
                    if (this.f144083a.get() == c39681c2) {
                        c39681c2.m161609Q(j11);
                        return;
                    }
                    c39681c2.m161609Q(j11);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OnSubscribeAmb$c */
    public static final class C39681c<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144085f;

        /* renamed from: g */
        public final Selection<T> f144086g;

        /* renamed from: h */
        public boolean f144087h;

        /* renamed from: K */
        public final boolean m161610K() {
            if (this.f144087h) {
                return true;
            }
            if (this.f144086g.get() == this) {
                this.f144087h = true;
                return true;
            }
            if (!this.f144086g.compareAndSet(null, this)) {
                this.f144086g.unsubscribeLosers();
                return false;
            }
            this.f144086g.unsubscribeOthers(this);
            this.f144087h = true;
            return true;
        }

        public C39681c(long j11, AbstractC39923l<? super T> abstractC39923l, Selection<T> selection) {
            this.f144085f = abstractC39923l;
            this.f144086g = selection;
            m162244E(j11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: Q */
        public void m161609Q(long j11) {
            m162244E(j11);
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            if (m161610K()) {
                this.f144085f.onCompleted();
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            if (m161610K()) {
                this.f144085f.onError(th2);
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (m161610K()) {
                this.f144085f.onNext(t11);
            }
        }
    }

    /* renamed from: f */
    public static <T> C39625e.a<T> m161597f(Iterable<? extends C39625e<? extends T>> iterable) {
        return new OnSubscribeAmb(iterable);
    }

    /* renamed from: g */
    public static <T> C39625e.a<T> m161598g(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        return m161597f(arrayList);
    }

    /* renamed from: k */
    public static <T> C39625e.a<T> m161599k(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        return m161597f(arrayList);
    }

    /* renamed from: l */
    public static <T> C39625e.a<T> m161600l(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        return m161597f(arrayList);
    }

    /* renamed from: m */
    public static <T> C39625e.a<T> m161601m(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4, C39625e<? extends T> c39625e5) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        arrayList.add(c39625e5);
        return m161597f(arrayList);
    }

    /* renamed from: n */
    public static <T> C39625e.a<T> m161602n(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4, C39625e<? extends T> c39625e5, C39625e<? extends T> c39625e6) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        arrayList.add(c39625e5);
        arrayList.add(c39625e6);
        return m161597f(arrayList);
    }

    /* renamed from: o */
    public static <T> C39625e.a<T> m161603o(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4, C39625e<? extends T> c39625e5, C39625e<? extends T> c39625e6, C39625e<? extends T> c39625e7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        arrayList.add(c39625e5);
        arrayList.add(c39625e6);
        arrayList.add(c39625e7);
        return m161597f(arrayList);
    }

    /* renamed from: p */
    public static <T> C39625e.a<T> m161604p(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4, C39625e<? extends T> c39625e5, C39625e<? extends T> c39625e6, C39625e<? extends T> c39625e7, C39625e<? extends T> c39625e8) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        arrayList.add(c39625e5);
        arrayList.add(c39625e6);
        arrayList.add(c39625e7);
        arrayList.add(c39625e8);
        return m161597f(arrayList);
    }

    /* renamed from: q */
    public static <T> C39625e.a<T> m161605q(C39625e<? extends T> c39625e, C39625e<? extends T> c39625e2, C39625e<? extends T> c39625e3, C39625e<? extends T> c39625e4, C39625e<? extends T> c39625e5, C39625e<? extends T> c39625e6, C39625e<? extends T> c39625e7, C39625e<? extends T> c39625e8, C39625e<? extends T> c39625e9) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c39625e);
        arrayList.add(c39625e2);
        arrayList.add(c39625e3);
        arrayList.add(c39625e4);
        arrayList.add(c39625e5);
        arrayList.add(c39625e6);
        arrayList.add(c39625e7);
        arrayList.add(c39625e8);
        arrayList.add(c39625e9);
        return m161597f(arrayList);
    }

    public OnSubscribeAmb(Iterable<? extends C39625e<? extends T>> iterable) {
        this.f144080a = iterable;
    }

    /* renamed from: s */
    public static <T> void m161606s(Collection<C39681c<T>> collection) {
        if (!collection.isEmpty()) {
            Iterator<C39681c<T>> it = collection.iterator();
            while (it.hasNext()) {
                it.next().unsubscribe();
            }
            collection.clear();
        }
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161607r((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: r */
    public void m161607r(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        Selection selection = new Selection();
        abstractC39923l.m162245l(C39950e.m162410a(new C39679a(selection)));
        for (C39625e<? extends T> c39625e : this.f144080a) {
            if (abstractC39923l.isUnsubscribed()) {
                break;
            }
            C39681c<T> c39681c = new C39681c<>(0L, abstractC39923l, selection);
            selection.ambSubscribers.add(c39681c);
            C39681c<T> c39681c2 = selection.get();
            if (c39681c2 != null) {
                selection.unsubscribeOthers(c39681c2);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            c39625e.m161157H6(c39681c);
        }
        if (abstractC39923l.isUnsubscribed()) {
            m161606s(selection.ambSubscribers);
        }
        abstractC39923l.setProducer(new C39680b(selection));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
