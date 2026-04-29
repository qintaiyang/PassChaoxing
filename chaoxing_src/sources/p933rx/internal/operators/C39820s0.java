package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39820s0<T, K, V> implements C39625e.a<Map<K, Collection<V>>>, InterfaceCallableC39658n<Map<K, Collection<V>>> {
    private final InterfaceC39659o<? super K, ? extends Collection<V>> collectionFactory;
    private final InterfaceC39659o<? super T, ? extends K> keySelector;
    private final InterfaceCallableC39658n<? extends Map<K, Collection<V>>> mapFactory;
    private final C39625e<T> source;
    private final InterfaceC39659o<? super T, ? extends V> valueSelector;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.s0$a */
    public static final class a<K, V> implements InterfaceC39659o<K, Collection<V>> {

        /* renamed from: a */
        public static final a<Object, Object> f145040a = new a<>();

        /* renamed from: g */
        public static <K, V> a<K, V> m161955g() {
            return (a<K, V>) f145040a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p933rx.functions.InterfaceC39659o
        public /* bridge */ /* synthetic */ Object call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Collection<V> collectionM161956f = m161956f(obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return collectionM161956f;
        }

        /* renamed from: f */
        public Collection<V> m161956f(K k11) {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.s0$b */
    public static final class b<T, K, V> extends AbstractC39799o<T, Map<K, Collection<V>>> {

        /* renamed from: o */
        public final InterfaceC39659o<? super T, ? extends K> f145041o;

        /* renamed from: p */
        public final InterfaceC39659o<? super T, ? extends V> f145042p;

        /* renamed from: q */
        public final InterfaceC39659o<? super K, ? extends Collection<V>> f145043q;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144882n) {
                return;
            }
            try {
                K kCall = this.f145041o.call(t11);
                V vCall = this.f145042p.call(t11);
                Collection<V> collectionCall = (Collection) ((Map) this.f144839h).get(kCall);
                if (collectionCall == null) {
                    collectionCall = this.f145043q.call(kCall);
                    ((Map) this.f144839h).put(kCall, collectionCall);
                }
                collectionCall.add(vCall);
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC39923l<? super Map<K, Collection<V>>> abstractC39923l, Map<K, Collection<V>> map, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, InterfaceC39659o<? super K, ? extends Collection<V>> interfaceC39659o3) {
            super(abstractC39923l);
            this.f144839h = map;
            this.f144838g = true;
            this.f145041o = interfaceC39659o;
            this.f145042p = interfaceC39659o2;
            this.f145043q = interfaceC39659o3;
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39820s0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2) {
        this(c39625e, interfaceC39659o, interfaceC39659o2, null, a.m161955g());
    }

    @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Map<K, Collection<V>> mapCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return mapCall;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    public C39820s0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, InterfaceCallableC39658n<? extends Map<K, Collection<V>>> interfaceCallableC39658n) {
        this(c39625e, interfaceC39659o, interfaceC39659o2, interfaceCallableC39658n, a.m161955g());
    }

    @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
    public Map<K, Collection<V>> call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HashMap map = new HashMap();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return map;
    }

    public void call(AbstractC39923l<? super Map<K, Collection<V>>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new b(abstractC39923l, this.mapFactory.call(), this.keySelector, this.valueSelector, this.collectionFactory).m161903T(this.source);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161402e(th2);
            abstractC39923l.onError(th2);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C39820s0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, InterfaceCallableC39658n<? extends Map<K, Collection<V>>> interfaceCallableC39658n, InterfaceC39659o<? super K, ? extends Collection<V>> interfaceC39659o3) {
        this.source = c39625e;
        this.keySelector = interfaceC39659o;
        this.valueSelector = interfaceC39659o2;
        if (interfaceCallableC39658n == null) {
            this.mapFactory = this;
        } else {
            this.mapFactory = interfaceCallableC39658n;
        }
        this.collectionFactory = interfaceC39659o3;
    }
}
