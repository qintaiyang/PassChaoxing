package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupUnreadMessage implements Parcelable {
    public static final Parcelable.Creator<GroupUnreadMessage> CREATOR = new C13535a();
    private String groupId;
    private String groupName;
    private boolean isCancelUnreadMsgRemind;
    private long lastUpdateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupUnreadMessage$a */
    public class C13535a implements Parcelable.Creator<GroupUnreadMessage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupUnreadMessage createFromParcel(Parcel source) {
            return new GroupUnreadMessage(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupUnreadMessage[] newArray(int size) {
            return new GroupUnreadMessage[size];
        }
    }

    public GroupUnreadMessage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupUnreadMessage(Parcel source) {
        this.groupId = source.readString();
        this.groupName = source.readString();
        this.lastUpdateTime = source.readLong();
        this.isCancelUnreadMsgRemind = source.readInt() != 0;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public boolean isCancelUnreadMsgRemind() {
        return this.isCancelUnreadMsgRemind;
    }

    public void setCancelUnreadMsgRemind(boolean isCancelUnreadMsgRemind) {
        this.isCancelUnreadMsgRemind = isCancelUnreadMsgRemind;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public String toString() {
        return "GroupUnreadMessage{groupId='" + this.groupId + "', groupName='" + this.groupName + "', lastUpdateTime=" + this.lastUpdateTime + ", isCancelUnreadMsgRemind=" + this.isCancelUnreadMsgRemind + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupId);
        parcel.writeString(this.groupName);
        parcel.writeLong(this.lastUpdateTime);
        parcel.writeInt(this.isCancelUnreadMsgRemind ? 1 : 0);
    }
}
