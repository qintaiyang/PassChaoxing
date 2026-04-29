package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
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

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25641cp {

    /* renamed from: a */
    private static final List<String> f98062a;

    static {
        Set setM143446u = C35424v1.m143446u(C35661n0.m144339d(Boolean.TYPE), C35661n0.m144339d(Character.TYPE), C35661n0.m144339d(Float.TYPE), C35661n0.m144339d(Double.TYPE), C35661n0.m144339d(Byte.TYPE), C35661n0.m144339d(Short.TYPE), C35661n0.m144339d(Integer.TYPE), C35661n0.m144339d(Long.TYPE));
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(setM143446u, 10));
        Iterator it = setM143446u.iterator();
        while (it.hasNext()) {
            arrayList.add(C38917b.m158881g((InterfaceC35725d) it.next()).getName() + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
        f98062a = arrayList;
    }

    /* renamed from: a */
    public static final boolean m104847a(@NotNull AbstractC25593av.d isSkippablePrimitiveWrapperArray) {
        C35645f0.m144276p(isSkippablePrimitiveWrapperArray, "$this$isSkippablePrimitiveWrapperArray");
        return f98062a.contains(isSkippablePrimitiveWrapperArray.m104625f());
    }
}
