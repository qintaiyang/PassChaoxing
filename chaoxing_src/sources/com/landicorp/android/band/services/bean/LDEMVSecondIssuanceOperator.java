package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVSecondIssuanceOperator extends LDAbstractOperator {
    private byte[] mIssData;
    private int mResultCode;
    private ByteArrayOutputStream mScriptRltData;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte[] getIssData() {
        return this.mIssData;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public ByteArrayOutputStream getScriptRltData() {
        return this.mScriptRltData;
    }

    public void setIssData(byte[] bArr) {
        this.mIssData = bArr;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    public void setScriptRltData(ByteArrayOutputStream byteArrayOutputStream) {
        this.mScriptRltData = byteArrayOutputStream;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EMV_SECOND_ISSUANCE_PARAM_ISSUE_DATA, this.mIssData);
        messageObtain.what = 55;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_EMV_SECOND_ISSUANCE_RESULT_CODE);
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_EMV_SECOND_ISSUANCE_RESULT_SCRIPT_DATA);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mScriptRltData = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mScriptRltData = null;
        }
    }
}
