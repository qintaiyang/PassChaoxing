package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDWrite7816Operator extends LDAbstractOperator {
    private byte mPage;
    private boolean mResultSuccess;
    private byte[] mWriteData;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte getPage() {
        return this.mPage;
    }

    public byte[] getWriteData() {
        return this.mWriteData;
    }

    public boolean isResultSuccess() {
        return this.mResultSuccess;
    }

    public void setPage(byte b11) {
        this.mPage = b11;
    }

    public void setResultSuccess(boolean z11) {
        this.mResultSuccess = z11;
    }

    public void setWriteData(byte[] bArr) {
        this.mWriteData = bArr;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByte(LDDeviceOperatorContentKey.KEY_REQUEST_WRITE_7816_PARAM_PAGE, this.mPage);
        data.putByteArray(LDDeviceOperatorContentKey.KEY_REQUEST_WRITE_7816_PARAM_DATA, this.mWriteData);
        messageObtain.what = 63;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mResultSuccess = message.getData().getBoolean(LDDeviceOperatorContentKey.KEY_RESPONSE_WRITE_7816_RESULT);
    }
}
