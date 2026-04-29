package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVContinueTradeOperator extends LDAbstractOperator {
    private ByteArrayOutputStream mAIDCandiateList;
    private int mAIDNO;
    private int mResultCode;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public ByteArrayOutputStream getAIDCandiateList() {
        return this.mAIDCandiateList;
    }

    public int getAIDNO() {
        return this.mAIDNO;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setAIDCandiateList(ByteArrayOutputStream byteArrayOutputStream) {
        this.mAIDCandiateList = byteArrayOutputStream;
    }

    public void setAIDNO(int i11) {
        this.mAIDNO = i11;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_EMV_CONTINUE_TRADE_PARAM_AID_INDEX, this.mAIDNO);
        messageObtain.what = 54;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_EMV_CONTINUE_TRADE_RESULT_CODE);
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_EMV_CONTINUE_TRADE_RESULT_CANDIDATE_AIDS);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mAIDCandiateList = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mAIDCandiateList = null;
        }
    }
}
