package com.chaoxing.facedetection.sensetime.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseSDKConfig implements Parcelable {
    public static final Parcelable.Creator<SenseSDKConfig> CREATOR = new C6904a();
    private int actionCount;
    private String candidate_actions;
    private int colorLiveness;
    private int defake;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.bean.SenseSDKConfig$a */
    public class C6904a implements Parcelable.Creator<SenseSDKConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseSDKConfig createFromParcel(Parcel parcel) {
            return new SenseSDKConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseSDKConfig[] newArray(int i11) {
            return new SenseSDKConfig[i11];
        }
    }

    public SenseSDKConfig() {
        this.actionCount = -1;
        this.colorLiveness = -1;
        this.defake = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActionCount() {
        return this.actionCount;
    }

    public String getCandidate_actions() {
        return this.candidate_actions;
    }

    public int getColorLiveness() {
        return this.colorLiveness;
    }

    public int getDefake() {
        return this.defake;
    }

    public void setActionCount(int i11) {
        this.actionCount = i11;
    }

    public void setCandidate_actions(String str) {
        this.candidate_actions = str;
    }

    public void setColorLiveness(int i11) {
        this.colorLiveness = i11;
    }

    public void setDefake(int i11) {
        this.defake = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.actionCount);
        parcel.writeInt(this.colorLiveness);
        parcel.writeInt(this.defake);
        parcel.writeString(this.candidate_actions);
    }

    public SenseSDKConfig(Parcel parcel) {
        this.actionCount = -1;
        this.colorLiveness = -1;
        this.defake = -1;
        this.actionCount = parcel.readInt();
        this.colorLiveness = parcel.readInt();
        this.defake = parcel.readInt();
        this.candidate_actions = parcel.readString();
    }
}
