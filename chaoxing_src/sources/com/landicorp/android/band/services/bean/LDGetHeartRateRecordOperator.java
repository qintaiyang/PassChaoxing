package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDHeartRateRecord;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetHeartRateRecordOperator extends LDAbstractOperator {
    private List<LDHeartRateRecord> records;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message message = new Message();
        message.what = 81;
        return message;
    }

    public List<LDHeartRateRecord> getRecords() {
        return this.records;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDHeartRateRecord.class.getClassLoader());
        this.records = data.getParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_HEART_RATE_RECORDS);
    }
}
