package com.chaoxing.mobile.group.dao;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupMessageTip implements Parcelable {
    public static final Parcelable.Creator<GroupMessageTip> CREATOR = new C14134a();
    private String groupBBSId;
    private String groupId;
    private long lastUpdateTime;
    private int suppressTip;
    private String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.dao.GroupMessageTip$a */
    public class C14134a implements Parcelable.Creator<GroupMessageTip> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupMessageTip createFromParcel(Parcel in2) {
            return new GroupMessageTip(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupMessageTip[] newArray(int size) {
            return new GroupMessageTip[size];
        }
    }

    public GroupMessageTip() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupMessageTip(Parcel in2) {
        this.userId = in2.readString();
        this.groupId = in2.readString();
        this.groupBBSId = in2.readString();
        this.lastUpdateTime = in2.readLong();
        this.suppressTip = in2.readInt();
    }

    public String getGroupBBSId() {
        return this.groupBBSId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public int getSuppressTip() {
        return this.suppressTip;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setGroupBBSId(String groupBBSId) {
        this.groupBBSId = groupBBSId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setLastUpdateTime(long lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public void setSuppressTip(int suppressTip) {
        this.suppressTip = suppressTip;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.userId);
        dest.writeString(this.groupId);
        dest.writeString(this.groupBBSId);
        dest.writeLong(this.lastUpdateTime);
        dest.writeInt(this.suppressTip);
    }
}
