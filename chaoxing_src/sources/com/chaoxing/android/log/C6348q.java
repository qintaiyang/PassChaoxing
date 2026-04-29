package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6348q<K, V> implements InterfaceC6349r<Map<K, V>> {
    @Override // com.chaoxing.android.log.InterfaceC6349r
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String map(@NonNull Map<K, V> map) {
        String str;
        if (map.size() == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[\n");
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            sb2.append("    ");
            sb2.append(m23013b(it.next()));
            if (it.hasNext()) {
                str = ",\n";
            } else {
                str = "\n";
            }
            sb2.append(str);
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Nullable
    /* renamed from: b */
    public String m23013b(Map.Entry<K, V> entry) {
        String string;
        K key = entry.getKey();
        V value = entry.getValue();
        StringBuilder sb2 = new StringBuilder();
        String string2 = null;
        if (key != null) {
            string = key.toString();
        } else {
            string = null;
        }
        sb2.append(string);
        sb2.append("=");
        if (value != null) {
            string2 = value.toString();
        }
        sb2.append(string2);
        return sb2.toString();
    }
}
