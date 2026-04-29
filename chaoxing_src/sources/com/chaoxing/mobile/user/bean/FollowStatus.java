package com.chaoxing.mobile.user.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FollowStatus implements Parcelable {
    public static final Parcelable.Creator<FollowStatus> CREATOR = new C22726a();
    private boolean isCare;
    private boolean isFollowed;
    private boolean isFollower;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.bean.FollowStatus$a */
    public class C22726a implements Parcelable.Creator<FollowStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FollowStatus createFromParcel(Parcel parcel) {
            return new FollowStatus(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FollowStatus[] newArray(int i11) {
            return new FollowStatus[i11];
        }
    }

    public FollowStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FollowStatus(Parcel parcel) {
        this.isFollower = parcel.readByte() != 0;
        this.isFollowed = parcel.readByte() != 0;
        this.isCare = parcel.readByte() != 0;
    }

    public boolean isCare() {
        return this.isCare;
    }

    public boolean isFollowed() {
        return this.isFollowed;
    }

    public boolean isFollower() {
        return this.isFollower;
    }

    public void setCare(boolean z11) {
        this.isCare = z11;
    }

    public void setFollowed(boolean z11) {
        this.isFollowed = z11;
    }

    public void setFollower(boolean z11) {
        this.isFollower = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isFollower ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFollowed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCare ? (byte) 1 : (byte) 0);
    }
}
