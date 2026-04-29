package androidx.collection;

import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import r50.InterfaceC39458g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class MutableMapEntry<K, V> implements Map.Entry<K, V>, InterfaceC39458g.a {
    private final int index;

    @NotNull
    private final Object[] keys;

    @NotNull
    private final Object[] values;

    public MutableMapEntry(@NotNull Object[] keys, @NotNull Object[] values, int i11) {
        C35645f0.m144276p(keys, "keys");
        C35645f0.m144276p(values, "values");
        this.keys = keys;
        this.values = values;
        this.index = i11;
    }

    public final int getIndex() {
        return this.index;
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return (K) this.keys[this.index];
    }

    @NotNull
    public final Object[] getKeys() {
        return this.keys;
    }

    @Override // java.util.Map.Entry
    public V getValue() {
        return (V) this.values[this.index];
    }

    @NotNull
    public final Object[] getValues() {
        return this.values;
    }

    @Override // java.util.Map.Entry
    public V setValue(V v11) {
        Object[] objArr = this.values;
        int i11 = this.index;
        V v12 = (V) objArr[i11];
        objArr[i11] = v11;
        return v12;
    }

    public static /* synthetic */ void getKey$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }
}
