package com.landicorp.android.band.services.bean;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDCalCalorieParameter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDGetCalorieOperator extends LDAbstractOperator {
    private LDCalCalorieParameter mCalCalorieParameter;
    public int mCalorie;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public LDCalCalorieParameter getCalCalorieParameter() {
        return this.mCalCalorieParameter;
    }

    public int getCalorie() {
        return this.mCalorie;
    }

    public void setCalCalorieParameter(LDCalCalorieParameter lDCalCalorieParameter) {
        this.mCalCalorieParameter = lDCalCalorieParameter;
    }

    public void setCalorie(int i11) {
        this.mCalorie = i11;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        Bundle data = messageObtain.getData();
        data.putParcelable(LDDeviceOperatorContentKey.KEY_CALC_CALORIE_PARAM, this.mCalCalorieParameter);
        messageObtain.what = 5;
        messageObtain.setTarget(null);
        messageObtain.setData(data);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        this.mCalorie = message.getData().getInt(LDDeviceOperatorContentKey.KEY_CALORIE);
    }
}
