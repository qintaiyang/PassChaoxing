package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVGetDolDataOperator extends LDAbstractOperator {
    private ByteArrayOutputStream mDolDatas;
    private byte[] mDolTags;
    private int mResultCode;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public ByteArrayOutputStream getDolDatas() {
        return this.mDolDatas;
    }

    public byte[] getDolTags() {
        return this.mDolTags;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setDolDatas(ByteArrayOutputStream byteArrayOutputStream) {
        this.mDolDatas = byteArrayOutputStream;
    }

    public void setDolTags(byte[] bArr) {
        this.mDolTags = bArr;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EMV_GET_DOL_DATA_PARAM, this.mDolTags);
        messageObtain.what = 58;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_EMV_GET_DOL_DATA_RESULT_CODE);
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_EMV_GET_DOL_DATA_RESULT_DOL_DATA);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mDolDatas = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mDolDatas = null;
        }
    }
}
