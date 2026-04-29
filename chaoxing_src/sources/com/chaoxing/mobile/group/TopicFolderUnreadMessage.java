package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicFolderUnreadMessage implements Parcelable {
    public static final Parcelable.Creator<TopicFolderUnreadMessage> CREATOR = new C13630a();
    private String folderId;
    private String groupId;
    private boolean isCancelUnreadMsgRemind;
    private long lastUpdateTime;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicFolderUnreadMessage$a */
    public class C13630a implements Parcelable.Creator<TopicFolderUnreadMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TopicFolderUnreadMessage createFromParcel(Parcel in2) {
            return new TopicFolderUnreadMessage(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TopicFolderUnreadMessage[] newArray(int size) {
            return new TopicFolderUnreadMessage[size];
        }
    }

    public TopicFolderUnreadMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TopicFolderUnreadMessage(Parcel in2) {
        this.groupId = in2.readString();
        this.folderId = in2.readString();
        this.uid = in2.readString();
        this.lastUpdateTime = in2.readLong();
        this.isCancelUnreadMsgRemind = in2.readByte() != 0;
    }

    public String getFolderId() {
        return this.folderId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isCancelUnreadMsgRemind() {
        return this.isCancelUnreadMsgRemind;
    }

    public void setCancelUnreadMsgRemind(boolean isCancelUnreadMsgRemind) {
        this.isCancelUnreadMsgRemind = isCancelUnreadMsgRemind;
    }

    public void setFolderId(String folderId) {
        this.folderId = folderId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupId);
        parcel.writeString(this.folderId);
        parcel.writeString(this.uid);
        parcel.writeLong(this.lastUpdateTime);
        parcel.writeByte(this.isCancelUnreadMsgRemind ? (byte) 1 : (byte) 0);
    }
}
