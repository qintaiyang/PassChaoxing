package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVAddAidItemOperator extends LDAbstractOperator {
    private byte[] mAID;
    private int mPartSelect;
    private int mResultCode;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public byte[] getAID() {
        return this.mAID;
    }

    public int getPartSelect() {
        return this.mPartSelect;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setAID(byte[] bArr) {
        this.mAID = bArr;
    }

    public void setPartSelect(int i11) {
        this.mPartSelect = i11;
    }

    public void setResultCode(int i11) {
        this.mResultCode = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putByteArray(LDDeviceOperatorContentKey.KEY_EMV_ADD_AID_ITEM_PARAM_AID, this.mAID);
        data.putInt(LDDeviceOperatorContentKey.KEY_EMV_ADD_AID_ITEM_PARAM_PART_SELECT, this.mPartSelect);
        messageObtain.what = 52;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mResultCode = message.getData().getInt(LDDeviceOperatorContentKey.KEY_EMV_ADD_AID_ITEM_RESULT_CODE);
    }
}
