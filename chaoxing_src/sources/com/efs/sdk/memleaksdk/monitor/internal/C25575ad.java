package com.efs.sdk.memleaksdk.monitor.internal;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25575ad extends AbstractC25576ae {

    /* renamed from: b */
    private String f97393b;

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: b */
    public boolean mo104453b() {
        if (C25579ah.f97404i.f97410e > m104668a().getForceDumpJavaHeapMaxThreshold()) {
            this.f97393b = "high watermark";
            C25661g.m104976d("UMonitor.HugeMem", "match: huge memory allocated detected, high memory watermark, force dump analysis!");
            return true;
        }
        if (C25579ah.f97405j.f97406a == 0 || r0.f97409d - r1.f97409d <= C25580ai.f97417b.m104462a(m104668a().getForceDumpJavaHeapDeltaThreshold())) {
            return false;
        }
        this.f97393b = "delta";
        C25661g.m104976d("UMonitor.HugeMem", "match: huge memory allocated detected, over the delta threshold!");
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: d */
    public String mo104455d() {
        return "reason_huge_memory_" + this.f97393b;
    }
}
