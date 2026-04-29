package androidx.room.util;

import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import java.util.HashMap;
import java.util.Map;
import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RelationUtil {
    public static final int MAX_BIND_PARAMETER_CNT = 999;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchArrayMap(@NotNull ArrayMap<K, V> arrayMap, boolean z11, @NotNull InterfaceC39210l<? super ArrayMap<K, V>, C35487h2> interfaceC39210l) {
        RelationUtil__RelationUtil_androidKt.recursiveFetchArrayMap(arrayMap, z11, interfaceC39210l);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchHashMap(@NotNull HashMap<K, V> map, boolean z11, @NotNull InterfaceC39210l<? super HashMap<K, V>, C35487h2> interfaceC39210l) {
        RelationUtil__RelationUtil_androidKt.recursiveFetchHashMap(map, z11, interfaceC39210l);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <V> void recursiveFetchLongSparseArray(@NotNull LongSparseArray<V> longSparseArray, boolean z11, @NotNull InterfaceC39210l<? super LongSparseArray<V>, C35487h2> interfaceC39210l) {
        RelationUtil__RelationUtilKt.recursiveFetchLongSparseArray(longSparseArray, z11, interfaceC39210l);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static final <K, V> void recursiveFetchMap(@NotNull Map<K, V> map, boolean z11, @NotNull InterfaceC39210l<? super Map<K, V>, C35487h2> interfaceC39210l) {
        RelationUtil__RelationUtilKt.recursiveFetchMap(map, z11, interfaceC39210l);
    }
}
