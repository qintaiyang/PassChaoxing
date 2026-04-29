package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkParams implements Parcelable {
    public static final Parcelable.Creator<WatermarkParams> CREATOR = new C7583a();
    public static final int TYPE_IMAGE = 0;
    public static final int TYPE_OFFICE = 3;
    public static final int TYPE_PDF = 1;
    public static final int TYPE_VIDEO = 2;
    private int fileType;
    private int height;
    private String imageUrl;
    private String objectId;
    private String resId;
    private int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams$a */
    public class C7583a implements Parcelable.Creator<WatermarkParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WatermarkParams createFromParcel(Parcel parcel) {
            return new WatermarkParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WatermarkParams[] newArray(int i11) {
            return new WatermarkParams[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WatermarkParams$b */
    public @interface InterfaceC7584b {
    }

    public WatermarkParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WatermarkParams(Parcel parcel) {
        this.imageUrl = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.resId = parcel.readString();
        this.objectId = parcel.readString();
        this.fileType = parcel.readInt();
    }

    public int getFileType() {
        return this.fileType;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getResId() {
        return this.resId;
    }

    public int getWidth() {
        return this.width;
    }

    public void setFileType(int i11) {
        this.fileType = i11;
    }

    public void setHeight(int i11) {
        this.height = i11;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setResId(String str) {
        this.resId = str;
    }

    public void setWidth(int i11) {
        this.width = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.imageUrl);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.resId);
        parcel.writeString(this.objectId);
        parcel.writeInt(this.fileType);
    }
}
