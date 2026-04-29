package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TextMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "TextMessage";
    public static final String TYPE = "TEXT";

    public String getAtUser() {
        return this.mAtUser;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "TEXT";
    }

    public boolean isDraftMsg() {
        return this.mIsDraft;
    }

    public static TextMessage buildMsg(String str, String str2) {
        String userName = RKCloud.getUserName();
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && !TextUtils.isEmpty(str2) && str2.length() <= 1024 && !TextUtils.isEmpty(userName)) {
            TextMessage textMessage = new TextMessage();
            textMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            textMessage.mChatId = str.toLowerCase(Locale.US);
            textMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
            textMessage.mSender = userName;
            textMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
            textMessage.mMsgTime = System.currentTimeMillis() / 1000;
            textMessage.mCreatedTime = System.currentTimeMillis();
            textMessage.mContent = str2;
            return textMessage;
        }
        RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
        return null;
    }

    public static TextMessage buildReceivedMsg(String str, String str2, String str3, String str4, String str5, long j11) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            TextMessage textMessage = new TextMessage();
            textMessage.mMsgSerialNum = str3;
            textMessage.mChatId = str.toLowerCase(Locale.US);
            textMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                textMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                textMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                textMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                textMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            textMessage.setAtUser(str5);
            if (j11 <= 0) {
                j11 = System.currentTimeMillis() / 1000;
            }
            textMessage.mMsgTime = j11;
            textMessage.mContent = str4;
            return textMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }

    public void setAtUser(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                if (!"all".equals(str) && new JSONArray(str).length() <= 0) {
                    return;
                }
                this.mAtUser = str;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }
}
