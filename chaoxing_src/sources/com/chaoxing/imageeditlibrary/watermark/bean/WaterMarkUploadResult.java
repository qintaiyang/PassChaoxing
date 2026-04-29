package com.chaoxing.imageeditlibrary.watermark.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WaterMarkUploadResult implements Parcelable {
    public static final Parcelable.Creator<WaterMarkUploadResult> CREATOR = new C7578a();
    private String message;
    private String objectId;
    private String resId;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.bean.WaterMarkUploadResult$a */
    public class C7578a implements Parcelable.Creator<WaterMarkUploadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WaterMarkUploadResult createFromParcel(Parcel parcel) {
            return new WaterMarkUploadResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WaterMarkUploadResult[] newArray(int i11) {
            return new WaterMarkUploadResult[i11];
        }
    }

    public WaterMarkUploadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WaterMarkUploadResult(Parcel parcel) {
        this.result = parcel.readInt();
        this.message = parcel.readString();
        this.resId = parcel.readString();
        this.objectId = parcel.readString();
    }

    public String getMessage() {
        return this.message;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getResId() {
        return this.resId;
    }

    public int getResult() {
        return this.result;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setObjectId(String str) {
        this.objectId = str;
    }

    public void setResId(String str) {
        this.resId = str;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeString(this.message);
        parcel.writeString(this.resId);
        parcel.writeString(this.objectId);
    }
}
