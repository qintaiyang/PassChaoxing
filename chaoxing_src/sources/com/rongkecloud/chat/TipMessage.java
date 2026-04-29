package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TipMessage extends RKCloudChatBaseMessage {
    public static final String FLAG_ATIVE_LEAVE_GROUP = "5000";
    public static final String FLAG_JOIN_GROUP = "JOIN_EVENT";
    public static final String FLAG_PASSIVE_LEAVE_GROUP = "5001";
    private static final String TAG = "TipMessage";
    public static final String TYPE = "TIP";

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "TIP";
    }

    public static TipMessage buildMsg(String str, String str2, long j11) {
        String userName = RKCloud.getUserName();
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && !TextUtils.isEmpty(str2) && str2.length() <= 1024 && !TextUtils.isEmpty(userName)) {
            TipMessage tipMessage = new TipMessage();
            tipMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            tipMessage.mChatId = str;
            tipMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
            tipMessage.mSender = userName;
            tipMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            tipMessage.mMsgTime = j11;
            tipMessage.mCreatedTime = System.currentTimeMillis();
            tipMessage.mContent = str2;
            return tipMessage;
        }
        RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
        return null;
    }
}
