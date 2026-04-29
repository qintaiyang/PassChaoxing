package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import com.landicorp.android.band.bean.LDSleepRecord;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetHistorySleepRecordOperator extends LDAbstractOperator {
    private LDSleepDayEnum mIndex;
    private LDSleepRecord mSleepRecord;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDSleepDayEnum getIndex() {
        return this.mIndex;
    }

    public LDSleepRecord getSleepRecord() {
        return this.mSleepRecord;
    }

    public void setIndex(LDSleepDayEnum lDSleepDayEnum) {
        this.mIndex = lDSleepDayEnum;
    }

    public void setSleepRecord(LDSleepRecord lDSleepRecord) {
        this.mSleepRecord = lDSleepRecord;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SLEEP_RECORD_PARAM, this.mIndex.value());
        messageObtain.setData(data);
        messageObtain.what = 20;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDSleepRecord.class.getClassLoader());
        this.mSleepRecord = (LDSleepRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SLEEP_RECORD_RESULT);
    }
}
