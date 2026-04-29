package com.alibaba.sdk.android.httpdns.p070l;

import com.alibaba.sdk.android.httpdns.DegradationFilter;
import com.alibaba.sdk.android.httpdns.NotUseHttpDnsFilter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3841e {

    /* renamed from: a */
    DegradationFilter f7553a;

    /* renamed from: a */
    NotUseHttpDnsFilter f7554a;

    @Deprecated
    /* renamed from: a */
    public void m8306a(DegradationFilter degradationFilter) {
        this.f7553a = degradationFilter;
    }

    /* renamed from: a */
    public void m8307a(NotUseHttpDnsFilter notUseHttpDnsFilter) {
        this.f7554a = notUseHttpDnsFilter;
    }

    /* renamed from: a */
    public boolean m8308a(String str) {
        NotUseHttpDnsFilter notUseHttpDnsFilter = this.f7554a;
        if (notUseHttpDnsFilter != null && notUseHttpDnsFilter.notUseHttpDns(str)) {
            return true;
        }
        DegradationFilter degradationFilter = this.f7553a;
        return degradationFilter != null && degradationFilter.shouldDegradeHttpDNS(str);
    }
}
