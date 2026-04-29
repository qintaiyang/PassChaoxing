package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttentionState implements Parcelable {
    public static final Parcelable.Creator<AttentionState> CREATOR = new C16767a();
    private boolean isCare;
    private boolean isFollowed;
    private boolean isFollower;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.AttentionState$a */
    public class C16767a implements Parcelable.Creator<AttentionState> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttentionState createFromParcel(Parcel in2) {
            return new AttentionState(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttentionState[] newArray(int size) {
            return new AttentionState[size];
        }
    }

    public AttentionState() {
        this.isFollower = false;
        this.isFollowed = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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

    public void setCare(boolean care) {
        this.isCare = care;
    }

    public void setFollowed(boolean followed) {
        this.isFollowed = followed;
    }

    public void setFollower(boolean follower) {
        this.isFollower = follower;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isFollower ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFollowed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCare ? (byte) 1 : (byte) 0);
    }

    public AttentionState(Parcel in2) {
        this.isFollower = false;
        this.isFollowed = false;
        this.isFollower = in2.readByte() != 0;
        this.isFollowed = in2.readByte() != 0;
        this.isCare = in2.readByte() != 0;
    }
}
