package com.chaoxing.android.cxfile.mediastore;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Image extends Media {
    public static final Parcelable.Creator<Image> CREATOR = new C6292a();
    private String description;
    private String exposureTime;
    private String fNumber;
    private int iso;
    private int sceneCaptureType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.mediastore.Image$a */
    public class C6292a implements Parcelable.Creator<Image> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Image createFromParcel(Parcel parcel) {
            return new Image(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Image[] newArray(int i11) {
            return new Image[i11];
        }
    }

    public Image() {
    }

    public Image(Parcel parcel) {
        super(parcel);
        this.description = parcel.readString();
        this.exposureTime = parcel.readString();
        this.fNumber = parcel.readString();
        this.iso = parcel.readInt();
        this.sceneCaptureType = parcel.readInt();
    }

    public String getDescription() {
        return this.description;
    }

    public String getExposureTime() {
        return this.exposureTime;
    }

    public int getIso() {
        return this.iso;
    }

    public int getSceneCaptureType() {
        return this.sceneCaptureType;
    }

    public String getfNumber() {
        return this.fNumber;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setExposureTime(String str) {
        this.exposureTime = str;
    }

    public void setIso(int i11) {
        this.iso = i11;
    }

    public void setSceneCaptureType(int i11) {
        this.sceneCaptureType = i11;
    }

    public void setfNumber(String str) {
        this.fNumber = str;
    }

    @Override // com.chaoxing.android.cxfile.mediastore.Media, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.description);
        parcel.writeString(this.exposureTime);
        parcel.writeString(this.fNumber);
        parcel.writeInt(this.iso);
        parcel.writeInt(this.sceneCaptureType);
    }
}
