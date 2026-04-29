package com.chaoxing.mobile.conferencesw;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class UserSubscribeStatus implements Serializable {
    private int subscribeStatus;
    private int uid;

    public int getSubscribeStatus() {
        return this.subscribeStatus;
    }

    public int getUid() {
        return this.uid;
    }

    public void setSubscribeStatus(int subscribeStatus) {
        this.subscribeStatus = subscribeStatus;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }
}
