package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LiveStatus implements Parcelable {
    public static final Parcelable.Creator<LiveStatus> CREATOR = new C7412a();
    private int ifreview;
    private int livestatus;
    private String message;
    private int reviewCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.LiveStatus$a */
    public class C7412a implements Parcelable.Creator<LiveStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveStatus createFromParcel(Parcel in2) {
            return new LiveStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveStatus[] newArray(int size) {
            return new LiveStatus[size];
        }
    }

    public LiveStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LiveStatus(Parcel in2) {
        this.message = in2.readString();
        this.ifreview = in2.readInt();
        this.reviewCount = in2.readInt();
        this.livestatus = in2.readInt();
    }

    public int getIfreview() {
        return this.ifreview;
    }

    public int getLivestatus() {
        return this.livestatus;
    }

    public String getMessage() {
        return this.message;
    }

    public int getReviewCount() {
        return this.reviewCount;
    }

    public void setIfreview(int ifreview) {
        this.ifreview = ifreview;
    }

    public void setLivestatus(int livestatus) {
        this.livestatus = livestatus;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setReviewCount(int reviewCount) {
        this.reviewCount = reviewCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.message);
        dest.writeInt(this.ifreview);
        dest.writeInt(this.reviewCount);
        dest.writeInt(this.livestatus);
    }
}
