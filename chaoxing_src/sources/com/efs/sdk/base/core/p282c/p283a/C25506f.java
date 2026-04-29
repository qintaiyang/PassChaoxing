package com.efs.sdk.base.core.p282c.p283a;

import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.config.remote.RemoteConfig;
import com.efs.sdk.base.core.model.LogDto;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25506f extends AbstractC25501a {
    @Override // com.efs.sdk.base.core.p282c.p283a.AbstractC25501a
    /* renamed from: a */
    public final void mo104277a(LogDto logDto) {
        double dDoubleValue;
        Double d11;
        C25520b c25520bM104308a = C25520b.m104308a();
        String logType = logDto.getLogType();
        RemoteConfig remoteConfig = c25520bM104308a.f97192d;
        if (remoteConfig.mUploadSampleRateMap.containsKey(logType) && (d11 = remoteConfig.mUploadSampleRateMap.get(logType)) != null) {
            dDoubleValue = d11.doubleValue();
        } else {
            dDoubleValue = 100.0d;
        }
        if (C25520b.f97189a.nextDouble() * 100.0d <= dDoubleValue) {
            m104278b(logDto);
        }
    }
}
