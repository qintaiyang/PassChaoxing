package com.chaoxing.mobile.main.branch.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Integral implements Parcelable {
    public static final Parcelable.Creator<Integral> CREATOR = new C16950a();
    private String pageUrl;
    private int totalPoints;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.branch.model.Integral$a */
    public class C16950a implements Parcelable.Creator<Integral> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integral createFromParcel(Parcel in2) {
            return new Integral(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integral[] newArray(int size) {
            return new Integral[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPageUrl() {
        return this.pageUrl;
    }

    public int getTotalPoints() {
        return this.totalPoints;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.totalPoints);
        dest.writeString(this.pageUrl);
    }

    public Integral(Parcel in2) {
        this.totalPoints = in2.readInt();
        this.pageUrl = in2.readString();
    }
}
