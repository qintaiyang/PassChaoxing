package com.taobao.accs.internal;

import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30257l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.internal.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30209a implements C30257l.b {

    /* renamed from: a */
    final /* synthetic */ ACCSManagerImpl f114932a;

    @Override // com.taobao.accs.utl.C30257l.b
    /* renamed from: a */
    public void mo122361a() {
        try {
            ALog.m122467e(ACCSManagerImpl.f114921c, "onForeState", new Object[0]);
            if (AccsClientConfig.getConfigByTag(this.f114932a.f114923b).isForePingEnable()) {
                ACCSManagerImpl aCCSManagerImpl = this.f114932a;
                aCCSManagerImpl.m122345a(aCCSManagerImpl.f114924d);
            }
        } catch (Exception e11) {
            ALog.m122466e(ACCSManagerImpl.f114921c, "onForeState error, Error:", e11, new Object[0]);
        }
    }

    public C30209a(ACCSManagerImpl aCCSManagerImpl) {
        this.f114932a = aCCSManagerImpl;
    }

    @Override // com.taobao.accs.utl.C30257l.b
    /* renamed from: b */
    public void mo122362b() {
        ALog.m122467e(ACCSManagerImpl.f114921c, "onBackState", new Object[0]);
    }
}
