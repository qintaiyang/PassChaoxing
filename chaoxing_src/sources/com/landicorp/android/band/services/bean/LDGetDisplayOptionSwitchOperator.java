package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetDisplayOptionSwitchOperator extends LDAbstractOperator {
    private LDDisplayOptionSwitch displayOptionSwitch;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDDisplayOptionSwitch getDisplayOptionSwitch() {
        return this.displayOptionSwitch;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        if (message == null) {
            return;
        }
        Bundle data = message.getData();
        data.setClassLoader(LDDisplayOptionSwitch.class.getClassLoader());
        this.displayOptionSwitch = (LDDisplayOptionSwitch) data.get(LDDeviceOperatorContentKey.KEY_GET_DISPLAYFLAG);
    }

    public void setDisplayOptionSwitch(LDDisplayOptionSwitch lDDisplayOptionSwitch) {
        this.displayOptionSwitch = lDDisplayOptionSwitch;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 88;
        messageObtain.setTarget(null);
        return messageObtain;
    }
}
