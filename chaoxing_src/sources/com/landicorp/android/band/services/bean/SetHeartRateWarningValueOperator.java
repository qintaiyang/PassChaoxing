package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SetHeartRateWarningValueOperator extends LDAbstractOperator {
    boolean result;
    byte value;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public boolean getResult() {
        return this.result;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        if (message == null || message.getData() == null) {
            return;
        }
        this.result = message.getData().getBoolean(LDDeviceOperatorContentKey.KEY_SET_HEARTRATE_WARNVALUE_RESULT);
    }

    public void setData(byte b11) {
        this.value = b11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 116;
        Bundle bundle = new Bundle();
        bundle.putByte(LDDeviceOperatorContentKey.KEY_HEART_RATE_WARN_VALUE, this.value);
        messageObtain.setData(bundle);
        return messageObtain;
    }
}
