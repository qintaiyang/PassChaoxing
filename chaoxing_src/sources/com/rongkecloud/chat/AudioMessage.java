package com.rongkecloud.chat;

import android.media.MediaPlayer;
import android.text.TextUtils;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AudioMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "AudioMessage";
    public static final String TYPE = "AUDIO";

    public static AudioMessage buildForwardMsg(String str, String str2) {
        return buildMsg(str, str2, true);
    }

    public static AudioMessage buildMsg(String str, String str2) {
        return buildMsg(str, str2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Type inference failed for: r3v4, types: [long] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static AudioMessage buildMsg(String str, String str2, boolean z11) throws Throwable {
        MediaPlayer mediaPlayer;
        int audioMmsMaxDuration;
        String userName = RKCloud.getUserName();
        MediaPlayer mediaPlayer2 = null;
        if (TextUtils.isEmpty(str) || str.length() > 50 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(userName)) {
            RKCloudLog.m121565d(TAG, "buildMsg--params are error.");
            return null;
        }
        File file = new File(str2);
        if (!file.exists() || !file.isFile() || 0 == file.length()) {
            RKCloudLog.m121565d(TAG, "buildMsg--media file is null or not exist, or not real file. ");
            return null;
        }
        ?? length = file.length();
        try {
            if (length > RKCloud.getMediaMmsMaxSize()) {
                RKCloudLog.m121565d(TAG, "buildMsg--media file's length beyond maximum value. ");
                return null;
            }
            try {
                mediaPlayer = new MediaPlayer();
                try {
                    mediaPlayer.setDataSource(str2);
                    mediaPlayer.prepare();
                    audioMmsMaxDuration = (int) Math.floor(mediaPlayer.getDuration() / 1000.0f);
                    mediaPlayer.reset();
                    mediaPlayer.release();
                } catch (Exception e11) {
                    e = e11;
                    RKCloudLog.m121565d(TAG, "get media file's duration exception, info=" + e.getMessage());
                    e.getStackTrace();
                    if (mediaPlayer != null) {
                        mediaPlayer.reset();
                        mediaPlayer.release();
                    }
                    audioMmsMaxDuration = 0;
                    length = 1;
                    if (audioMmsMaxDuration >= 1) {
                    }
                }
            } catch (Exception e12) {
                e = e12;
                mediaPlayer = null;
            } catch (Throwable th2) {
                th = th2;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.reset();
                    mediaPlayer2.release();
                }
                throw th;
            }
            length = 1;
            if (audioMmsMaxDuration >= 1) {
                RKCloudLog.m121565d(TAG, "buildMsg--media file is error, duration is less than 1s.");
                return null;
            }
            if (audioMmsMaxDuration > RKCloud.getAudioMmsMaxDuration() + 2) {
                RKCloudLog.m121565d(TAG, "buildMsg--media file's duration is exceed.");
                return null;
            }
            if (audioMmsMaxDuration > RKCloud.getAudioMmsMaxDuration()) {
                audioMmsMaxDuration = RKCloud.getAudioMmsMaxDuration();
            }
            AudioMessage audioMessage = new AudioMessage();
            audioMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            audioMessage.mChatId = str;
            audioMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
            audioMessage.mSender = userName;
            audioMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
            audioMessage.mMsgTime = System.currentTimeMillis() / 1000;
            audioMessage.mCreatedTime = System.currentTimeMillis();
            audioMessage.mFileSize = file.length();
            audioMessage.mDuration = audioMmsMaxDuration;
            audioMessage.mFileName = ChatUtils.getFileName(str2);
            audioMessage.mFilePath = RKCloudChatBaseMessage.reNameSendMMSFileName(file, audioMessage.mMsgSerialNum, z11, RKCloudChatMessageManagerImpl.DIR_AUDIO_FLAG);
            return audioMessage;
        } catch (Throwable th3) {
            th = th3;
            mediaPlayer2 = length;
        }
    }

    public int getDuration() {
        return this.mDuration;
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
        return "AUDIO";
    }

    public static AudioMessage buildReceivedMsg(String str, String str2, String str3, long j11, String str4, long j12, int i11, long j13) {
        if (!TextUtils.isEmpty(str) && str.length() <= 50 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && i11 > 0) {
            AudioMessage audioMessage = new AudioMessage();
            audioMessage.mMsgSerialNum = str3;
            audioMessage.mChatId = str.toLowerCase(Locale.US);
            audioMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                audioMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                audioMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                audioMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                audioMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            if (j13 <= 0) {
                j13 = System.currentTimeMillis() / 1000;
            }
            audioMessage.mMsgTime = j13;
            audioMessage.mFileId = j11;
            audioMessage.mFileName = str4;
            audioMessage.mFileSize = j12;
            audioMessage.mDuration = i11;
            return audioMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }
}
