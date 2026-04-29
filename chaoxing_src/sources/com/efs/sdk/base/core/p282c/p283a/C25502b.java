package com.efs.sdk.base.core.p282c.p283a;

import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.model.LogDto;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25502b extends AbstractC25501a {
    @Override // com.efs.sdk.base.core.p282c.p283a.AbstractC25501a
    /* renamed from: a */
    public final void mo104277a(LogDto logDto) {
        if (logDto.isSendImediately()) {
            m104278b(logDto);
        } else {
            CacheManager.getInstance().put(logDto);
        }
    }
}
