package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVGetTradeLogOperator extends LDAbstractOperator {
    private ByteArrayOutputStream mCardLogList;
    private int mResultCode;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public ByteArrayOutputStream getCardLogList() {
        return this.mCardLogList;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setCardLogList(ByteArrayOutputStream byteArrayOutputStream) {
        this.mCardLogList = byteArrayOutputStream;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 47;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) throws IOException {
        Bundle data = message.getData();
        byte[] byteArray = data.getByteArray(LDDeviceOperatorContentKey.KEY_EMV_GET_TRADE_LOG_RESULT_CARD_LOGS);
        this.mResultCode = data.getInt(LDDeviceOperatorContentKey.KEY_EMV_GET_TRADE_LOG_RESULT_CODE);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.mCardLogList = byteArrayOutputStream;
        try {
            byteArrayOutputStream.write(byteArray);
        } catch (IOException unused) {
            this.mCardLogList = null;
        }
    }
}
