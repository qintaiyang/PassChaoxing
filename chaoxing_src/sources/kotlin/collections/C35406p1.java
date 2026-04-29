package kotlin.collections;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,111:1\n348#2,6:112\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MutableMapWithDefaultImpl\n*L\n108#1:112,6\n*E\n"})
/* renamed from: kotlin.collections.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35406p1<K, V> implements InterfaceC35403o1<K, V> {

    /* renamed from: a */
    @NotNull
    public final Map<K, V> f133448a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<K, V> f133449b;

    /* JADX WARN: Multi-variable type inference failed */
    public C35406p1(@NotNull Map<K, V> map, @NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(interfaceC39210l, "default");
        this.f133448a = map;
        this.f133449b = interfaceC39210l;
    }

    @Override // kotlin.collections.InterfaceC35403o1, kotlin.collections.InterfaceC35376f1
    @NotNull
    /* renamed from: e */
    public Map<K, V> mo142504e() {
        return this.f133448a;
    }

    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        C35645f0.m144276p(from, "from");
        mo142504e().putAll(from);
    }

    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> m142823a() {
        return mo142504e().entrySet();
    }

    @NotNull
    /* renamed from: c */
    public Set<K> m142824c() {
        return mo142504e().keySet();
    }

    @Override // java.util.Map
    public void clear() {
        mo142504e().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return mo142504e().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return mo142504e().containsValue(obj);
    }

    /* renamed from: d */
    public int m142825d() {
        return mo142504e().size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m142823a();
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object obj) {
        return mo142504e().equals(obj);
    }

    @Override // kotlin.collections.InterfaceC35376f1
    /* renamed from: f */
    public V mo142505f(K k11) {
        Map<K, V> mapMo142504e = mo142504e();
        V v11 = mapMo142504e.get(k11);
        if (v11 == null && !mapMo142504e.containsKey(k11)) {
            return this.f133449b.invoke(k11);
        }
        return v11;
    }

    @NotNull
    /* renamed from: g */
    public Collection<V> m142826g() {
        return mo142504e().values();
    }

    @Override // java.util.Map
    @Nullable
    public V get(Object obj) {
        return mo142504e().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return mo142504e().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return mo142504e().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m142824c();
    }

    @Override // java.util.Map
    @Nullable
    public V put(K k11, V v11) {
        return mo142504e().put(k11, v11);
    }

    @Override // java.util.Map
    @Nullable
    public V remove(Object obj) {
        return mo142504e().remove(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m142825d();
    }

    @NotNull
    public String toString() {
        return mo142504e().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m142826g();
    }
}
