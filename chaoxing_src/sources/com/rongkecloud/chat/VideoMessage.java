package com.rongkecloud.chat;

import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.media.ThumbnailUtils;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rongkecloud.chat.RKCloudChatBaseMessage;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.chat.util.ChatUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class VideoMessage extends RKCloudChatBaseMessage {
    private static final String TAG = "VideoMessage";
    public static final String TYPE = "VIDEO";

    public static VideoMessage buildForwardMsg(String str, String str2) {
        return buildMsg(str, str2, true);
    }

    public static VideoMessage buildMsg(String str, String str2) {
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
    private static VideoMessage buildMsg(String str, String str2, boolean z11) throws Throwable {
        MediaPlayer mediaPlayer;
        int videoMmsMaxDuration;
        String userName = RKCloud.getUserName();
        MediaPlayer mediaPlayer2 = null;
        bitmapDecodeFile = null;
        Bitmap bitmapDecodeFile = null;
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
                    videoMmsMaxDuration = (int) Math.floor(mediaPlayer.getDuration() / 1000.0f);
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
                    videoMmsMaxDuration = 0;
                    length = 1;
                    if (videoMmsMaxDuration >= 1) {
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
            if (videoMmsMaxDuration >= 1) {
                RKCloudLog.m121565d(TAG, "buildMsg--media file is error, duration is less than 1s.");
                return null;
            }
            if (videoMmsMaxDuration > RKCloud.getVideoMmsMaxDuration() + 2) {
                RKCloudLog.m121565d(TAG, "buildMsg--media file's duration is exceed.");
                return null;
            }
            if (videoMmsMaxDuration > RKCloud.getVideoMmsMaxDuration()) {
                videoMmsMaxDuration = RKCloud.getVideoMmsMaxDuration();
            }
            VideoMessage videoMessage = new VideoMessage();
            videoMessage.mMsgSerialNum = ChatUtils.createMsgSerialNum();
            videoMessage.mChatId = str.toLowerCase(Locale.US);
            videoMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
            videoMessage.mSender = userName;
            videoMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.SEND_SENDING;
            videoMessage.mMsgTime = System.currentTimeMillis() / 1000;
            videoMessage.mCreatedTime = System.currentTimeMillis();
            videoMessage.mFileSize = file.length();
            videoMessage.mDuration = videoMmsMaxDuration;
            videoMessage.mFileName = ChatUtils.getFileName(str2);
            String strReNameSendMMSFileName = RKCloudChatBaseMessage.reNameSendMMSFileName(file, videoMessage.mMsgSerialNum, z11, RKCloudChatMessageManagerImpl.DIR_VIDEO_FLAG);
            videoMessage.mFilePath = strReNameSendMMSFileName;
            String videoThumbnailFilePath = getVideoThumbnailFilePath(videoMessage.mMsgSerialNum, strReNameSendMMSFileName);
            videoMessage.mThumbPath = videoThumbnailFilePath;
            if (TextUtils.isEmpty(videoThumbnailFilePath)) {
                RKCloudLog.m121565d(TAG, "buildMsg--please check if your media file's type is correct.");
                return null;
            }
            try {
                try {
                    bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(videoMessage.mThumbPath);
                    if (bitmapDecodeFile != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("width", bitmapDecodeFile.getWidth());
                        jSONObject.put("height", bitmapDecodeFile.getHeight());
                    }
                } catch (Exception e13) {
                    e13.printStackTrace();
                    if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                    }
                }
                return videoMessage;
            } finally {
                if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                    bitmapDecodeFile.recycle();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            mediaPlayer2 = length;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String getVideoThumbnailFilePath(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th2;
        Bitmap bitmapCreateVideoThumbnail;
        Exception e11;
        File file = new File(String.format("%s%s/%s_thumb", RKCloudChatMessageManagerImpl.getInstance().getUserRootDir(), RKCloudChatMessageManagerImpl.DIR_VIDEO_FLAG, str));
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            return "";
        }
        try {
            bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str2, 3);
            if (bitmapCreateVideoThumbnail == null) {
                if (bitmapCreateVideoThumbnail != null) {
                    bitmapCreateVideoThumbnail.recycle();
                }
                return "";
            }
            try {
                bitmapCreateVideoThumbnail = Bitmap.createScaledBitmap(bitmapCreateVideoThumbnail, 200, 200, true);
                fileOutputStream = new FileOutputStream(file);
                try {
                    try {
                        bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        String absolutePath = file.getAbsolutePath();
                        try {
                            fileOutputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                        bitmapCreateVideoThumbnail.recycle();
                        return absolutePath;
                    } catch (Exception e13) {
                        e11 = e13;
                        e11.printStackTrace();
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (bitmapCreateVideoThumbnail != null) {
                            bitmapCreateVideoThumbnail.recycle();
                        }
                        return "";
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e15) {
                            e15.printStackTrace();
                        }
                    }
                    if (bitmapCreateVideoThumbnail != null) {
                        throw th2;
                    }
                    bitmapCreateVideoThumbnail.recycle();
                    throw th2;
                }
            } catch (Exception e16) {
                fileOutputStream = null;
                e11 = e16;
            } catch (Throwable th4) {
                fileOutputStream = null;
                th2 = th4;
                if (fileOutputStream != null) {
                }
                if (bitmapCreateVideoThumbnail != null) {
                }
            }
        } catch (Exception e17) {
            fileOutputStream = null;
            e11 = e17;
            bitmapCreateVideoThumbnail = null;
        } catch (Throwable th5) {
            fileOutputStream = null;
            th2 = th5;
            bitmapCreateVideoThumbnail = null;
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

    public int getImageHeight() {
        return this.mImageHeight;
    }

    public int getImageWidth() {
        return this.mImageWidth;
    }

    public String getThumbPath() {
        return this.mThumbPath;
    }

    @Override // com.rongkecloud.chat.RKCloudChatBaseMessage
    public String getType() {
        return "VIDEO";
    }

    public static VideoMessage buildReceivedMsg(String str, String str2, String str3, long j11, long j12, String str4, long j13, int i11, long j14) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4) && i11 > 0) {
            VideoMessage videoMessage = new VideoMessage();
            videoMessage.mMsgSerialNum = str3;
            videoMessage.mChatId = str;
            videoMessage.mSender = str2;
            if (str2.equalsIgnoreCase(RKCloud.getUserName())) {
                videoMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.SEND;
                videoMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.READED;
            } else {
                videoMessage.mDirection = RKCloudChatBaseMessage.MSG_DIRECTION.RECEIVE;
                videoMessage.mStatus = RKCloudChatBaseMessage.MSG_STATUS.RECEIVE_RECEIVED;
            }
            if (j14 <= 0) {
                j14 = System.currentTimeMillis() / 1000;
            }
            videoMessage.mMsgTime = j14;
            videoMessage.mFileId = j11;
            videoMessage.mFileName = str4;
            videoMessage.mFileSize = j13;
            videoMessage.mDuration = i11;
            videoMessage.mThumbFileId = j12;
            return videoMessage;
        }
        RKCloudLog.m121565d(TAG, "buildReceivedMsg--params are error.");
        return null;
    }
}
