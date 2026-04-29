package com.rongkecloud.chat;

import android.text.TextUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GroupChat extends RKCloudChatBaseChat {
    public static final String CHAT_TYPE = "GROUP";

    @Override // com.rongkecloud.chat.RKCloudChatBaseChat
    public String getChatShowName() {
        return !TextUtils.isEmpty(this.mChatName) ? this.mChatName : this.mChatId;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseChat
    public String getChatType() {
        return CHAT_TYPE;
    }

    public String getGroupCreater() {
        return this.mCreater;
    }

    public String getGroupDescription() {
        return this.mGroupDescription;
    }

    public String getGroupName() {
        return this.mChatName;
    }

    public boolean getInviteAuth() {
        return this.mInviteAuth == 1;
    }

    public void setGroupDescription(String str) {
        this.mGroupDescription = str;
    }

    public void setGroupName(String str) {
        this.mChatName = str;
    }

    public void setInviteAuth(boolean z11) {
        this.mInviteAuth = z11 ? 1 : 0;
    }

    public static GroupChat buildGroupChat(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        GroupChat groupChat = new GroupChat();
        groupChat.mChatId = str;
        groupChat.mRemindStatus = 1;
        return groupChat;
    }
}
