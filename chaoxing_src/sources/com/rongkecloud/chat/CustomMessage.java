package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CustomMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "CustomMessage";
    public static final String TYPE = "CUSTOM";

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "CUSTOM";
    }

    public static CustomMessage buildMsg(String str, String str2) {
        String userName = RKCloud.getUserName();
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && !TextUtils.isEmpty(str2) && str2.length() <= 1024 && !TextUtils.isEmpty(userName)) {
            CustomMessage customMessage = new CustomMessage();
            customMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            customMessage.mChatId = str.toLowerCase(Locale.US);
            customMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
            customMessage.mSender = userName;
            customMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
            customMessage.mMsgTime = System.currentTimeMillis() / 1000;
            customMessage.mCreatedTime = System.currentTimeMillis();
            customMessage.mContent = str2;
            return customMessage;
        }
        RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
        return null;
    }

    public static CustomMessage buildReceivedMsg(String str, String str2, String str3, String str4, long j11) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            CustomMessage customMessage = new CustomMessage();
            customMessage.mMsgSerialNum = str3;
            customMessage.mChatId = str;
            customMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                customMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                customMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                customMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                customMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            if (j11 <= 0) {
                j11 = System.currentTimeMillis() / 1000;
            }
            customMessage.mMsgTime = j11;
            customMessage.mContent = str4;
            return customMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }
}
