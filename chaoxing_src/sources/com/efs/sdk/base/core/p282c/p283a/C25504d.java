package com.efs.sdk.base.core.p282c.p283a;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.model.LogDto;
import com.efs.sdk.base.core.p282c.C25507b;
import com.efs.sdk.base.processor.action.ILogEncryptAction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.c.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25504d extends AbstractC25501a {

    /* renamed from: b */
    private ILogEncryptAction f97140b;

    public C25504d() {
        if (ControllerCenter.getGlobalEnvStruct().getLogEncryptAction() == null) {
            this.f97140b = new C25507b();
        } else {
            this.f97140b = ControllerCenter.getGlobalEnvStruct().getLogEncryptAction();
        }
    }

    @Override // com.efs.sdk.base.core.p282c.p283a.AbstractC25501a
    /* renamed from: a */
    public final void mo104277a(LogDto logDto) {
        if (!logDto.isDe() && !"wa".equals(logDto.getLogType()) && Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType()) && 1 != logDto.getLogBodyType()) {
            byte[] bArrEncrypt = this.f97140b.encrypt(ControllerCenter.getGlobalEnvStruct().getSecret(), logDto.getData());
            if (bArrEncrypt != null) {
                logDto.setData(bArrEncrypt);
                logDto.setDe(this.f97140b.getDeVal());
            }
            m104278b(logDto);
            return;
        }
        m104278b(logDto);
    }
}
