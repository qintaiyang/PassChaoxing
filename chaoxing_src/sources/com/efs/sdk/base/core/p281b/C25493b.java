package com.efs.sdk.base.core.p281b;

import androidx.annotation.NonNull;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p280a.C25488a;
import com.efs.sdk.base.core.p280a.C25490c;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25493b implements InterfaceC25495d {
    @Override // com.efs.sdk.base.core.p281b.InterfaceC25495d
    @NonNull
    /* renamed from: a */
    public final HttpResponse mo104258a(LogDto logDto, boolean z11) {
        HttpResponse httpResponse;
        C25490c c25490cM104250a = C25490c.m104250a();
        c25490cM104250a.f97094d = logDto.getCp();
        c25490cM104250a.f97095e = logDto.getDe();
        c25490cM104250a.f97097g = logDto.getLogProtocol();
        c25490cM104250a.f97098h = logDto.getLogType();
        c25490cM104250a.f97105o = logDto.getBodySize();
        String strM104321a = C25520b.m104308a().m104321a(false);
        Log.m104359i("efs.LogSendAction.Codelog", "send data url is ".concat(String.valueOf(strM104321a)));
        if (logDto.getLogBodyType() == 0) {
            httpResponse = C25488a.m104239a().m104244a(strM104321a, c25490cM104250a, logDto.getData(), logDto.isLimitByFlow());
        } else if (1 == logDto.getLogBodyType()) {
            httpResponse = C25488a.m104239a().m104243a(strM104321a, c25490cM104250a, logDto.getFile(), logDto.isLimitByFlow());
        } else {
            httpResponse = new HttpResponse();
        }
        if (httpResponse.succ && z11) {
            FileUtil.delete(logDto.getFile());
        }
        return httpResponse;
    }
}
