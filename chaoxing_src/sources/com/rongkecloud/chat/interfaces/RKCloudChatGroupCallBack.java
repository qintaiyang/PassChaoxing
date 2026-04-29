package com.rongkecloud.chat.interfaces;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKCloudChatGroupCallBack {
    void onAllGroupInfoSynComplete();

    void onGroupCreated(String str);

    @Deprecated
    void onGroupInfoChanged(String str);

    void onGroupInfoChanged(String str, int i11);

    void onGroupRemoved(String str, int i11);

    void onGroupUsersChanged(String str);
}
