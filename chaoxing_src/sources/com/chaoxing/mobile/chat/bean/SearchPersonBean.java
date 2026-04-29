package com.chaoxing.mobile.chat.bean;

import android.os.Parcelable;
import com.chaoxing.study.contacts.ContactPersonInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchPersonBean extends ContactPersonInfo implements Parcelable {
    private int messageCount;

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public int getMessageCount() {
        return this.messageCount;
    }

    @Override // com.chaoxing.study.contacts.ContactPersonInfo
    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }
}
