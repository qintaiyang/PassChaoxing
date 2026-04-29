package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVGetKernelVersionOperator extends LDAbstractOperator {
    private ByteArrayOutputStream mOutVersion;
    private int mResultCode;
    private int mType;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public ByteArrayOutputStream getOutVersion() {
        return this.mOutVersion;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public int getType() {
        return this.mType;
    }

    public void setOutVersion(ByteArrayOutputStream byteArrayOutputStream) {
        this.mOutVersion = byteArrayOutputStream;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    public void setType(int i11) {
        this.mType = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_GET_EMV_KERNEL_VERSION_PARAM, this.mType);
        messageObtain.what = 46;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_GET_EMV_KERNEL_VERSION_RESULT_OUT_VERSION);
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_GET_EMV_KERNEL_VERSION_RESULT_CODE);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mOutVersion = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mOutVersion = null;
        }
    }
}
