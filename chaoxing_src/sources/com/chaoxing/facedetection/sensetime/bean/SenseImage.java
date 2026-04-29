package com.chaoxing.facedetection.sensetime.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SenseImage implements Parcelable {
    public static final Parcelable.Creator<SenseImage> CREATOR = new C6902a();
    private String action;
    private String image;
    private String quality;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.sensetime.bean.SenseImage$a */
    public class C6902a implements Parcelable.Creator<SenseImage> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SenseImage createFromParcel(Parcel parcel) {
            return new SenseImage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SenseImage[] newArray(int i11) {
            return new SenseImage[i11];
        }
    }

    public SenseImage() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SenseImage(Parcel parcel) {
        this.action = parcel.readString();
        this.image = parcel.readString();
        this.quality = parcel.readString();
    }

    public String getAction() {
        return this.action;
    }

    public String getImage() {
        return this.image;
    }

    public String getQuality() {
        return this.quality;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setQuality(String str) {
        this.quality = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.action);
        parcel.writeString(this.image);
        parcel.writeString(this.quality);
    }
}
