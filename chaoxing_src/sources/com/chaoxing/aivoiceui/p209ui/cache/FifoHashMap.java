package com.chaoxing.aivoiceui.p209ui.cache;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FifoHashMap<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;

    public FifoHashMap(int i11) {
        super(i11, 0.75f, true);
        this.maxCapacity = i11;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<K, V> entry) {
        if (size() > this.maxCapacity) {
            return true;
        }
        return false;
    }
}
