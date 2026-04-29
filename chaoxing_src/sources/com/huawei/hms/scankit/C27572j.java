package com.huawei.hms.scankit;

import com.huawei.hms.scankit.p319p.C27664j0;
import com.huawei.hms.scankit.p319p.C27718o4;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27572j implements C27664j0.e {

    /* renamed from: a */
    private C27563d f103850a;

    @Override // com.huawei.hms.scankit.p319p.C27664j0.e
    /* renamed from: a */
    public void mo110992a(byte[] bArr) {
        C27718o4.m111789a("scan-time", "request frame time:" + System.currentTimeMillis());
        this.f103850a.m110921a().obtainMessage(C27555R.id.scankit_decode, bArr).sendToTarget();
    }

    public C27572j(C27563d c27563d) {
        this.f103850a = c27563d;
    }
}
