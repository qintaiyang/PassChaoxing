package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.collection.LongSparseArray;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final /* synthetic */ class RelationUtil__RelationUtilKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <V> void recursiveFetchLongSparseArray(@NotNull LongSparseArray<V> map, boolean z11, @NotNull InterfaceC39210l<? super LongSparseArray<V>, C35487h2> fetchBlock) {
        int i11;
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(fetchBlock, "fetchBlock");
        LongSparseArray<? extends V> longSparseArray = new LongSparseArray<>(999);
        int size = map.size();
        int i12 = 0;
        loop0: while (true) {
            i11 = 0;
            while (i12 < size) {
                if (z11) {
                    longSparseArray.put(map.keyAt(i12), map.valueAt(i12));
                } else {
                    longSparseArray.put(map.keyAt(i12), null);
                }
                i12++;
                i11++;
                if (i11 == 999) {
                    fetchBlock.invoke(longSparseArray);
                    if (!z11) {
                        map.putAll(longSparseArray);
                    }
                    longSparseArray.clear();
                }
            }
            break loop0;
        }
        if (i11 > 0) {
            fetchBlock.invoke(longSparseArray);
            if (z11) {
                return;
            }
            map.putAll(longSparseArray);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchMap(@NotNull Map<K, V> map, boolean z11, @NotNull InterfaceC39210l<? super Map<K, V>, C35487h2> fetchBlock) {
        int i11;
        C35645f0.m144276p(map, "map");
        C35645f0.m144276p(fetchBlock, "fetchBlock");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        loop0: while (true) {
            i11 = 0;
            for (K k11 : map.keySet()) {
                if (z11) {
                    linkedHashMap.put(k11, map.get(k11));
                } else {
                    linkedHashMap.put(k11, null);
                }
                i11++;
                if (i11 == 999) {
                    fetchBlock.invoke(linkedHashMap);
                    if (!z11) {
                        map.putAll(linkedHashMap);
                    }
                    linkedHashMap.clear();
                }
            }
            break loop0;
        }
        if (i11 > 0) {
            fetchBlock.invoke(linkedHashMap);
            if (z11) {
                return;
            }
            map.putAll(linkedHashMap);
        }
    }
}
