package kotlin.collections;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.InterfaceC35332b1;
import org.jetbrains.annotations.Nullable;
import r50.InterfaceC39458g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.1")
/* renamed from: kotlin.collections.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC35383i<K, V> extends AbstractMap<K, V> implements Map<K, V>, InterfaceC39458g {
    /* renamed from: a */
    public abstract Set<Map.Entry<K, V>> mo142565a();

    @Override // java.util.AbstractMap, java.util.Map
    @Nullable
    public abstract V put(K k11, V v11);

    /* renamed from: c */
    public /* bridge */ Set<Object> mo142566c() {
        return super.keySet();
    }

    /* renamed from: d */
    public /* bridge */ int mo142567d() {
        return super.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return mo142565a();
    }

    /* renamed from: g */
    public /* bridge */ Collection<Object> m142568g() {
        return super.values();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return (Set<K>) mo142566c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return mo142567d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<V> values() {
        return (Collection<V>) m142568g();
    }
}
