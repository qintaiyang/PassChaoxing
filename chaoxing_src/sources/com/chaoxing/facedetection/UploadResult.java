package com.chaoxing.facedetection;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.facedetection.bean.FaceInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadResult implements Parcelable {
    public static final Parcelable.Creator<UploadResult> CREATOR = new C6869a();
    private FaceInfo faceInfo;
    private String objectIdStr;
    private String rawData;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.UploadResult$a */
    public class C6869a implements Parcelable.Creator<UploadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadResult createFromParcel(Parcel parcel) {
            return new UploadResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadResult[] newArray(int i11) {
            return new UploadResult[i11];
        }
    }

    public UploadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UploadResult(Parcel parcel) {
        this.status = parcel.readInt();
        this.objectIdStr = parcel.readString();
        this.rawData = parcel.readString();
        this.faceInfo = (FaceInfo) parcel.readParcelable(FaceInfo.class.getClassLoader());
    }

    public FaceInfo getFaceInfo() {
        return this.faceInfo;
    }

    public String getObjectIdStr() {
        return this.objectIdStr;
    }

    public String getRawData() {
        return this.rawData;
    }

    public int getStatus() {
        return this.status;
    }

    public void setFaceInfo(FaceInfo faceInfo) {
        this.faceInfo = faceInfo;
    }

    public void setObjectIdStr(String str) {
        this.objectIdStr = str;
    }

    public void setRawData(String str) {
        this.rawData = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.status);
        parcel.writeString(this.objectIdStr);
        parcel.writeString(this.rawData);
        parcel.writeParcelable(this.faceInfo, i11);
    }
}
