package com.chaoxing.gallery;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CropConfig implements Parcelable {
    public static final Parcelable.Creator<CropConfig> CREATOR = new C7440a();
    public int aspectRatioX;
    public int aspectRatioY;
    public boolean supportCrop;
    public boolean supportFitScreenWidth;
    public boolean supportSettingSize;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.CropConfig$a */
    public class C7440a implements Parcelable.Creator<CropConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CropConfig createFromParcel(Parcel parcel) {
            return new CropConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CropConfig[] newArray(int i11) {
            return new CropConfig[i11];
        }
    }

    private CropConfig() {
        this.supportSettingSize = true;
        this.aspectRatioX = 1;
        this.aspectRatioY = 1;
        this.supportFitScreenWidth = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static CropConfig create(boolean z11) {
        CropConfig cropConfig = new CropConfig();
        cropConfig.supportCrop = z11;
        return cropConfig;
    }

    public CropConfig setAspectRatioX(int i11) {
        this.aspectRatioX = i11;
        return this;
    }

    public CropConfig setAspectRatioY(int i11) {
        this.aspectRatioY = i11;
        return this;
    }

    public CropConfig setSupportFitScreenWidth(boolean z11) {
        this.supportFitScreenWidth = z11;
        return this;
    }

    public CropConfig setSupportSettingSize(boolean z11) {
        this.supportSettingSize = z11;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.supportCrop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.supportSettingSize ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.aspectRatioX);
        parcel.writeInt(this.aspectRatioY);
        parcel.writeByte(this.supportFitScreenWidth ? (byte) 1 : (byte) 0);
    }

    public CropConfig(Parcel parcel) {
        this.supportSettingSize = true;
        this.aspectRatioX = 1;
        this.aspectRatioY = 1;
        this.supportFitScreenWidth = true;
        this.supportCrop = parcel.readByte() != 0;
        this.supportSettingSize = parcel.readByte() != 0;
        this.aspectRatioX = parcel.readInt();
        this.aspectRatioY = parcel.readInt();
        this.supportFitScreenWidth = parcel.readByte() != 0;
    }
}
