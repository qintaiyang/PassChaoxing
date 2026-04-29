package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDConsumeRecord;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetConsumeReocrdOperator extends LDAbstractOperator {
    private List<LDConsumeRecord> mConsumeRecords;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public List<LDConsumeRecord> getConsumeRecords() {
        return this.mConsumeRecords;
    }

    public void setConsumeRecords(List<LDConsumeRecord> list) {
        this.mConsumeRecords = list;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 32;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDConsumeRecord.class.getClassLoader());
        this.mConsumeRecords = data.getParcelableArrayList(LDDeviceOperatorContentKey.KEY_GET_LOCAL_CONSUME_RESULT);
    }
}
