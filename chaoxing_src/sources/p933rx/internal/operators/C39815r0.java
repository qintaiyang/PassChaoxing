package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceCallableC39658n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39815r0<T, K, V> implements C39625e.a<Map<K, V>>, InterfaceCallableC39658n<Map<K, V>> {
    final InterfaceC39659o<? super T, ? extends K> keySelector;
    final InterfaceCallableC39658n<? extends Map<K, V>> mapFactory;
    final C39625e<T> source;
    final InterfaceC39659o<? super T, ? extends V> valueSelector;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.r0$a */
    public static final class a<T, K, V> extends AbstractC39799o<T, Map<K, V>> {

        /* renamed from: o */
        public final InterfaceC39659o<? super T, ? extends K> f145012o;

        /* renamed from: p */
        public final InterfaceC39659o<? super T, ? extends V> f145013p;

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            if (this.f144882n) {
                return;
            }
            try {
                ((Map) this.f144839h).put(this.f145012o.call(t11), this.f145013p.call(t11));
            } catch (Throwable th2) {
                C39630a.m161402e(th2);
                unsubscribe();
                onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC39923l<? super Map<K, V>> abstractC39923l, Map<K, V> map, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2) {
            super(abstractC39923l);
            this.f144839h = map;
            this.f144838g = true;
            this.f145012o = interfaceC39659o;
            this.f145013p = interfaceC39659o2;
        }

        @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
        public void onStart() {
            m162244E(Long.MAX_VALUE);
        }
    }

    public C39815r0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2) {
        this(c39625e, interfaceC39659o, interfaceC39659o2, null);
    }

    @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Map<K, V> mapCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return mapCall;
    }

    public C39815r0(C39625e<T> c39625e, InterfaceC39659o<? super T, ? extends K> interfaceC39659o, InterfaceC39659o<? super T, ? extends V> interfaceC39659o2, InterfaceCallableC39658n<? extends Map<K, V>> interfaceCallableC39658n) {
        this.source = c39625e;
        this.keySelector = interfaceC39659o;
        this.valueSelector = interfaceC39659o2;
        if (interfaceCallableC39658n == null) {
            this.mapFactory = this;
        } else {
            this.mapFactory = interfaceCallableC39658n;
        }
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // p933rx.functions.InterfaceCallableC39658n, java.util.concurrent.Callable
    public Map<K, V> call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HashMap map = new HashMap();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return map;
    }

    public void call(AbstractC39923l<? super Map<K, V>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new a(abstractC39923l, this.mapFactory.call(), this.keySelector, this.valueSelector).m161903T(this.source);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th2) {
            C39630a.m161403f(th2, abstractC39923l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
