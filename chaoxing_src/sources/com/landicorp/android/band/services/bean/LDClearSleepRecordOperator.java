package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDClearSleepRecordOperator extends LDAbstractOperator {
    private List<LDSleepDayEnum> list;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public List<LDSleepDayEnum> getIndex() {
        return this.list;
    }

    public void setIndex(List<LDSleepDayEnum> list) {
        this.list = list;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        List<LDSleepDayEnum> list = this.list;
        if (list != null && list.size() > 0) {
            int[] iArr = new int[this.list.size()];
            Iterator<LDSleepDayEnum> it = this.list.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                iArr[i11] = it.next().value();
                i11++;
            }
            data.putIntArray(LDDeviceOperatorContentKey.KEY_CLEAR_SLEEP_RECORD_PARAM, iArr);
        }
        messageObtain.setData(data);
        messageObtain.what = 21;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
