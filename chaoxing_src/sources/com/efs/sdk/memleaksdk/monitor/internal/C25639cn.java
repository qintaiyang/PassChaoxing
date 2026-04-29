package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25639cn<K, V> {

    /* renamed from: a */
    int f98023a;

    /* renamed from: b */
    final int f98024b;

    /* renamed from: c */
    private final LinkedHashMap<K, V> f98025c;

    /* renamed from: d */
    private int f98026d;

    /* renamed from: e */
    private int f98027e;

    /* renamed from: f */
    private int f98028f;

    @Nullable
    /* renamed from: a */
    public final V m104821a(@Nullable K k11) {
        V v11 = this.f98025c.get(k11);
        if (v11 != null) {
            this.f98027e++;
            return v11;
        }
        this.f98028f++;
        return null;
    }

    @NotNull
    public String toString() {
        int i11 = this.f98027e;
        int i12 = this.f98028f + i11;
        int i13 = i12 != 0 ? (i11 * 100) / i12 : 0;
        C35677v0 c35677v0 = C35677v0.f133720a;
        String str = String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Arrays.copyOf(new Object[]{Integer.valueOf(this.f98024b), Integer.valueOf(this.f98027e), Integer.valueOf(this.f98028f), Integer.valueOf(i13)}, 4));
        C35645f0.m144275o(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public C25639cn(int i11) {
        this.f98024b = i11;
        if (i11 > 0) {
            this.f98025c = new LinkedHashMap<K, V>(i11, 0.75f, true) { // from class: com.efs.sdk.memleaksdk.monitor.internal.cn.1
                /* renamed from: a */
                public Set m104823a() {
                    return super.entrySet();
                }

                /* renamed from: b */
                public Set m104824b() {
                    return super.keySet();
                }

                /* renamed from: c */
                public Collection m104825c() {
                    return super.values();
                }

                /* renamed from: d */
                public int m104826d() {
                    return super.size();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<Map.Entry<K, V>> entrySet() {
                    return m104823a();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Set<K> keySet() {
                    return m104824b();
                }

                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(@Nullable Map.Entry<K, V> entry) {
                    int size = size();
                    C25639cn c25639cn = C25639cn.this;
                    if (size > c25639cn.f98024b) {
                        c25639cn.f98023a++;
                        return true;
                    }
                    return false;
                }

                @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final int size() {
                    return m104826d();
                }

                @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
                public final Collection<V> values() {
                    return m104825c();
                }
            };
            return;
        }
        throw new IllegalArgumentException(("maxSize=" + i11 + " <= 0").toString());
    }

    @Nullable
    /* renamed from: a */
    public final V m104822a(K k11, V v11) {
        this.f98026d++;
        return this.f98025c.put(k11, v11);
    }
}
