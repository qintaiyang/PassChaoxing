package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSimpleSportData implements Parcelable {
    public static final Parcelable.Creator<LDSimpleSportData> CREATOR = new Parcelable.Creator<LDSimpleSportData>() { // from class: com.landicorp.android.band.bean.LDSimpleSportData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSimpleSportData createFromParcel(Parcel parcel) {
            return new LDSimpleSportData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDSimpleSportData[] newArray(int i11) {
            return new LDSimpleSportData[i11];
        }
    };
    private int mCalorie;
    private int mDistance;
    private int mSteps;

    public LDSimpleSportData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDSimpleSportData(Parcel parcel) {
        this.mSteps = parcel.readInt();
        this.mCalorie = parcel.readInt();
        this.mDistance = parcel.readInt();
    }

    public int getCalorie() {
        return this.mCalorie;
    }

    public int getDistance() {
        return this.mDistance;
    }

    public int getSteps() {
        return this.mSteps;
    }

    public void setCalorie(int i11) {
        this.mCalorie = i11;
    }

    public void setDistance(int i11) {
        this.mDistance = i11;
    }

    public void setSteps(int i11) {
        this.mSteps = i11;
    }

    public String toString() {
        return "step = " + this.mSteps + "\ncalorie = " + this.mCalorie + " Cal\ndistance = " + this.mDistance + " m";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mSteps);
        parcel.writeInt(this.mCalorie);
        parcel.writeInt(this.mDistance);
    }
}
