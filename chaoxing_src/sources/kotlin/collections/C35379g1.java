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
@InterfaceC35673t0({"SMAP\nMapWithDefault.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapWithDefaultImpl\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,111:1\n348#2,6:112\n*S KotlinDebug\n*F\n+ 1 MapWithDefault.kt\nkotlin/collections/MapWithDefaultImpl\n*L\n87#1:112,6\n*E\n"})
/* renamed from: kotlin.collections.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35379g1<K, V> implements InterfaceC35376f1<K, V> {

    /* renamed from: a */
    @NotNull
    public final Map<K, V> f133428a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC39210l<K, V> f133429b;

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35379g1(@NotNull Map<K, ? extends V> map, @NotNull InterfaceC39210l<? super K, ? extends V> interfaceC39210l) {
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(interfaceC39210l, "default");
        this.f133428a = map;
        this.f133429b = interfaceC39210l;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.collections.InterfaceC35376f1
    @NotNull
    /* renamed from: e */
    public Map<K, V> mo142504e() {
        return this.f133428a;
    }

    @Override // java.util.Map
    public V put(K k11, V v11) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @NotNull
    /* renamed from: a */
    public Set<Map.Entry<K, V>> m142522a() {
        return mo142504e().entrySet();
    }

    @NotNull
    /* renamed from: c */
    public Set<K> m142523c() {
        return mo142504e().keySet();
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
    public int m142524d() {
        return mo142504e().size();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m142522a();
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
            return this.f133429b.invoke(k11);
        }
        return v11;
    }

    @NotNull
    /* renamed from: g */
    public Collection<V> m142525g() {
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
        return m142523c();
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return m142524d();
    }

    @NotNull
    public String toString() {
        return mo142504e().toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m142525g();
    }
}
