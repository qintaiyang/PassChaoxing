package anet.channel.strategy.utils;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class SerialLruCache<K, V> extends LinkedHashMap<K, V> {

    /* renamed from: a */
    private int f2412a;

    public SerialLruCache(LinkedHashMap<K, V> linkedHashMap, int i11) {
        super(linkedHashMap);
        this.f2412a = i11;
    }

    public boolean entryRemoved(Map.Entry<K, V> entry) {
        return true;
    }

    @Deprecated
    public SerialLruCache(LinkedHashMap<K, V> linkedHashMap) {
        this(linkedHashMap, 256);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.f2412a) {
            return entryRemoved(entry);
        }
        return false;
    }

    public SerialLruCache(int i11) {
        super(i11 + 1, 1.0f, true);
        this.f2412a = i11;
    }
}
