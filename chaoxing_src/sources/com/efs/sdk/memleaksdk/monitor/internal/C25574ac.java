package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.Locale;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25574ac extends AbstractC25576ae {

    /* renamed from: b */
    private float f97391b = 0.0f;

    /* renamed from: c */
    private int f97392c = 0;

    /* renamed from: c */
    public void m104456c() {
        this.f97391b = 0.0f;
        this.f97392c = 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: b */
    public boolean mo104453b() {
        float f11 = C25579ah.f97404i.f97410e;
        if (f11 <= m104668a().getHeapThreshold() || f11 < this.f97391b - 0.05f) {
            m104456c();
        } else {
            int i11 = this.f97392c + 1;
            this.f97392c = i11;
            Locale locale = Locale.US;
            Integer numValueOf = Integer.valueOf(i11);
            Float fValueOf = Float.valueOf(f11);
            C25580ai c25580ai = C25580ai.f97416a;
            C25661g.m104975c("UMonitor.Heap", String.format(locale, "match overThresholdCount: %d, heapRatio: %f, used: %fMB, max: %fMB", numValueOf, fValueOf, Float.valueOf(c25580ai.mo104464b(C25579ah.f97404i.f97409d)), Float.valueOf(c25580ai.mo104464b(C25579ah.f97404i.f97406a))));
        }
        this.f97391b = f11;
        return this.f97392c >= m104668a().getMaxOverThresholdCount();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: d */
    public String mo104455d() {
        return "reason_heap_memory";
    }
}
