package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceDataUploadResult implements Parcelable {
    public static final Parcelable.Creator<FaceDataUploadResult> CREATOR = new C19948a();
    private String msg;
    private String objectId;
    private int status;
    private int uploadStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.FaceDataUploadResult$a */
    public class C19948a implements Parcelable.Creator<FaceDataUploadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FaceDataUploadResult createFromParcel(Parcel in2) {
            return new FaceDataUploadResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FaceDataUploadResult[] newArray(int size) {
            return new FaceDataUploadResult[size];
        }
    }

    public FaceDataUploadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FaceDataUploadResult(Parcel in2) {
        this.status = in2.readInt();
        this.uploadStatus = in2.readInt();
        this.msg = in2.readString();
        this.objectId = in2.readString();
    }

    public String getMsg() {
        return this.msg;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public int getStatus() {
        return this.status;
    }

    public int getUploadStatus() {
        return this.uploadStatus;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUploadStatus(int uploadStatus) {
        this.uploadStatus = uploadStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.status);
        dest.writeInt(this.uploadStatus);
        dest.writeString(this.msg);
        dest.writeString(this.objectId);
    }
}
