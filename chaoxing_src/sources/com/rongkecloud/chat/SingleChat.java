package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.sdkbase.RKCloud;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SingleChat extends RKCloudChatBaseChat {
    public static final String CHAT_TYPE = "SINGLE";
    private String mContactName;

    @Override // com.rongkecloud.chat.RKCloudChatBaseChat
    public String getChatShowName() {
        return !TextUtils.isEmpty(this.mContactName) ? this.mContactName : this.mChatId;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseChat
    public String getChatType() {
        return CHAT_TYPE;
    }

    public void setContactShowName(String str) {
        this.mContactName = str;
    }

    public SingleChat() {
        this.mTotalUsersCount = 2;
    }

    public static SingleChat buildSingleChat(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        SingleChat singleChat = new SingleChat();
        singleChat.mChatId = str;
        singleChat.mCreater = RKCloud.getUserName();
        singleChat.mCreatedTime = System.currentTimeMillis();
        singleChat.mRemindStatus = 1;
        return singleChat;
    }
}
