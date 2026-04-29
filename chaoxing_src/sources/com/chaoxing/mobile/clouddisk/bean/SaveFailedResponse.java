package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SaveFailedResponse implements Parcelable {
    public static final Parcelable.Creator<SaveFailedResponse> CREATOR = new C10338a();
    private String msg;
    private long resid;
    private boolean success;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.SaveFailedResponse$a */
    public class C10338a implements Parcelable.Creator<SaveFailedResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SaveFailedResponse createFromParcel(Parcel source) {
            return new SaveFailedResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SaveFailedResponse[] newArray(int size) {
            return new SaveFailedResponse[size];
        }
    }

    public SaveFailedResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SaveFailedResponse(Parcel in2) {
        this.msg = in2.readString();
        this.success = in2.readByte() != 0;
        this.resid = in2.readLong();
    }

    public String getMsg() {
        return this.msg;
    }

    public long getResid() {
        return this.resid;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResid(long resid) {
        this.resid = resid;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.msg);
        parcel.writeByte(this.success ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.resid);
    }
}
