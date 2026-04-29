package com.landicorp.android.band.services.bean;

import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetDeviceConnectOperator extends LDAbstractOperator {
    public boolean mConnected;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public boolean isConnected() {
        return this.mConnected;
    }

    public void setConnect(boolean z11) {
        this.mConnected = z11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 60;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mConnected = message.getData().getBoolean(LDDeviceOperatorContentKey.KEY_IS_CONNNECT);
    }
}
