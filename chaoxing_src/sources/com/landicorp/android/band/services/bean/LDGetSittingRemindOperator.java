package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDLongSitReminder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetSittingRemindOperator extends LDAbstractOperator {
    public LDLongSitReminder mData;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDLongSitReminder getData() {
        return this.mData;
    }

    public void setData(LDLongSitReminder lDLongSitReminder) {
        this.mData = lDLongSitReminder;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.setTarget(null);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        Bundle data = message.getData();
        data.setClassLoader(LDLongSitReminder.class.getClassLoader());
        this.mData = (LDLongSitReminder) data.getParcelable(LDDeviceOperatorContentKey.KEY_GET_SITTING_REMIND_RESULT);
    }
}
