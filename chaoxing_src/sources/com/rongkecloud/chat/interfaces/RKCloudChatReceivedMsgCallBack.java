package com.rongkecloud.chat.interfaces;

import com.rongkecloud.chat.RKCloudChatBaseChat;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface RKCloudChatReceivedMsgCallBack {
    void onMsgHasChanged(String str);

    void onReceivedMsg(RKCloudChatBaseChat rKCloudChatBaseChat, RKCloudChatBaseMessage rKCloudChatBaseMessage);

    void onReceivedMsgs(Map<RKCloudChatBaseChat, List<RKCloudChatBaseMessage>> map);
}
