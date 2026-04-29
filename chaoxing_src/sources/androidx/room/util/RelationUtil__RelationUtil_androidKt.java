package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class RelationUtil__RelationUtil_androidKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchArrayMap(@NotNull ArrayMap<K, V> map, boolean z11, @NotNull InterfaceC39210l<? super ArrayMap<K, V>, C35487h2> fetchBlock) {
        int i11;
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(fetchBlock, "fetchBlock");
        ArrayMap arrayMap = new ArrayMap(999);
        int size = map.size();
        int i12 = 0;
        loop0: while (true) {
            i11 = 0;
            while (i12 < size) {
                if (z11) {
                    arrayMap.put(map.keyAt(i12), map.valueAt(i12));
                } else {
                    arrayMap.put(map.keyAt(i12), null);
                }
                i12++;
                i11++;
                if (i11 == 999) {
                    fetchBlock.invoke(arrayMap);
                    if (!z11) {
                        map.putAll((Map) arrayMap);
                    }
                    arrayMap.clear();
                }
            }
            break loop0;
        }
        if (i11 > 0) {
            fetchBlock.invoke(arrayMap);
            if (z11) {
                return;
            }
            map.putAll((Map) arrayMap);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchHashMap(@NotNull HashMap<K, V> map, boolean z11, @NotNull InterfaceC39210l<? super HashMap<K, V>, C35487h2> fetchBlock) {
        int i11;
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(fetchBlock, "fetchBlock");
        HashMap map2 = new HashMap(999);
        loop0: while (true) {
            i11 = 0;
            for (K k11 : map.keySet()) {
                C35645f0.m144275o(k11, "next(...)");
                if (z11) {
                    map2.put(k11, map.get(k11));
                } else {
                    map2.put(k11, null);
                }
                i11++;
                if (i11 == 999) {
                    fetchBlock.invoke(map2);
                    if (!z11) {
                        map.putAll(map2);
                    }
                    map2.clear();
                }
            }
            break loop0;
        }
        if (i11 > 0) {
            fetchBlock.invoke(map2);
            if (z11) {
                return;
            }
            map.putAll(map2);
        }
    }
}
