package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDStepSize implements Parcelable {
    public static final Parcelable.Creator<LDStepSize> CREATOR = new Parcelable.Creator<LDStepSize>() { // from class: com.landicorp.android.band.bean.LDStepSize.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDStepSize createFromParcel(Parcel parcel) {
            return new LDStepSize(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDStepSize[] newArray(int i11) {
            return new LDStepSize[i11];
        }
    };
    private int mRunStep;
    private int mWalkStep;

    public LDStepSize() {
        this.mWalkStep = 0;
        this.mRunStep = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRunStep() {
        return this.mRunStep;
    }

    public int getWalkStep() {
        return this.mWalkStep;
    }

    public void setRunStep(int i11) {
        this.mRunStep = i11;
    }

    public void setWalkStep(int i11) {
        this.mWalkStep = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mWalkStep);
        parcel.writeInt(this.mRunStep);
    }

    public LDStepSize(Parcel parcel) {
        this.mWalkStep = parcel.readInt();
        this.mRunStep = parcel.readInt();
    }
}
