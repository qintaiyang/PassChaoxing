package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSetBalanceRemindOperator extends LDAbstractOperator {
    public byte[] mBalance;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte[] getBalance() {
        return this.mBalance;
    }

    public void setBalance(byte[] bArr) {
        this.mBalance = bArr;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_SET_BALANCE_REMIND_PARAM, this.mBalance);
        messageObtain.what = 24;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
