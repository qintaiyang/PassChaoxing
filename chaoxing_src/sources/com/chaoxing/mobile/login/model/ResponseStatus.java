package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResponseStatus<T> implements Parcelable {
    public static final Parcelable.Creator<ResponseStatus> CREATOR = new C16769a();
    private T data;
    private String msg;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.ResponseStatus$a */
    public class C16769a implements Parcelable.Creator<ResponseStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseStatus createFromParcel(Parcel in2) {
            return new ResponseStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseStatus[] newArray(int size) {
            return new ResponseStatus[size];
        }
    }

    public ResponseStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResponseStatus(Parcel in2) {
        this.msg = in2.readString();
        this.status = in2.readByte() != 0;
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.msg);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }
}
