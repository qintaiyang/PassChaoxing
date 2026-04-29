package com.networkbench.agent.impl.kshark.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class LruCache<K, V> {
    private final LinkedHashMap<K, V> cache;
    private int evictionCount;
    private int hitCount;
    private final int maxSize;
    private int missCount;
    private int putCount;

    public final void evictAll() {
        this.cache.clear();
    }

    @Nullable
    public final V get(@Nullable K k11) {
        V v11 = this.cache.get(k11);
        if (v11 != null) {
            this.hitCount++;
            return v11;
        }
        this.missCount++;
        return null;
    }

    public final int getEvictionCount() {
        return this.evictionCount;
    }

    public final int getHitCount() {
        return this.hitCount;
    }

    public final int getMaxSize() {
        return this.maxSize;
    }

    public final int getMissCount() {
        return this.missCount;
    }

    public final int getPutCount() {
        return this.putCount;
    }

    public final int getSize() {
        return this.cache.size();
    }

    @Nullable
    public final V put(K k11, V v11) {
        this.putCount++;
        return this.cache.put(k11, v11);
    }

    @Nullable
    public final V remove(K k11) {
        return this.cache.remove(k11);
    }

    @NotNull
    public String toString() {
        int i11 = this.hitCount;
        int i12 = this.missCount + i11;
        int i13 = i12 != 0 ? (i11 * 100) / i12 : 0;
        C35677v0 c35677v0 = C35677v0.f133720a;
        String str = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(this.maxSize), Integer.valueOf(this.hitCount), Integer.valueOf(this.missCount), Integer.valueOf(i13)}, 4));
        C35645f0.m144268h(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public LruCache(int i11) {
        boolean z11;
        this.maxSize = i11;
        boolean z12 = true;
        if (i11 > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            this.cache = new LinkedHashMap<K, V>(i11, 0.75f, z12) { // from class: com.networkbench.agent.impl.kshark.internal.LruCache.2
                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
                    return getEntries();
                }

                public /* bridge */ Set getEntries() {
                    return super.entrySet();
                }

                public /* bridge */ Set getKeys() {
                    return super.keySet();
                }

                public /* bridge */ int getSize() {
                    return super.size();
                }

                public /* bridge */ Collection getValues() {
                    return super.values();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Set<K> keySet() {
                    return getKeys();
                }

                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(@Nullable Map.Entry<K, V> entry) {
                    if (size() > LruCache.this.getMaxSize()) {
                        LruCache lruCache = LruCache.this;
                        lruCache.evictionCount = lruCache.getEvictionCount() + 1;
                        return true;
                    }
                    return false;
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ int size() {
                    return getSize();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final /* bridge */ Collection<V> values() {
                    return getValues();
                }
            };
            return;
        }
        throw new IllegalArgumentException(("maxSize=" + i11 + " <= 0").toString());
    }
}
