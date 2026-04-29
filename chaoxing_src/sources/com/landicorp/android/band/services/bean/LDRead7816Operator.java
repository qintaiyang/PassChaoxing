package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDRead7816Operator extends LDAbstractOperator {
    private byte mPage;
    private byte[] mReadData;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte getPage() {
        return this.mPage;
    }

    public byte[] getReadData() {
        return this.mReadData;
    }

    public void setPage(byte b11) {
        this.mPage = b11;
    }

    public void setReadData(byte[] bArr) {
        this.mReadData = bArr;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByte(LDDeviceOperatorContentKey.KEY_REQUEST_READ_7816_PARAM_PAGE, this.mPage);
        messageObtain.what = 64;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mReadData = message.getData().getByteArray(LDDeviceOperatorContentKey.KEY_RESPONSE_READ_7816_RESULT);
    }
}
