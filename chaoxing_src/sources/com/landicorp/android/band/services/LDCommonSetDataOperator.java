package com.landicorp.android.band.services;

import android.os.Bundle;
import android.os.Message;
import com.landicorp.android.band.bean.LDDisplayOptionSwitch;
import com.landicorp.android.band.bean.LDLongSitReminder;
import com.landicorp.android.band.services.bean.LDAbstractOperator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCommonSetDataOperator<T> extends LDAbstractOperator {
    T data;
    String key;
    int msgId;

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public boolean isLegal() {
        return true;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public LDCommonSetDataOperator(int i11, String str) {
        this.msgId = i11;
        this.key = str;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = this.msgId;
        Bundle bundle = new Bundle();
        T t11 = this.data;
        if (t11 instanceof String) {
            bundle.putString(this.key, (String) t11);
        } else if (t11 instanceof byte[]) {
            bundle.putByteArray(this.key, (byte[]) t11);
        } else if (t11 instanceof Integer) {
            bundle.putInt(this.key, ((Integer) t11).intValue());
        } else if (t11 instanceof Double) {
            bundle.putDouble(this.key, ((Double) t11).doubleValue());
        } else if (t11 instanceof Byte) {
            bundle.putByte(this.key, ((Byte) t11).byteValue());
        } else if (t11 instanceof Long) {
            bundle.putLong(this.key, ((Long) t11).longValue());
        } else if (t11 instanceof int[]) {
            bundle.putIntArray(this.key, (int[]) t11);
        } else if (t11 instanceof String[]) {
            bundle.putStringArray(this.key, (String[]) t11);
        } else if (t11 instanceof LDLongSitReminder) {
            bundle.putParcelable(this.key, (LDLongSitReminder) t11);
        } else if (t11 instanceof LDDisplayOptionSwitch) {
            bundle.putParcelable(this.key, (LDDisplayOptionSwitch) t11);
        }
        messageObtain.setData(bundle);
        return messageObtain;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
    }
}
