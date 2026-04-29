package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCalCalorieParameter implements Parcelable {
    public static final Parcelable.Creator<LDCalCalorieParameter> CREATOR = new Parcelable.Creator<LDCalCalorieParameter>() { // from class: com.landicorp.android.band.bean.LDCalCalorieParameter.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCalCalorieParameter createFromParcel(Parcel parcel) {
            return new LDCalCalorieParameter(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCalCalorieParameter[] newArray(int i11) {
            return new LDCalCalorieParameter[i11];
        }
    };
    private boolean isFemale;
    private int mAge;
    private int mHeight;
    private int mRunsteps;
    private int mWalksteps;
    private int mWeight;

    public LDCalCalorieParameter() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDCalCalorieParameter(Parcel parcel) {
        this.isFemale = parcel.readByte() != 0;
        this.mHeight = parcel.readInt();
        this.mWeight = parcel.readInt();
        this.mAge = parcel.readInt();
        this.mRunsteps = parcel.readInt();
        this.mWalksteps = parcel.readInt();
    }

    public int getAge() {
        return this.mAge;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getRunsteps() {
        return this.mRunsteps;
    }

    public int getWalksteps() {
        return this.mWalksteps;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public boolean isFemale() {
        return this.isFemale;
    }

    public void setAge(int i11) {
        this.mAge = i11;
    }

    public void setFemale(boolean z11) {
        this.isFemale = z11;
    }

    public void setHeight(int i11) {
        this.mHeight = i11;
    }

    public void setRunsteps(int i11) {
        this.mRunsteps = i11;
    }

    public void setWalksteps(int i11) {
        this.mWalksteps = i11;
    }

    public void setWeight(int i11) {
        this.mWeight = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isFemale ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mHeight);
        parcel.writeInt(this.mWeight);
        parcel.writeInt(this.mAge);
        parcel.writeInt(this.mRunsteps);
        parcel.writeInt(this.mWalksteps);
    }
}
