package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDRunningRecord;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetRunningRecordsOperator extends LDAbstractOperator {
    ArrayList<LDRunningRecord> records;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message message = new Message();
        message.what = 121;
        return message;
    }

    public ArrayList<LDRunningRecord> getRecords() {
        return this.records;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDRunningRecord.class.getClassLoader());
        this.records = data.getParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_RUNNING_RECORDS);
    }
}
