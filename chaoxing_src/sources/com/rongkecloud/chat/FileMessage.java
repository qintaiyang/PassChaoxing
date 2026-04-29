package com.rongkecloud.chat;

import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FileMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "FileMessage";
    public static final String TYPE = "FILE";

    public static FileMessage buildForwardMsg(String str, String str2) {
        return buildMsg(str, str2, true);
    }

    public static FileMessage buildMsg(String str, String str2) {
        return buildMsg(str, str2, false);
    }

    private static FileMessage buildMsg(String str, String str2, boolean z11) {
        String userName = RKCloud.getUserName();
        if (TextUtils.isEmpty(str) || str.length() > 50 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(userName)) {
            RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
            return null;
        }
        File file = new File(str2);
        if (!file.exists() || !file.isFile() || 0 == file.length()) {
            RKCloudLog.m121565d(TAG, "buildMsg--media file is null or not exist, or not real file. ");
            return null;
        }
        if (file.length() > RKCloud.getMediaMmsMaxSize()) {
            RKCloudLog.m121565d(TAG, "buildMsg--media file's length beyond maximum value. ");
            return null;
        }
        FileMessage fileMessage = new FileMessage();
        fileMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
        fileMessage.mChatId = str.toLowerCase(Locale.US);
        fileMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
        fileMessage.mSender = userName;
        fileMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
        fileMessage.mMsgTime = System.currentTimeMillis() / 1000;
        fileMessage.mCreatedTime = System.currentTimeMillis();
        fileMessage.mFileSize = file.length();
        fileMessage.mFileName = ChatUtils.getFileName(str2);
        fileMessage.mFilePath = RKCloudChatBaseMessage.reNameSendMMSFileName(file, fileMessage.mMsgSerialNum, z11, "files");
        return fileMessage;
    }

    public long getFileId() {
        return this.mFileId;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public long getFileSize() {
        return this.mFileSize;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "FILE";
    }

    public static FileMessage buildReceivedMsg(String str, String str2, String str3, long j11, String str4, long j12, long j13) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            FileMessage fileMessage = new FileMessage();
            fileMessage.mMsgSerialNum = str3;
            fileMessage.mChatId = str;
            fileMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                fileMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                fileMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                fileMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                fileMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            if (j13 <= 0) {
                j13 = System.currentTimeMillis() / 1000;
            }
            fileMessage.mMsgTime = j13;
            fileMessage.mFileId = j11;
            fileMessage.mFileName = str4;
            fileMessage.mFileSize = j12;
            return fileMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }
}
