package com.hyphenate.push;

import com.hyphenate.push.common.C28163a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class PushListener {
    public abstract void onBindTokenSuccess(EMPushType eMPushType, String str);

    public abstract void onError(EMPushType eMPushType, long j11);

    public String getPushToken(EMPushType eMPushType, EMPushConfig eMPushConfig) {
        return "";
    }

    public boolean isSupportPush(EMPushType eMPushType, EMPushConfig eMPushConfig) {
        return C28163a.m113198a(eMPushType, eMPushConfig);
    }
}
