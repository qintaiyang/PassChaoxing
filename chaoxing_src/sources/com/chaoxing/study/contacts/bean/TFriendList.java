package com.chaoxing.study.contacts.bean;

import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TList;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TFriendList extends TList<ContactPersonInfo> implements Serializable {
    private int careFriendsCount;

    public int getCareFriendsCount() {
        return this.careFriendsCount;
    }

    public void setCareFriendsCount(int careFriendsCount) {
        this.careFriendsCount = careFriendsCount;
    }
}
