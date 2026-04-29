package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDPersonalInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSetPersonalInfoOperator extends LDAbstractOperator {
    private LDPersonalInfo mPersonalInfo;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDPersonalInfo getPersonalInfo() {
        return this.mPersonalInfo;
    }

    public void setPersonalInfo(LDPersonalInfo lDPersonalInfo) {
        this.mPersonalInfo = lDPersonalInfo;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putParcelable(LDDeviceOperatorContentKey.KEY_SET_PERSONAL_INFO_PARAM, this.mPersonalInfo);
        messageObtain.what = 28;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
