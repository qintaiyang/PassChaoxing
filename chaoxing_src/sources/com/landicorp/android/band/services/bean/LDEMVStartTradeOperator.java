package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVStartTradeOperator extends LDAbstractOperator {
    private ByteArrayOutputStream mAIDCandiateList;
    private int mAmount;
    private byte[] mDate;
    private int mForceOnline;
    private int mResultCode;
    private int mTradeType;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public ByteArrayOutputStream getAIDCandiateList() {
        return this.mAIDCandiateList;
    }

    public int getAmount() {
        return this.mAmount;
    }

    public byte[] getDate() {
        return this.mDate;
    }

    public int getForceOnline() {
        return this.mForceOnline;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public int getTradeType() {
        return this.mTradeType;
    }

    public void setAIDCandiateList(ByteArrayOutputStream byteArrayOutputStream) {
        this.mAIDCandiateList = byteArrayOutputStream;
    }

    public void setAmount(int i11) {
        this.mAmount = i11;
    }

    public void setDate(byte[] bArr) {
        this.mDate = bArr;
    }

    public void setForceOnline(int i11) {
        this.mForceOnline = i11;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    public void setTradeType(int i11) {
        this.mTradeType = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_PARAM_TRADE_TYPE, this.mTradeType);
        data.putInt(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_PARAM_AMOUNT, this.mAmount);
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_PARAM_DATE, this.mDate);
        data.putInt(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_PARAM_FORCEONLINE, this.mForceOnline);
        messageObtain.what = 53;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_RESULT_CODE);
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_EMV_START_TRADE_RESULT_CANDIDATE_AIDS);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mAIDCandiateList = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mAIDCandiateList = null;
        }
    }
}
