package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSetBTSpeedOperator extends LDAbstractOperator {
    private boolean isAuto = false;
    private byte mBTSpeed;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte getBTSpeed() {
        return this.mBTSpeed;
    }

    public void setAutoSpeed(byte b11, boolean z11) {
        this.mBTSpeed = b11;
        this.isAuto = z11;
    }

    public void setBTSpeed(byte b11) {
        this.mBTSpeed = b11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByte(LDDeviceOperatorContentKey.KEY_SET_BT_SPEED_PARAM, this.mBTSpeed);
        data.putBoolean(LDDeviceOperatorContentKey.KEY_SET_BT_SPEED_AUTO_FLAG, this.isAuto);
        messageObtain.what = 62;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
