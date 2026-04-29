package com.chaoxing.facedetection.sensetime.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseLiveResult implements Parcelable {
    public static final Parcelable.Creator<SenseLiveResult> CREATOR = new C6903a();
    private List<SenseImage> actionImages;
    private String defakeScore;
    private boolean liveness;
    private String livenessScore;
    private boolean multiFace;
    private List<SenseImage> qualityImages;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.bean.SenseLiveResult$a */
    public class C6903a implements Parcelable.Creator<SenseLiveResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseLiveResult createFromParcel(Parcel parcel) {
            return new SenseLiveResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseLiveResult[] newArray(int i11) {
            return new SenseLiveResult[i11];
        }
    }

    public SenseLiveResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenseLiveResult(Parcel parcel) {
        Parcelable.Creator<SenseImage> creator = SenseImage.CREATOR;
        this.actionImages = parcel.createTypedArrayList(creator);
        this.defakeScore = parcel.readString();
        this.liveness = parcel.readByte() != 0;
        this.livenessScore = parcel.readString();
        this.multiFace = parcel.readByte() != 0;
        this.qualityImages = parcel.createTypedArrayList(creator);
    }

    public List<SenseImage> getActionImages() {
        return this.actionImages;
    }

    public String getDefakeScore() {
        return this.defakeScore;
    }

    public String getLivenessScore() {
        return this.livenessScore;
    }

    public List<SenseImage> getQualityImages() {
        return this.qualityImages;
    }

    public boolean isLiveness() {
        return this.liveness;
    }

    public boolean isMultiFace() {
        return this.multiFace;
    }

    public void setActionImages(List<SenseImage> list) {
        this.actionImages = list;
    }

    public void setDefakeScore(String str) {
        this.defakeScore = str;
    }

    public void setLiveness(boolean z11) {
        this.liveness = z11;
    }

    public void setLivenessScore(String str) {
        this.livenessScore = str;
    }

    public void setMultiFace(boolean z11) {
        this.multiFace = z11;
    }

    public void setQualityImages(List<SenseImage> list) {
        this.qualityImages = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeTypedList(this.actionImages);
        parcel.writeString(this.defakeScore);
        parcel.writeByte(this.liveness ? (byte) 1 : (byte) 0);
        parcel.writeString(this.livenessScore);
        parcel.writeByte(this.multiFace ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.qualityImages);
    }
}
