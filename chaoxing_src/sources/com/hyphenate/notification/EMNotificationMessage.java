package com.hyphenate.notification;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMNotificationMessage implements Parcelable {
    public static final Parcelable.Creator<EMNotificationMessage> CREATOR = new Parcelable.Creator<EMNotificationMessage>() { // from class: com.hyphenate.notification.EMNotificationMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMNotificationMessage createFromParcel(Parcel parcel) {
            return new EMNotificationMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EMNotificationMessage[] newArray(int i11) {
            return new EMNotificationMessage[i11];
        }
    };
    int badgeAdd;
    String badgeClass;
    int badgeSet;
    String extras;
    boolean needNotification;
    boolean notificationAutoClear;
    String notificationBigPicPath;
    String notificationBigText;
    long notificationCancelTime;
    String notificationChannelId;
    int notificationChannelLevel;
    String notificationChannelName;
    String notificationContent;
    long notificationExpiresTime;
    String notificationIconUrl;
    int notificationNotifyId;
    boolean notificationSound;
    int notificationStyle;
    String notificationTitle;
    boolean notificationVibrate;
    String openAction;
    String openActivity;
    int openType;
    String openUrl;

    public EMNotificationMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EMNotificationMessage(Parcel parcel) {
        this.notificationTitle = parcel.readString();
        this.notificationContent = parcel.readString();
        this.notificationStyle = parcel.readInt();
        this.notificationIconUrl = parcel.readString();
        this.notificationBigPicPath = parcel.readString();
        this.notificationBigText = parcel.readString();
        this.notificationChannelId = parcel.readString();
        this.notificationChannelName = parcel.readString();
        this.notificationChannelLevel = parcel.readInt();
        this.notificationNotifyId = parcel.readInt();
        this.notificationAutoClear = parcel.readByte() != 0;
        this.notificationSound = parcel.readByte() != 0;
        this.notificationVibrate = parcel.readByte() != 0;
        this.notificationExpiresTime = parcel.readLong();
        this.notificationCancelTime = parcel.readLong();
        this.openType = parcel.readInt();
        this.openUrl = parcel.readString();
        this.openAction = parcel.readString();
        this.openActivity = parcel.readString();
        this.extras = parcel.readString();
        this.badgeAdd = parcel.readInt();
        this.badgeSet = parcel.readInt();
        this.badgeClass = parcel.readString();
        this.needNotification = parcel.readByte() != 0;
    }

    public int getBadgeAdd() {
        return this.badgeAdd;
    }

    public String getBadgeClass() {
        return this.badgeClass;
    }

    public int getBadgeSet() {
        return this.badgeSet;
    }

    public String getExtras() {
        return this.extras;
    }

    public String getNotificationBigPicPath() {
        return this.notificationBigPicPath;
    }

    public String getNotificationBigText() {
        return this.notificationBigText;
    }

    public long getNotificationCancelTime() {
        return this.notificationCancelTime;
    }

    public String getNotificationChannelId() {
        return this.notificationChannelId;
    }

    public int getNotificationChannelLevel() {
        return this.notificationChannelLevel;
    }

    public String getNotificationChannelName() {
        return this.notificationChannelName;
    }

    public String getNotificationContent() {
        return this.notificationContent;
    }

    public long getNotificationExpiresTime() {
        return this.notificationExpiresTime;
    }

    public String getNotificationIconUrl() {
        return this.notificationIconUrl;
    }

    public int getNotificationNotifyId() {
        return this.notificationNotifyId;
    }

    public int getNotificationStyle() {
        return this.notificationStyle;
    }

    public String getNotificationTitle() {
        return this.notificationTitle;
    }

    public String getOpenAction() {
        return this.openAction;
    }

    public String getOpenActivity() {
        return this.openActivity;
    }

    public int getOpenType() {
        return this.openType;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public boolean isNeedNotification() {
        return this.needNotification;
    }

    public boolean isNotificationAutoClear() {
        return this.notificationAutoClear;
    }

    public boolean isNotificationSound() {
        return this.notificationSound;
    }

    public boolean isNotificationVibrate() {
        return this.notificationVibrate;
    }

    public void setBadgeAdd(int i11) {
        this.badgeAdd = i11;
    }

    public void setBadgeClass(String str) {
        this.badgeClass = str;
    }

    public void setBadgeSet(int i11) {
        this.badgeSet = i11;
    }

    public void setExtras(String str) {
        this.extras = str;
    }

    public void setNeedNotification(boolean z11) {
        this.needNotification = z11;
    }

    public void setNotificationAutoClear(boolean z11) {
        this.notificationAutoClear = z11;
    }

    public void setNotificationBigPicPath(String str) {
        this.notificationBigPicPath = str;
    }

    public void setNotificationBigText(String str) {
        this.notificationBigText = str;
    }

    public void setNotificationCancelTime(long j11) {
        this.notificationCancelTime = j11;
    }

    public void setNotificationChannelId(String str) {
        this.notificationChannelId = str;
    }

    public void setNotificationChannelLevel(int i11) {
        this.notificationChannelLevel = i11;
    }

    public void setNotificationChannelName(String str) {
        this.notificationChannelName = str;
    }

    public void setNotificationContent(String str) {
        this.notificationContent = str;
    }

    public void setNotificationExpiresTime(long j11) {
        this.notificationExpiresTime = j11;
    }

    public void setNotificationIconUrl(String str) {
        this.notificationIconUrl = str;
    }

    public void setNotificationNotifyId(int i11) {
        this.notificationNotifyId = i11;
    }

    public void setNotificationSound(boolean z11) {
        this.notificationSound = z11;
    }

    public void setNotificationStyle(int i11) {
        this.notificationStyle = i11;
    }

    public void setNotificationTitle(String str) {
        this.notificationTitle = str;
    }

    public void setNotificationVibrate(boolean z11) {
        this.notificationVibrate = z11;
    }

    public void setOpenAction(String str) {
        this.openAction = str;
    }

    public void setOpenActivity(String str) {
        this.openActivity = str;
    }

    public void setOpenType(int i11) {
        this.openType = i11;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public String toString() {
        return "EMNotificationMessage{notificationTitle='" + this.notificationTitle + "', notificationContent='" + this.notificationContent + "', notificationStyle=" + this.notificationStyle + ", notificationIconUrl='" + this.notificationIconUrl + "', notificationBigPicPath='" + this.notificationBigPicPath + "', notificationBigText='" + this.notificationBigText + "', notificationChannelId='" + this.notificationChannelId + "', notificationChannelName='" + this.notificationChannelName + "', notificationChannelLevel=" + this.notificationChannelLevel + ", notificationNotifyId=" + this.notificationNotifyId + ", notificationAutoClear=" + this.notificationAutoClear + ", notificationSound=" + this.notificationSound + ", notificationVibrate=" + this.notificationVibrate + ", notificationExpiresTime=" + this.notificationExpiresTime + ", notificationCancelTime=" + this.notificationCancelTime + ", openType=" + this.openType + ", openUrl='" + this.openUrl + "', openAction='" + this.openAction + "', openActivity='" + this.openActivity + "', extras='" + this.extras + "', badgeAdd=" + this.badgeAdd + ", badgeSet=" + this.badgeSet + ", badgeClass='" + this.badgeClass + "', needNotification=" + this.needNotification + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.notificationTitle);
        parcel.writeString(this.notificationContent);
        parcel.writeInt(this.notificationStyle);
        parcel.writeString(this.notificationIconUrl);
        parcel.writeString(this.notificationBigPicPath);
        parcel.writeString(this.notificationBigText);
        parcel.writeString(this.notificationChannelId);
        parcel.writeString(this.notificationChannelName);
        parcel.writeInt(this.notificationChannelLevel);
        parcel.writeInt(this.notificationNotifyId);
        parcel.writeByte(this.notificationAutoClear ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notificationSound ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notificationVibrate ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.notificationExpiresTime);
        parcel.writeLong(this.notificationCancelTime);
        parcel.writeInt(this.openType);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.openAction);
        parcel.writeString(this.openActivity);
        parcel.writeString(this.extras);
        parcel.writeInt(this.badgeAdd);
        parcel.writeInt(this.badgeSet);
        parcel.writeString(this.badgeClass);
        parcel.writeByte(this.needNotification ? (byte) 1 : (byte) 0);
    }

    public void readFromParcel(Parcel parcel) {
        boolean z11;
        boolean z12;
        boolean z13;
        this.notificationTitle = parcel.readString();
        this.notificationContent = parcel.readString();
        this.notificationStyle = parcel.readInt();
        this.notificationIconUrl = parcel.readString();
        this.notificationBigPicPath = parcel.readString();
        this.notificationBigText = parcel.readString();
        this.notificationChannelId = parcel.readString();
        this.notificationChannelName = parcel.readString();
        this.notificationChannelLevel = parcel.readInt();
        this.notificationNotifyId = parcel.readInt();
        boolean z14 = false;
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.notificationAutoClear = z11;
        if (parcel.readByte() != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.notificationSound = z12;
        if (parcel.readByte() != 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.notificationVibrate = z13;
        this.notificationExpiresTime = parcel.readLong();
        this.notificationCancelTime = parcel.readLong();
        this.openType = parcel.readInt();
        this.openUrl = parcel.readString();
        this.openAction = parcel.readString();
        this.openActivity = parcel.readString();
        this.extras = parcel.readString();
        this.badgeAdd = parcel.readInt();
        this.badgeSet = parcel.readInt();
        this.badgeClass = parcel.readString();
        if (parcel.readByte() != 0) {
            z14 = true;
        }
        this.needNotification = z14;
    }
}
