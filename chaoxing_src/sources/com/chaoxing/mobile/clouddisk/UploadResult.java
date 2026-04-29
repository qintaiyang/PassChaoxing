package com.chaoxing.mobile.clouddisk;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class UploadResult implements Parcelable {
    public static final Parcelable.Creator<UploadResult> CREATOR = new C10291a();
    private String crc;
    private String errorMsg;
    private String objectid;
    private int result;
    private String status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.UploadResult$a */
    public class C10291a implements Parcelable.Creator<UploadResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UploadResult createFromParcel(Parcel source) {
            return new UploadResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UploadResult[] newArray(int size) {
            return new UploadResult[size];
        }
    }

    public UploadResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UploadResult(Parcel in2) {
        this.crc = in2.readString();
        this.objectid = in2.readString();
        this.status = in2.readString();
        this.result = in2.readInt();
        this.errorMsg = in2.readString();
    }

    public String getCrc() {
        return this.crc;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getObjectid() {
        return this.objectid;
    }

    public int getResult() {
        return this.result;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setObjectid(String objectid) {
        this.objectid = objectid;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.crc);
        dest.writeString(this.objectid);
        dest.writeString(this.status);
        dest.writeInt(this.result);
        dest.writeString(this.errorMsg);
    }
}
