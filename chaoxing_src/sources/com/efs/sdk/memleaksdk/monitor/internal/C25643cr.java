package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.AbstractC25593av;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.cr */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25643cr {

    /* renamed from: a */
    private final InterfaceC25592au f98079a;

    public C25643cr(@NotNull InterfaceC25592au graph) {
        C35645f0.m144276p(graph, "graph");
        this.f98079a = graph;
    }

    /* renamed from: a */
    public final int m104855a(long j11) throws IllegalArgumentException {
        C25594aw c25594aw;
        AbstractC25593av abstractC25593avMo104578a = this.f98079a.mo104578a(j11);
        Long lValueOf = null;
        if (abstractC25593avMo104578a instanceof AbstractC25593av.c) {
            AbstractC25593av.c cVar = (AbstractC25593av.c) abstractC25593avMo104578a;
            if (!C35645f0.m144267g(cVar.m104616h(), "java.lang.String")) {
                return cVar.m104617i().m104595g();
            }
            C25591at c25591atM104612b = cVar.m104612b("java.lang.String", "value");
            if (c25591atM104612b != null && (c25594aw = c25591atM104612b.f97623c) != null) {
                lValueOf = c25594aw.m104634d();
            }
            return cVar.m104617i().m104595g() + (lValueOf != null ? m104855a(lValueOf.longValue()) : 0);
        }
        if (!(abstractC25593avMo104578a instanceof AbstractC25593av.d)) {
            if (abstractC25593avMo104578a instanceof AbstractC25593av.e) {
                return ((AbstractC25593av.e) abstractC25593avMo104578a).m104628f();
            }
            if (abstractC25593avMo104578a instanceof AbstractC25593av.b) {
                return abstractC25593avMo104578a.mo104587c();
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC25593av.d dVar = (AbstractC25593av.d) abstractC25593avMo104578a;
        if (!C25641cp.m104847a(dVar)) {
            return dVar.m104626g();
        }
        long[] jArr = dVar.mo104586b().f97703a;
        int length = jArr.length * this.f98079a.mo104576a();
        int length2 = jArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length2) {
                break;
            }
            long j12 = jArr[i11];
            if (j12 != 0) {
                lValueOf = Long.valueOf(j12);
                break;
            }
            i11++;
        }
        if (lValueOf == null) {
            return length;
        }
        int iM104855a = m104855a(lValueOf.longValue());
        int length3 = jArr.length;
        int i12 = 0;
        while (i < length3) {
            if (jArr[i] != 0) {
                i12++;
            }
            i++;
        }
        return length + (iM104855a * i12);
    }
}
