package com.efs.sdk.base.core.p282c.p283a;

import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p281b.HandlerC25494c;
import com.efs.sdk.base.core.p281b.HandlerC25496e;
import com.efs.sdk.base.core.p285d.C25530f;
import com.efs.sdk.base.http.HttpResponse;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25505e extends AbstractC25501a {
    @Override // com.efs.sdk.base.core.p282c.p283a.AbstractC25501a
    /* renamed from: a */
    public final void mo104277a(LogDto logDto) {
        HttpResponse httpResponseMo104258a;
        if (!logDto.isSendImediately()) {
            m104278b(logDto);
            return;
        }
        HandlerC25496e handlerC25496eM104268a = HandlerC25496e.m104268a();
        if (logDto.isLimitByFlow() && !HandlerC25494c.m104260a().m104266a(logDto.getLogType(), logDto.getBodySize())) {
            httpResponseMo104258a = new HttpResponse();
            httpResponseMo104258a.data = "flow_limit";
        } else {
            C25530f.a.f97237a.f97235c.m104339b();
            C25530f.a.f97237a.f97235c.m104340c();
            httpResponseMo104258a = handlerC25496eM104268a.f97117c.mo104258a(logDto, false);
        }
        logDto.setResponseDto(httpResponseMo104258a);
        m104278b(logDto);
    }
}
