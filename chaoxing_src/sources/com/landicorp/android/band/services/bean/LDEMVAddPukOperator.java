package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVAddPukOperator extends LDAbstractOperator {
    private byte[] mPuks;
    private int mResultCode;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte[] getPuks() {
        return this.mPuks;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setPuks(byte[] bArr) {
        this.mPuks = bArr;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EMV_ADD_PUK_PARAM, this.mPuks);
        messageObtain.what = 50;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mResultCode = message.getData().getInt(LDDeviceOperatorContentKey.KEY_EMV_ADD_PUK_RESULT_CODE);
    }
}
