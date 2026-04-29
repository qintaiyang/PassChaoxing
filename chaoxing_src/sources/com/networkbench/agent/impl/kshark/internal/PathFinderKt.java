package com.networkbench.agent.impl.kshark.internal;

import com.networkbench.agent.impl.kshark.HeapObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.C35384i0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.reflect.InterfaceC35725d;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p50.C38917b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class PathFinderKt {
    private static final List<String> skippablePrimitiveWrapperArrayTypes;

    static {
        Set setM143446u = C35424v1.m143446u(C35661n0.m144339d(Boolean.TYPE), C35661n0.m144339d(Character.TYPE), C35661n0.m144339d(Float.TYPE), C35661n0.m144339d(Double.TYPE), C35661n0.m144339d(Byte.TYPE), C35661n0.m144339d(Short.TYPE), C35661n0.m144339d(Integer.TYPE), C35661n0.m144339d(Long.TYPE));
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(setM143446u, 10));
        Iterator it = setM143446u.iterator();
        while (it.hasNext()) {
            arrayList.add(C38917b.m158881g((InterfaceC35725d) it.next()).getName() + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
        skippablePrimitiveWrapperArrayTypes = arrayList;
    }

    public static final boolean isSkippablePrimitiveWrapperArray(@NotNull HeapObject.HeapObjectArray isSkippablePrimitiveWrapperArray) {
        C35645f0.m144277q(isSkippablePrimitiveWrapperArray, "$this$isSkippablePrimitiveWrapperArray");
        return skippablePrimitiveWrapperArrayTypes.contains(isSkippablePrimitiveWrapperArray.getArrayClassName());
    }
}
