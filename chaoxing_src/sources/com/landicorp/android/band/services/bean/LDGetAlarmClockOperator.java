package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDAlarmClockRecord;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetAlarmClockOperator extends LDAbstractOperator {
    private LDAlarmClockRecord mAlarmClockRecord;
    private LDAlarmClockRecord.LDAlarmIdEnum mIndex;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDAlarmClockRecord getAlarmClockRecord() {
        return this.mAlarmClockRecord;
    }

    public LDAlarmClockRecord.LDAlarmIdEnum getIndex() {
        return this.mIndex;
    }

    public void setAlarmClockRecord(LDAlarmClockRecord lDAlarmClockRecord) {
        this.mAlarmClockRecord = lDAlarmClockRecord;
    }

    public void setIndex(LDAlarmClockRecord.LDAlarmIdEnum lDAlarmIdEnum) {
        this.mIndex = lDAlarmIdEnum;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_GET_ALARM_PARAM_INDEX, this.mIndex.value());
        messageObtain.what = 27;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDAlarmClockRecord.class.getClassLoader());
        this.mAlarmClockRecord = (LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM_RESULT);
    }
}
