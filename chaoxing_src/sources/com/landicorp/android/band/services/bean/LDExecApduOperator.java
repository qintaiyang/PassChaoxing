package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDExecApduOperator extends LDAbstractOperator {
    private byte[] mRecvApdu;
    private byte[] mSendApdu;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte[] getRecvApdu() {
        return this.mRecvApdu;
    }

    public byte[] getSendApdu() {
        return this.mSendApdu;
    }

    public void setRecvApdu(byte[] bArr) {
        this.mRecvApdu = bArr;
    }

    public void setSendApdu(byte[] bArr) {
        this.mSendApdu = bArr;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EXEC_APDU_PARAM, this.mSendApdu);
        messageObtain.what = 41;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mRecvApdu = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_EXEC_APDU_RESULT);
    }
}
