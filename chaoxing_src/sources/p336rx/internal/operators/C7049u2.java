package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6877p;
import p336rx.internal.producers.SingleDelayedProducer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.u2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7049u2<T> implements C6842e.b<List<T>, T> {

    /* renamed from: c */
    public static final Comparator f21891c = new c();

    /* renamed from: a */
    public final Comparator<? super T> f21892a;

    /* renamed from: b */
    public final int f21893b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$a */
    public class a implements Comparator<T> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6877p f21894a;

        public a(InterfaceC6877p interfaceC6877p) {
            this.f21894a = interfaceC6877p;
        }

        @Override // java.util.Comparator
        public int compare(T t9, T t10) {
            return ((Integer) this.f21894a.mo19828j(t9, t10)).intValue();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$b */
    public class b extends AbstractC7140l<T> {

        /* renamed from: f */
        public List<T> f21896f;

        /* renamed from: g */
        public boolean f21897g;

        /* renamed from: h */
        public final /* synthetic */ SingleDelayedProducer f21898h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC7140l f21899i;

        public b(SingleDelayedProducer singleDelayedProducer, AbstractC7140l abstractC7140l) {
            this.f21898h = singleDelayedProducer;
            this.f21899i = abstractC7140l;
            this.f21896f = new ArrayList(C7049u2.this.f21893b);
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            if (this.f21897g) {
                return;
            }
            this.f21897g = true;
            List<T> list = this.f21896f;
            this.f21896f = null;
            try {
                Collections.sort(list, C7049u2.this.f21892a);
                this.f21898h.setValue(list);
            } catch (Throwable th) {
                C6847a.m22957f(th, this);
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f21899i.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21897g) {
                return;
            }
            this.f21896f.add(t9);
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.u2$c */
    public static final class c implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }

    public C7049u2(int i9) {
        this.f21892a = f21891c;
        this.f21893b = i9;
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23540f = m23540f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23540f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23540f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        SingleDelayedProducer singleDelayedProducer = new SingleDelayedProducer(abstractC7140l);
        b bVar = new b(singleDelayedProducer, abstractC7140l);
        abstractC7140l.m23799l(bVar);
        abstractC7140l.setProducer(singleDelayedProducer);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bVar;
    }

    public C7049u2(InterfaceC6877p<? super T, ? super T, Integer> interfaceC6877p, int i9) {
        this.f21893b = i9;
        this.f21892a = new a(interfaceC6877p);
    }
}
