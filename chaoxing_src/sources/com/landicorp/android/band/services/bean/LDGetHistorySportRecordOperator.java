package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDSportDayEnum;
import com.landicorp.android.band.bean.LDSportRecord;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetHistorySportRecordOperator extends LDAbstractOperator {
    private LDSportDayEnum mIndex;
    private LDSportRecord mSportRecord;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDSportDayEnum getIndex() {
        return this.mIndex;
    }

    public LDSportRecord getSportRecord() {
        return this.mSportRecord;
    }

    public void setIndex(LDSportDayEnum lDSportDayEnum) {
        this.mIndex = lDSportDayEnum;
    }

    public void setSportRecord(LDSportRecord lDSportRecord) {
        this.mSportRecord = lDSportRecord;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putInt(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SPORT_RECORD_PARAM, this.mIndex.value());
        messageObtain.setData(data);
        messageObtain.what = 16;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDSportRecord.class.getClassLoader());
        this.mSportRecord = (LDSportRecord) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_HISTORY_SPORT_RECORD_RESULT);
    }
}
