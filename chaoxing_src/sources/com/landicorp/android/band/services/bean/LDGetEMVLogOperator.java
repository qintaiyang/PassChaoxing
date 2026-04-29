package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.emv.bean.LDEMVTradeRecord;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetEMVLogOperator extends LDAbstractOperator {
    private String mAID;
    private List<LDEMVTradeRecord> mEMVTradeRecords;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public String getAID() {
        return this.mAID;
    }

    public List<LDEMVTradeRecord> getEMVTradeRecords() {
        return this.mEMVTradeRecords;
    }

    public void setAID(String str) {
        this.mAID = str;
    }

    public void setEMVTradeRecords(List<LDEMVTradeRecord> list) {
        this.mEMVTradeRecords = list;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putString(LDDeviceOperatorContentKey.KEY_GET_EMV_LOG_PARAM, this.mAID);
        messageObtain.what = 44;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mEMVTradeRecords = message.getData().getParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_EMV_LOG_RESULT);
    }
}
