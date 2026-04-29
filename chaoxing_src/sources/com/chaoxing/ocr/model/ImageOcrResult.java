package com.chaoxing.ocr.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.ocr.core.bean.ImageOcrData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ImageOcrResult implements Parcelable {
    public static final Parcelable.Creator<ImageOcrResult> CREATOR = new C23448a();
    private ImageOcrData data;
    private String msg;
    private boolean success;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.ocr.model.ImageOcrResult$a */
    public class C23448a implements Parcelable.Creator<ImageOcrResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageOcrResult createFromParcel(Parcel parcel) {
            return new ImageOcrResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ImageOcrResult[] newArray(int i11) {
            return new ImageOcrResult[i11];
        }
    }

    public ImageOcrResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ImageOcrResult(Parcel parcel) {
        this.success = parcel.readByte() != 0;
        this.msg = parcel.readString();
        this.data = (ImageOcrData) parcel.readParcelable(ImageOcrData.class.getClassLoader());
    }

    public ImageOcrData getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setData(ImageOcrData imageOcrData) {
        this.data = imageOcrData;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setSuccess(boolean z11) {
        this.success = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.success ? (byte) 1 : (byte) 0);
        parcel.writeString(this.msg);
        parcel.writeParcelable(this.data, i11);
    }
}
