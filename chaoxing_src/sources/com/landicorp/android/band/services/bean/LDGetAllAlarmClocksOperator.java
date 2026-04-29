package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDAlarmClockRecord;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetAllAlarmClocksOperator extends LDAbstractOperator {
    private List<LDAlarmClockRecord> mAlarmClockRecords;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public List<LDAlarmClockRecord> getmAlarmClockRecords() {
        return this.mAlarmClockRecords;
    }

    public void setmAlarmClockRecords(List<LDAlarmClockRecord> list) {
        this.mAlarmClockRecords = list;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 539;
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDAlarmClockRecord.class.getClassLoader());
        this.mAlarmClockRecords = new ArrayList();
        if (data.containsKey(LDDeviceOperatorContentKey.KEY_GET_ALARM1_RECORD)) {
            this.mAlarmClockRecords.add((LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM1_RECORD));
        }
        if (data.containsKey(LDDeviceOperatorContentKey.KEY_GET_ALARM2_RECORD)) {
            this.mAlarmClockRecords.add((LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM2_RECORD));
        }
        if (data.containsKey(LDDeviceOperatorContentKey.KEY_GET_ALARM3_RECORD)) {
            this.mAlarmClockRecords.add((LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM3_RECORD));
        }
        if (data.containsKey(LDDeviceOperatorContentKey.KEY_GET_ALARM4_RECORD)) {
            this.mAlarmClockRecords.add((LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM4_RECORD));
        }
        if (data.containsKey(LDDeviceOperatorContentKey.KEY_GET_ALARM5_RECORD)) {
            this.mAlarmClockRecords.add((LDAlarmClockRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_ALARM5_RECORD));
        }
    }
}
