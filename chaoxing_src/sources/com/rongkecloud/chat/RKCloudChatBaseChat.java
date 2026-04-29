package com.rongkecloud.chat;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class RKCloudChatBaseChat implements Parcelable {
    public static final int CHANGE_TYPE_GROUP_DESCRIPTION = 2;
    public static final int CHANGE_TYPE_GROUP_INFO = 6;
    public static final int CHANGE_TYPE_GROUP_JOIN_AUTHORITY = 5;
    public static final int CHANGE_TYPE_GROUP_NAME = 1;
    public static final int CHANGE_TYPE_GROUP_POPULATION = 4;
    public static final int CHANGE_TYPE_GROUP_TRANSFER = 3;
    public static final Parcelable.Creator<RKCloudChatBaseChat> CREATOR = new Parcelable.Creator<RKCloudChatBaseChat>() { // from class: com.rongkecloud.chat.RKCloudChatBaseChat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudChatBaseChat createFromParcel(Parcel parcel) {
            String string = parcel.readString();
            RKCloudChatBaseChat singleChat = SingleChat.CHAT_TYPE.equals(string) ? new SingleChat() : GroupChat.CHAT_TYPE.equals(string) ? new GroupChat() : null;
            if (singleChat == null) {
                return null;
            }
            singleChat.mChatId = parcel.readString();
            singleChat.mChatName = parcel.readString();
            singleChat.mGroupDescription = parcel.readString();
            singleChat.mCreater = parcel.readString();
            singleChat.mCreatedTime = parcel.readLong();
            singleChat.mTotalUsersCount = parcel.readInt();
            singleChat.mBgImgPath = parcel.readString();
            singleChat.mUnReadMsgCnt = parcel.readInt();
            singleChat.mRemindStatus = parcel.readInt();
            singleChat.mInviteAuth = parcel.readInt();
            singleChat.mIsTop = parcel.readInt();
            singleChat.mLastMsgId = parcel.readLong();
            singleChat.mLastMsgCreatedTime = parcel.readLong();
            return singleChat;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RKCloudChatBaseChat[] newArray(int i11) {
            return new RKCloudChatBaseChat[i11];
        }
    };
    public static final int LEAVE_ACTIVE_TYPE = 1;
    public static final int LEAVE_DISSOLVE_TYPE = 3;
    public static final int LEAVE_PASSIVE_TYPE = 2;
    private static final String TAG = "RKCloudChatBaseChat";
    public SpannableStringBuilder highLightName;
    public String mBgImgPath;
    public String mChatId;
    public String mChatName;
    public String mCreater;
    public String mGroupDescription;
    public RKCloudChatBaseMessage mLastMsgObj;
    public long mCreatedTime = -1;
    public long mLastMsgId = -1;
    public long mLastMsgCreatedTime = -1;
    public int mRemindStatus = -1;
    public int mInviteAuth = -1;
    public long mInfoLastSyncTime = -1;
    public long mUserLastSyncTime = -1;
    public int mTotalUsersCount = -1;
    public int mUnReadMsgCnt = -1;
    public int mIsTop = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract String getChatShowName();

    public abstract String getChatType();

    public boolean copyData(RKCloudChatBaseChat rKCloudChatBaseChat) {
        if (rKCloudChatBaseChat == null || !rKCloudChatBaseChat.mChatId.equalsIgnoreCase(this.mChatId)) {
            return false;
        }
        this.mChatId = rKCloudChatBaseChat.mChatId;
        this.mChatName = rKCloudChatBaseChat.mChatName;
        this.mGroupDescription = rKCloudChatBaseChat.mGroupDescription;
        this.mCreater = rKCloudChatBaseChat.mCreater;
        this.mCreatedTime = rKCloudChatBaseChat.mCreatedTime;
        this.mLastMsgId = rKCloudChatBaseChat.mLastMsgId;
        this.mLastMsgCreatedTime = rKCloudChatBaseChat.mLastMsgCreatedTime;
        this.mLastMsgObj = rKCloudChatBaseChat.mLastMsgObj;
        this.mRemindStatus = rKCloudChatBaseChat.mRemindStatus;
        this.mBgImgPath = rKCloudChatBaseChat.mBgImgPath;
        this.mInviteAuth = rKCloudChatBaseChat.mInviteAuth;
        this.mUnReadMsgCnt = rKCloudChatBaseChat.mUnReadMsgCnt;
        this.mTotalUsersCount = rKCloudChatBaseChat.mTotalUsersCount;
        this.mIsTop = rKCloudChatBaseChat.mIsTop;
        return true;
    }

    public String getBackgroundImagePath() {
        return this.mBgImgPath;
    }

    public String getChatId() {
        return this.mChatId;
    }

    public long getCreatedTime() {
        return this.mCreatedTime;
    }

    public long getLastMsgCreatedTime() {
        long j11 = this.mLastMsgCreatedTime;
        if (j11 <= 0) {
            return 0L;
        }
        return j11;
    }

    public RKCloudChatBaseMessage getLastMsgObj() {
        return this.mLastMsgObj;
    }

    public boolean getRemindStatus() {
        return this.mRemindStatus == 1;
    }

    public int getUnReadMsgCnt() {
        int i11 = this.mUnReadMsgCnt;
        if (i11 <= 0) {
            return 0;
        }
        return i11;
    }

    public int getUserCounts() {
        int i11 = this.mTotalUsersCount;
        if (i11 <= 0) {
            return 0;
        }
        return i11;
    }

    public boolean isTop() {
        return this.mIsTop == 1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(TAG);
        sb2.append("[");
        sb2.append("chatId=");
        sb2.append(this.mChatId);
        sb2.append(", chatType=");
        sb2.append(getChatType());
        sb2.append(", chatName=");
        sb2.append(this.mChatName);
        sb2.append(", remark=");
        sb2.append(this.mGroupDescription);
        sb2.append(", creater=");
        sb2.append(this.mCreater);
        sb2.append(", createdTime=");
        sb2.append(this.mCreatedTime);
        sb2.append(", totalUsersCount=");
        sb2.append(this.mTotalUsersCount);
        sb2.append(", bgImgPath=");
        sb2.append(this.mBgImgPath);
        sb2.append(", unReadMsgCnt=");
        sb2.append(this.mUnReadMsgCnt);
        sb2.append(", remindStatus=");
        sb2.append(this.mRemindStatus == 1);
        sb2.append(", inviteAuth=");
        sb2.append(this.mInviteAuth == 1);
        sb2.append(", isTop=");
        sb2.append(this.mIsTop == 1);
        sb2.append(", lastMsgId=");
        sb2.append(this.mLastMsgId);
        sb2.append(", lastMsgCreatedTime=");
        sb2.append(this.mLastMsgCreatedTime);
        sb2.append(", lastMsgObj=");
        sb2.append(this.mLastMsgObj);
        sb2.append("]");
        return sb2.toString();
    }

    public void matchName(String str, BackgroundColorSpan backgroundColorSpan) {
        int iIndexOf = getChatShowName().toUpperCase().indexOf(str.toUpperCase());
        if (iIndexOf != -1) {
            int length = str.length() + iIndexOf;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getChatShowName());
            this.highLightName = spannableStringBuilder;
            if (backgroundColorSpan != null) {
                spannableStringBuilder.setSpan(backgroundColorSpan, iIndexOf, length, 33);
                return;
            }
            return;
        }
        this.highLightName = null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(getChatType());
        parcel.writeString(this.mChatId);
        parcel.writeString(this.mChatName);
        parcel.writeString(this.mGroupDescription);
        parcel.writeString(this.mCreater);
        parcel.writeLong(this.mCreatedTime);
        parcel.writeInt(this.mTotalUsersCount);
        parcel.writeString(this.mBgImgPath);
        parcel.writeInt(this.mUnReadMsgCnt);
        parcel.writeInt(this.mRemindStatus);
        parcel.writeInt(this.mInviteAuth);
        parcel.writeInt(this.mIsTop);
        parcel.writeLong(this.mLastMsgId);
        parcel.writeLong(this.mLastMsgCreatedTime);
    }
}
