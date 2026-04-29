package com.rongkecloud.chat;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.rongkecloud.chat.impl.RKCloudChatMessageManagerImpl;
import com.rongkecloud.chat.impl.RKinnerBaseMessage;
import com.rongkecloud.chat.util.ChatUtils;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RKCloudChatBaseMessage extends RKinnerBaseMessage implements Parcelable {
    public static final Parcelable.Creator<RKCloudChatBaseMessage> CREATOR = new Parcelable.Creator<RKCloudChatBaseMessage>() { // from class: com.rongkecloud.chat.RKCloudChatBaseMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudChatBaseMessage createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            RKCloudChatBaseMessage textMessage = "TEXT".equals(string) ? new TextMessage() : "IMAGE".equals(string) ? new ImageMessage() : "AUDIO".equals(string) ? new AudioMessage() : "VIDEO".equals(string) ? new VideoMessage() : "FILE".equals(string) ? new FileMessage() : "CUSTOM".equals(string) ? new CustomMessage() : "LOCAL_TEXT".equals(string) ? new LocalMessage() : "TIP".equals(string) ? new TipMessage() : null;
            if (textMessage != null) {
                textMessage.mId = parcel.readLong();
                textMessage.mMsgSerialNum = parcel.readString();
                textMessage.mChatId = parcel.readString();
                String string2 = parcel.readString();
                textMessage.mDirection = !TextUtils.isEmpty(string2) ? MSG_DIRECTION.valueOf(string2) : null;
                textMessage.mSender = parcel.readString();
                String string3 = parcel.readString();
                textMessage.mStatus = TextUtils.isEmpty(string3) ? null : MSG_STATUS.valueOf(string3);
                textMessage.mMsgTime = parcel.readLong();
                textMessage.mCreatedTime = parcel.readLong();
                textMessage.mExtension = parcel.readString();
                textMessage.mContent = parcel.readString();
                textMessage.mFileId = parcel.readLong();
                textMessage.mThumbFileId = parcel.readLong();
                textMessage.mFilePath = parcel.readString();
                textMessage.mFileName = parcel.readString();
                textMessage.mFileSize = parcel.readLong();
                textMessage.mThumbPath = parcel.readString();
                textMessage.mDuration = parcel.readInt();
                textMessage.mImageWidth = parcel.readInt();
                textMessage.mImageHeight = parcel.readInt();
                textMessage.mMsgSummary = parcel.readString();
            }
            return textMessage;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudChatBaseMessage[] newArray(int i11) {
            return new RKCloudChatBaseMessage[i11];
        }
    };
    public static final String MSG_TYPE_AUDIO = "AUDIO";
    public static final String MSG_TYPE_CUSTOM = "CUSTOM";
    public static final String MSG_TYPE_FILE = "FILE";
    public static final String MSG_TYPE_IMAGE = "IMAGE";
    public static final String MSG_TYPE_LOCAL = "LOCAL_TEXT";
    public static final String MSG_TYPE_TEXT = "TEXT";
    public static final String MSG_TYPE_TIP = "TIP";
    public static final String MSG_TYPE_VIDEO = "VIDEO";
    private static final String TAG = "RKCloudChatBaseMessage";
    protected String mAtUser;
    public String mChatId;
    public String mChatType;
    public String mContent;
    public MSG_DIRECTION mDirection;
    public String mExtension;
    public String mFileName;
    public String mFilePath;
    public int mIsHistory;
    public String mMsgSerialNum;
    public String mSender;
    public MSG_STATUS mStatus;
    public String mThumbPath;
    public long mId = -1;
    public long mMsgTime = -1;
    public long mCreatedTime = -1;
    public long mFileId = -1;
    public long mThumbFileId = -1;
    public long mFileSize = -1;
    public int mDuration = -1;
    public boolean mIsDraft = false;
    public int mImageWidth = 0;
    public int mImageHeight = 0;
    public String mMsgSummary = "";
    public String mCustomReceipt = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MSG_DIRECTION {
        SEND,
        RECEIVE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MSG_STATUS {
        SEND_SENDING,
        SEND_FAILED,
        SEND_SENDED,
        SEND_ARRIVED,
        RECEIVE_RECEIVED,
        RECEIVE_DOWNING,
        RECEIVE_DOWNFAILED,
        RECEIVE_DOWNED,
        READED,
        MESSAGE_REVOKE
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract String getType();

    public boolean copyData(RKCloudChatBaseMessage rKCloudChatBaseMessage) {
        if (rKCloudChatBaseMessage == null || !rKCloudChatBaseMessage.mMsgSerialNum.equals(this.mMsgSerialNum)) {
            return false;
        }
        this.mId = rKCloudChatBaseMessage.mId;
        this.mChatId = rKCloudChatBaseMessage.mChatId;
        this.mDirection = rKCloudChatBaseMessage.mDirection;
        this.mSender = rKCloudChatBaseMessage.mSender;
        this.mStatus = rKCloudChatBaseMessage.mStatus;
        this.mMsgTime = rKCloudChatBaseMessage.mMsgTime;
        this.mCreatedTime = rKCloudChatBaseMessage.mCreatedTime;
        this.mExtension = rKCloudChatBaseMessage.mExtension;
        this.mContent = rKCloudChatBaseMessage.mContent;
        this.mFileId = rKCloudChatBaseMessage.mFileId;
        this.mThumbFileId = rKCloudChatBaseMessage.mThumbFileId;
        this.mFilePath = rKCloudChatBaseMessage.mFilePath;
        this.mFileName = rKCloudChatBaseMessage.mFileName;
        this.mFileSize = rKCloudChatBaseMessage.mFileSize;
        this.mThumbPath = rKCloudChatBaseMessage.mThumbPath;
        this.mDuration = rKCloudChatBaseMessage.mDuration;
        this.mImageWidth = rKCloudChatBaseMessage.mImageWidth;
        this.mImageHeight = rKCloudChatBaseMessage.mImageHeight;
        this.mMsgSummary = rKCloudChatBaseMessage.mMsgSummary;
        return true;
    }

    public String getChatId() {
        return this.mChatId;
    }

    public String getContent() {
        return this.mContent;
    }

    public long getCreatedTime() {
        return this.mCreatedTime;
    }

    public String getCustomReceipt() {
        return this.mCustomReceipt;
    }

    public MSG_DIRECTION getDirection() {
        return this.mDirection;
    }

    public String getExtension() {
        return this.mExtension;
    }

    public long getMsgCreasingId() {
        return this.mId;
    }

    public String getMsgSerialNum() {
        return this.mMsgSerialNum;
    }

    public long getMsgTime() {
        return this.mMsgTime;
    }

    public String getSender() {
        return this.mSender;
    }

    public MSG_STATUS getStatus() {
        return this.mStatus;
    }

    public String getmMsgSummary() {
        return this.mMsgSummary;
    }

    public boolean isHistory() {
        return this.mIsHistory == 1;
    }

    public void setCustomReceipt(String str) {
        this.mCustomReceipt = str;
    }

    public void setMsgTime(long j11) {
        this.mMsgTime = j11;
    }

    public void setStatus(MSG_STATUS msg_status) {
        this.mStatus = msg_status;
    }

    public void setmMsgSummary(String str) {
        this.mMsgSummary = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(TAG);
        stringBuffer.append("[");
        stringBuffer.append("id=");
        stringBuffer.append(this.mId);
        stringBuffer.append(", msgSerialNum=");
        stringBuffer.append(this.mMsgSerialNum);
        stringBuffer.append(", chatId=");
        stringBuffer.append(this.mChatId);
        stringBuffer.append(", direction=");
        MSG_DIRECTION msg_direction = this.mDirection;
        stringBuffer.append(msg_direction != null ? msg_direction.name() : "");
        stringBuffer.append(", sender=");
        stringBuffer.append(this.mSender);
        stringBuffer.append(", type=");
        stringBuffer.append(getType());
        stringBuffer.append(", status=");
        MSG_STATUS msg_status = this.mStatus;
        stringBuffer.append(msg_status != null ? msg_status.name() : "");
        stringBuffer.append(", msgTime=");
        stringBuffer.append(this.mMsgTime);
        stringBuffer.append(", createdTime=");
        stringBuffer.append(this.mCreatedTime);
        stringBuffer.append(", extension=");
        stringBuffer.append(this.mExtension);
        stringBuffer.append(", content=");
        stringBuffer.append(this.mContent);
        stringBuffer.append(", fileId=");
        stringBuffer.append(this.mFileId);
        stringBuffer.append(", thumgFileId=");
        stringBuffer.append(this.mThumbFileId);
        stringBuffer.append(", filePath=");
        stringBuffer.append(this.mFilePath);
        stringBuffer.append(", fileName=");
        stringBuffer.append(this.mFileName);
        stringBuffer.append(", fileSize=");
        stringBuffer.append(this.mFileSize);
        stringBuffer.append(", thumbPath=");
        stringBuffer.append(this.mThumbPath);
        stringBuffer.append(", mImageWidth=");
        stringBuffer.append(this.mImageWidth);
        stringBuffer.append(", mImageHeight=");
        stringBuffer.append(this.mImageHeight);
        stringBuffer.append(", mMsgSummary=");
        stringBuffer.append(this.mMsgSummary);
        stringBuffer.append(", mAtUser=");
        stringBuffer.append(this.mAtUser);
        stringBuffer.append(", duration=");
        stringBuffer.append(this.mDuration);
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public static String reNameSendMMSFileName(File file, String str, boolean z11, String str2) {
        String strSubstring;
        String absolutePath = file.getAbsolutePath();
        if (!"images".equals(str2) && !TextUtils.isEmpty(absolutePath) && -1 != absolutePath.lastIndexOf(C3734b.f7400h)) {
            strSubstring = absolutePath.substring(absolutePath.lastIndexOf(C3734b.f7400h));
        } else {
            strSubstring = "";
        }
        String str3 = String.format("%s%s/%s%s", RKCloudChatMessageManagerImpl.getInstance().getUserRootDir(), str2, str, strSubstring);
        File file2 = new File(str3);
        if ((file2.getParentFile().exists() || file2.getParentFile().mkdirs()) && (!z11 ? !(!absolutePath.contains(RKCloudChatMessageManagerImpl.TEMP_DIR) ? !ChatUtils.copyFile(file, file2) : !file.renameTo(file2)) : ChatUtils.copyFile(file, file2))) {
            return str3;
        }
        return absolutePath;
    }

    public void setExtension(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 1024) {
            this.mExtension = "";
        } else {
            this.mExtension = str;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        String strName;
        parcel.writeString(getType());
        parcel.writeLong(this.mId);
        parcel.writeString(this.mMsgSerialNum);
        parcel.writeString(this.mChatId);
        MSG_DIRECTION msg_direction = this.mDirection;
        String strName2 = "";
        if (msg_direction == null) {
            strName = "";
        } else {
            strName = msg_direction.name();
        }
        parcel.writeString(strName);
        parcel.writeString(this.mSender);
        MSG_STATUS msg_status = this.mStatus;
        if (msg_status != null) {
            strName2 = msg_status.name();
        }
        parcel.writeString(strName2);
        parcel.writeLong(this.mMsgTime);
        parcel.writeLong(this.mCreatedTime);
        parcel.writeString(this.mExtension);
        parcel.writeString(this.mContent);
        parcel.writeLong(this.mFileId);
        parcel.writeLong(this.mThumbFileId);
        parcel.writeString(this.mFilePath);
        parcel.writeString(this.mFileName);
        parcel.writeLong(this.mFileSize);
        parcel.writeString(this.mThumbPath);
        parcel.writeInt(this.mDuration);
        parcel.writeInt(this.mImageWidth);
        parcel.writeInt(this.mImageHeight);
        parcel.writeString(this.mMsgSummary);
    }
}
