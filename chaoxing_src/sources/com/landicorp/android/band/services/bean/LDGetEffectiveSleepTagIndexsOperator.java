package com.landicorp.android.band.services.bean;

import android.os.Message;
import com.landicorp.android.band.bean.LDSleepDayEnum;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetEffectiveSleepTagIndexsOperator extends LDAbstractOperator {
    public List<LDSleepDayEnum> list;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public List<LDSleepDayEnum> getTags() {
        return this.list;
    }

    public void setTags(List<LDSleepDayEnum> list) {
        this.list = list;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 18;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        int[] intArray = message.getData().getIntArray(LDDeviceOperatorContentKey.KEY_GET_SLEEP_TAGS_RESULT);
        if (intArray != null) {
            this.list = new ArrayList();
            for (int i11 : intArray) {
                this.list.add(LDSleepDayEnum.fromValue(i11));
            }
        }
    }
}
