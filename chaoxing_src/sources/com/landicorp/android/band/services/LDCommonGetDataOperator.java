package com.landicorp.android.band.services;

import android.os.Message;
import com.landicorp.android.band.services.bean.LDAbstractOperator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCommonGetDataOperator<T> extends LDAbstractOperator {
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

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public void processMessage(Message message) {
        if (message == null) {
            return;
        }
        this.data = (T) message.getData().get(this.key);
    }

    public LDCommonGetDataOperator(int i11, String str) {
        this.msgId = i11;
        this.key = str;
    }

    @Override // com.landicorp.android.band.services.bean.LDAbstractOperator
    public Message createMessage() {
        Message messageObtain = Message.obtain();
        messageObtain.what = this.msgId;
        messageObtain.setTarget(null);
        return messageObtain;
    }
}
