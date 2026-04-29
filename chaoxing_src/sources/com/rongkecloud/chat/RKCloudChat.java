package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RKCloudChat {
    public static synchronized void init() {
        if (!TextUtils.isEmpty(RKCloud.getUserName()) && RKCloud.getContext() != null) {
            RKCloudChatMessageManagerImpl rKCloudChatMessageManagerImpl = RKCloudChatMessageManagerImpl.getInstance();
            rKCloudChatMessageManagerImpl.init();
            RKCloudChatConfigManager.getInstance(RKCloud.getContext());
            rKCloudChatMessageManagerImpl.getMsgRemind();
            rKCloudChatMessageManagerImpl.getAllGroupInfos();
            return;
        }
        RKCloudLog.m121565d("RKCloudChat", "init failed.");
    }

    public static synchronized void unInit() {
        RKCloudChatMessageManagerImpl.getInstance().unInit();
        RKCloudChatConfigManager.unInit();
    }

    private RKCloudChat() {
    }
}
