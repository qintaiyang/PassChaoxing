package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.C25579ah;
import java.util.Locale;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25577af extends AbstractC25576ae {
    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: b */
    public boolean mo104453b() {
        C25579ah.b bVar = C25579ah.f97402g;
        float deviceMemoryThreshold = m104668a().getDeviceMemoryThreshold();
        float f11 = bVar.f97414d;
        if (f11 < deviceMemoryThreshold) {
            C25661g.m104975c("UMonitor.PSS", String.format(Locale.US, "device memory threshold: %f, rate: %f", Float.valueOf(deviceMemoryThreshold), Float.valueOf(bVar.f97414d)));
        } else if (f11 < 0.1f) {
            C25661g.m104975c("UMonitor.PSS", "mem info rate < 10%");
        } else if (f11 < 0.15f) {
            C25661g.m104973b("UMonitor.PSS", "mem info rate < 15%");
        } else if (f11 < 0.2f) {
            C25661g.m104973b("UMonitor.PSS", "mem info rate < 20%");
        } else if (f11 < 0.3f) {
            C25661g.m104973b("UMonitor.PSS", "mem info rate < 30%");
        }
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.AbstractC25576ae
    /* renamed from: d */
    public String mo104455d() {
        return "reason_physical_memory";
    }
}
