package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7037s0<T, K, V> implements C6842e.a<Map<K, Collection<V>>>, InterfaceCallableC6875n<Map<K, Collection<V>>> {
    private final InterfaceC6876o<? super K, ? extends Collection<V>> collectionFactory;
    private final InterfaceC6876o<? super T, ? extends K> keySelector;
    private final InterfaceCallableC6875n<? extends Map<K, Collection<V>>> mapFactory;
    private final C6842e<T> source;
    private final InterfaceC6876o<? super T, ? extends V> valueSelector;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s0$a */
    public static final class a<K, V> implements InterfaceC6876o<K, Collection<V>> {

        /* renamed from: a */
        public static final a<Object, Object> f21816a = new a<>();

        /* renamed from: g */
        public static <K, V> a<K, V> m23509g() {
            return (a<K, V>) f21816a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p336rx.functions.InterfaceC6876o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Collection<V> collectionM23510f = m23510f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return collectionM23510f;
        }

        /* renamed from: f */
        public Collection<V> m23510f(K k9) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s0$b */
    public static final class b<T, K, V> extends AbstractC7016o<T, Map<K, Collection<V>>> {

        /* renamed from: o */
        public final InterfaceC6876o<? super T, ? extends K> f21817o;

        /* renamed from: p */
        public final InterfaceC6876o<? super T, ? extends V> f21818p;

        /* renamed from: q */
        public final InterfaceC6876o<? super K, ? extends Collection<V>> f21819q;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21658n) {
                return;
            }
            try {
                K kCall = this.f21817o.call(t9);
                V vCall = this.f21818p.call(t9);
                Collection<V> collectionCall = (Collection) ((Map) this.f21615h).get(kCall);
                if (collectionCall == null) {
                    collectionCall = this.f21819q.call(kCall);
                    ((Map) this.f21615h).put(kCall, collectionCall);
                }
                collectionCall.add(vCall);
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC7140l<? super Map<K, Collection<V>>> abstractC7140l, Map<K, Collection<V>> map, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, InterfaceC6876o<? super K, ? extends Collection<V>> interfaceC6876o3) {
            super(abstractC7140l);
            this.f21615h = map;
            this.f21614g = true;
            this.f21817o = interfaceC6876o;
            this.f21818p = interfaceC6876o2;
            this.f21819q = interfaceC6876o3;
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7037s0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2) {
        this(c6842e, interfaceC6876o, interfaceC6876o2, null, a.m23509g());
    }

    @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Map<K, Collection<V>> mapCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return mapCall;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public C7037s0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, InterfaceCallableC6875n<? extends Map<K, Collection<V>>> interfaceCallableC6875n) {
        this(c6842e, interfaceC6876o, interfaceC6876o2, interfaceCallableC6875n, a.m23509g());
    }

    @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
    public Map<K, Collection<V>> call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HashMap map = new HashMap();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return map;
    }

    public void call(AbstractC7140l<? super Map<K, Collection<V>>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new b(abstractC7140l, this.mapFactory.call(), this.keySelector, this.valueSelector, this.collectionFactory).m23457T(this.source);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22956e(th);
            abstractC7140l.onError(th);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C7037s0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, InterfaceCallableC6875n<? extends Map<K, Collection<V>>> interfaceCallableC6875n, InterfaceC6876o<? super K, ? extends Collection<V>> interfaceC6876o3) {
        this.source = c6842e;
        this.keySelector = interfaceC6876o;
        this.valueSelector = interfaceC6876o2;
        if (interfaceCallableC6875n == null) {
            this.mapFactory = this;
        } else {
            this.mapFactory = interfaceCallableC6875n;
        }
        this.collectionFactory = interfaceC6876o3;
    }
}
