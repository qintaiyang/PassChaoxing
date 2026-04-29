package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDOpenDeviceOperator extends LDAbstractOperator {
    private String mDeviceAddress;
    private int mResultCode;
    private boolean mSuccessResult;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain((Handler) null, 1);
        Bundle bundle = new Bundle();
        bundle.putString(LDDeviceOperatorContentKey.KEY_OPEN_ADDRESS, this.mDeviceAddress);
        messageObtain.setData(bundle);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public String getDeviceAddress() {
        return this.mDeviceAddress;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public boolean isSuccessResult() {
        return this.mSuccessResult;
    }

    public void setDeviceAddress(String str) {
        this.mDeviceAddress = str;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    public void setSuccessResult(boolean z11) {
        this.mSuccessResult = z11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
