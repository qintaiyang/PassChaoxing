package com.chaoxing.facedetection.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceInfo implements Parcelable {
    public static final Parcelable.Creator<FaceInfo> CREATOR = new C6874a();
    private String collectedObjectStr;
    private int openUpload;
    private int updateFaceStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.bean.FaceInfo$a */
    public class C6874a implements Parcelable.Creator<FaceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceInfo createFromParcel(Parcel parcel) {
            return new FaceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceInfo[] newArray(int i11) {
            return new FaceInfo[i11];
        }
    }

    public FaceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FaceInfo(Parcel parcel) {
        this.openUpload = parcel.readInt();
        this.collectedObjectStr = parcel.readString();
        this.updateFaceStatus = parcel.readInt();
    }

    public String getCollectedObjectStr() {
        return this.collectedObjectStr;
    }

    public int getOpenUpload() {
        return this.openUpload;
    }

    public int getUpdateFaceStatus() {
        return this.updateFaceStatus;
    }

    public void setCollectedObjectStr(String str) {
        this.collectedObjectStr = str;
    }

    public void setOpenUpload(int i11) {
        this.openUpload = i11;
    }

    public void setUpdateFaceStatus(int i11) {
        this.updateFaceStatus = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.openUpload);
        parcel.writeString(this.collectedObjectStr);
        parcel.writeInt(this.updateFaceStatus);
    }
}
