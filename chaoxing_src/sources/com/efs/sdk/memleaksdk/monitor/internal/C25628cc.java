package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cc */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25628cc {

    /* renamed from: a */
    private final InterfaceC25592au f97926a;

    public C25628cc(@NotNull InterfaceC25592au graph) {
        C35645f0.m144276p(graph, "graph");
        this.f97926a = graph;
    }

    @NotNull
    /* renamed from: a */
    public final Map<Long, Integer> m104761a() {
        C25591at c25591atM104612b;
        C25594aw c25594aw;
        Long lM104633c;
        C25594aw c25594aw2;
        C25594aw c25594aw3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AbstractC25593av.b bVarMo104577a = this.f97926a.mo104577a("sun.misc.Cleaner");
        if (bVarMo104577a != null) {
            for (AbstractC25593av.c cVar : bVarMo104577a.m104600l()) {
                C25591at c25591atM104612b2 = cVar.m104612b("sun.misc.Cleaner", "thunk");
                Long lM104634d = null;
                Long lM104634d2 = (c25591atM104612b2 == null || (c25594aw3 = c25591atM104612b2.f97623c) == null) ? null : c25594aw3.m104634d();
                C25591at c25591atM104612b3 = cVar.m104612b("java.lang.ref.Reference", "referent");
                if (c25591atM104612b3 != null && (c25594aw2 = c25591atM104612b3.f97623c) != null) {
                    lM104634d = c25594aw2.m104634d();
                }
                if (lM104634d2 != null && lM104634d != null) {
                    AbstractC25593av abstractC25593avM104636f = c25591atM104612b2.f97623c.m104636f();
                    if (abstractC25593avM104636f instanceof AbstractC25593av.c) {
                        AbstractC25593av.c cVar2 = (AbstractC25593av.c) abstractC25593avM104636f;
                        if (cVar2.m104611a("libcore.util.NativeAllocationRegistry$CleanerThunk") && (c25591atM104612b = cVar2.m104612b("libcore.util.NativeAllocationRegistry$CleanerThunk", "this$0")) != null && c25591atM104612b.f97623c.m104635e()) {
                            AbstractC25593av abstractC25593avM104636f2 = c25591atM104612b.f97623c.m104636f();
                            if (abstractC25593avM104636f2 instanceof AbstractC25593av.c) {
                                AbstractC25593av.c cVar3 = (AbstractC25593av.c) abstractC25593avM104636f2;
                                if (cVar3.m104611a("libcore.util.NativeAllocationRegistry")) {
                                    Integer num = (Integer) linkedHashMap.get(lM104634d);
                                    int iLongValue = 0;
                                    int iIntValue = num != null ? num.intValue() : 0;
                                    C25591at c25591atM104612b4 = cVar3.m104612b("libcore.util.NativeAllocationRegistry", "size");
                                    if (c25591atM104612b4 != null && (c25594aw = c25591atM104612b4.f97623c) != null && (lM104633c = c25594aw.m104633c()) != null) {
                                        iLongValue = (int) lM104633c.longValue();
                                    }
                                    linkedHashMap.put(lM104634d, Integer.valueOf(iIntValue + iLongValue));
                                }
                            }
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
