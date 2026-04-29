package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDUpdateFirmwareOperator extends LDAbstractOperator {
    public String mAddress;
    public String mFilePath;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public String getAddress() {
        return this.mAddress;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public void setAddress(String str) {
        this.mAddress = str;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putString(LDDeviceOperatorContentKey.KEY_UPDATE_FIRMWARE_PARAM_FILE_PATH, this.mFilePath);
        data.putString(LDDeviceOperatorContentKey.KEY_UPDATE_FIRMWARE_PARAM_ADDRESS, this.mAddress);
        messageObtain.what = 59;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
