package com.chaoxing.core.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LRUCache<K, V> {

    /* renamed from: c */
    public static final float f20980c = 0.75f;

    /* renamed from: a */
    public LinkedHashMap<K, V> f20981a;

    /* renamed from: b */
    public int f20982b;

    /* renamed from: b */
    public synchronized void m24651b() {
        try {
            for (Map.Entry<K, V> entry : this.f20981a.entrySet()) {
                m24652c(entry.getKey(), entry.getValue());
            }
            this.f20981a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized V m24653d(K key) {
        return this.f20981a.get(key);
    }

    /* renamed from: e */
    public synchronized Collection<Map.Entry<K, V>> m24654e() {
        return new ArrayList(this.f20981a.entrySet());
    }

    /* renamed from: f */
    public synchronized void m24655f(K key, V value) {
        V vPut = this.f20981a.put(key, value);
        if (vPut != null) {
            m24652c(key, vPut);
        }
    }

    /* renamed from: g */
    public synchronized int m24656g() {
        return this.f20981a.size();
    }

    public LRUCache(int cacheSize) {
        this.f20982b = cacheSize;
        this.f20981a = new LinkedHashMap<K, V>(((int) Math.ceil(cacheSize / 0.75f)) + 1, 0.75f, true) { // from class: com.chaoxing.core.util.LRUCache.1
            private static final long serialVersionUID = 1;

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<K, V> eldest) {
                boolean z11;
                if (size() > LRUCache.this.f20982b) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    LRUCache.this.m24652c(eldest.getKey(), eldest.getValue());
                }
                return z11;
            }
        };
    }

    /* renamed from: c */
    public void m24652c(K key, V value) {
    }
}
