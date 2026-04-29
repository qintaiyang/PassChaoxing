package io.agora.rtc2;

import io.agora.base.internal.CalledByNative;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UserInfo {
    public int uid;
    public String userAccount;

    public UserInfo() {
    }

    public UserInfo(int uid, String userAccount) {
        this.uid = uid;
        this.userAccount = userAccount;
    }

    @CalledByNative
    public void SetUid(int uid) {
        this.uid = uid;
    }

    @CalledByNative
    public void SetUserAccount(String userAccount) {
        this.userAccount = userAccount;
    }
}
