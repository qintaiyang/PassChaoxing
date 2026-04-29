package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AttactionItem implements Parcelable {
    public static final Parcelable.Creator<AttactionItem> CREATOR = new C13678a();
    private boolean isCaredByMe;
    private boolean isFollowedByMe;
    private boolean isMyFollower;
    private String puid;
    private int state;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.AttactionItem$a */
    public class C13678a implements Parcelable.Creator<AttactionItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttactionItem createFromParcel(Parcel in2) {
            return new AttactionItem(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttactionItem[] newArray(int size) {
            return new AttactionItem[size];
        }
    }

    public AttactionItem(Parcel in2) {
        this.uid = in2.readString();
        this.puid = in2.readString();
        this.isMyFollower = in2.readByte() != 0;
        this.isFollowedByMe = in2.readByte() != 0;
        this.isCaredByMe = in2.readByte() != 0;
        this.state = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getState() {
        return this.state;
    }

    public String getUid() {
        return this.uid;
    }

    public boolean isCaredByMe() {
        return this.isCaredByMe;
    }

    public boolean isFollowedByMe() {
        return this.isFollowedByMe;
    }

    public boolean isMyFollower() {
        return this.isMyFollower;
    }

    public void setCaredByMe(boolean caredByMe) {
        this.isCaredByMe = caredByMe;
    }

    public void setFollowedByMe(boolean followedByMe) {
        this.isFollowedByMe = followedByMe;
    }

    public void setMyFollower(boolean myFollower) {
        this.isMyFollower = myFollower;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uid);
        parcel.writeString(this.puid);
        parcel.writeByte(this.isMyFollower ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFollowedByMe ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCaredByMe ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.state);
    }

    public void updateUserAttactState() {
        boolean zIsMyFollower = isMyFollower();
        boolean zIsFollowedByMe = isFollowedByMe();
        if (zIsMyFollower && zIsFollowedByMe) {
            setState(3);
            return;
        }
        if (zIsMyFollower && !zIsFollowedByMe) {
            setState(1);
        } else if (zIsFollowedByMe && !zIsMyFollower) {
            setState(2);
        } else {
            setState(4);
        }
    }

    public AttactionItem() {
    }
}
