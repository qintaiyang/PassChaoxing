package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LocalMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "LocalMessage";
    public static final String TYPE = "LOCAL_TEXT";

    public static LocalMessage buildReceivedMsg(String str, String str2, String str3) {
        return buildMsg(str, str2, str3, RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE, RKCloudChatBaseMessage.MSG_STATUS.READED);
    }

    public static LocalMessage buildSendMsg(String str, String str2, String str3) {
        return buildMsg(str, str2, str3, RKCloudChatBaseMessage.MSG_DIRECTION.SEND, RKCloudChatBaseMessage.MSG_STATUS.READED);
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "LOCAL_TEXT";
    }

    private static LocalMessage buildMsg(String str, String str2, String str3, RKCloudChatBaseMessage.MSG_DIRECTION msg_direction, RKCloudChatBaseMessage.MSG_STATUS msg_status) {
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && !TextUtils.isEmpty(str2) && str2.length() <= 1024 && !TextUtils.isEmpty(str3) && str3.length() <= 50 && msg_direction != null && msg_status != null) {
            LocalMessage localMessage = new LocalMessage();
            localMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            localMessage.mChatId = str.toLowerCase(Locale.US);
            localMessage.mDirection = msg_direction;
            localMessage.mSender = str3;
            localMessage.mStatus = msg_status;
            localMessage.mMsgTime = System.currentTimeMillis() / 1000;
            localMessage.mCreatedTime = System.currentTimeMillis();
            localMessage.mContent = str2;
            return localMessage;
        }
        RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
        return null;
    }
}
