package com.efs.sdk.base.core.p282c.p283a;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.util.C25540b;
import com.efs.sdk.base.core.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25503c extends AbstractC25501a {
    /* renamed from: c */
    private static boolean m104279c(LogDto logDto) {
        if (logDto.isCp() || ((1 == logDto.getLogProtocol() && !logDto.isSendImediately()) || 1 == logDto.getLogBodyType())) {
            return true;
        }
        return false;
    }

    @Override // com.efs.sdk.base.core.p282c.p283a.AbstractC25501a
    /* renamed from: a */
    public final void mo104277a(LogDto logDto) throws IOException {
        if (m104279c(logDto)) {
            m104278b(logDto);
            return;
        }
        byte[] bArrM104394a = C25540b.m104394a(logDto.getData());
        if (bArrM104394a == null) {
            Log.m104367w("efs.base", "gzip error");
            m104278b(logDto);
        } else {
            logDto.setData(bArrM104394a);
            logDto.setCp("gzip");
            m104278b(logDto);
        }
    }
}
