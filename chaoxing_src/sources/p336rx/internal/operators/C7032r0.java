package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Map;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceCallableC6875n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7032r0<T, K, V> implements C6842e.a<Map<K, V>>, InterfaceCallableC6875n<Map<K, V>> {
    final InterfaceC6876o<? super T, ? extends K> keySelector;
    final InterfaceCallableC6875n<? extends Map<K, V>> mapFactory;
    final C6842e<T> source;
    final InterfaceC6876o<? super T, ? extends V> valueSelector;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.r0$a */
    public static final class a<T, K, V> extends AbstractC7016o<T, Map<K, V>> {

        /* renamed from: o */
        public final InterfaceC6876o<? super T, ? extends K> f21788o;

        /* renamed from: p */
        public final InterfaceC6876o<? super T, ? extends V> f21789p;

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            if (this.f21658n) {
                return;
            }
            try {
                ((Map) this.f21615h).put(this.f21788o.call(t9), this.f21789p.call(t9));
            } catch (Throwable th) {
                C6847a.m22956e(th);
                unsubscribe();
                onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC7140l<? super Map<K, V>> abstractC7140l, Map<K, V> map, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2) {
            super(abstractC7140l);
            this.f21615h = map;
            this.f21614g = true;
            this.f21788o = interfaceC6876o;
            this.f21789p = interfaceC6876o2;
        }

        @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
        public void onStart() {
            m23798E(Long.MAX_VALUE);
        }
    }

    public C7032r0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2) {
        this(c6842e, interfaceC6876o, interfaceC6876o2, null);
    }

    @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        Map<K, V> mapCall = call();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return mapCall;
    }

    public C7032r0(C6842e<T> c6842e, InterfaceC6876o<? super T, ? extends K> interfaceC6876o, InterfaceC6876o<? super T, ? extends V> interfaceC6876o2, InterfaceCallableC6875n<? extends Map<K, V>> interfaceCallableC6875n) {
        this.source = c6842e;
        this.keySelector = interfaceC6876o;
        this.valueSelector = interfaceC6876o2;
        if (interfaceCallableC6875n == null) {
            this.mapFactory = this;
        } else {
            this.mapFactory = interfaceCallableC6875n;
        }
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        call((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // p336rx.functions.InterfaceCallableC6875n, java.util.concurrent.Callable
    public Map<K, V> call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        HashMap map = new HashMap();
        NBSRunnableInstrumentation.sufRunMethod(this);
        return map;
    }

    public void call(AbstractC7140l<? super Map<K, V>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            new a(abstractC7140l, this.mapFactory.call(), this.keySelector, this.valueSelector).m23457T(this.source);
            NBSRunnableInstrumentation.sufRunMethod(this);
        } catch (Throwable th) {
            C6847a.m22957f(th, abstractC7140l);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
