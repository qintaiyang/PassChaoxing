package com.chaoxing.study.screencast.controllerpanel.been;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResponseResult<T> implements Parcelable {
    public static final Parcelable.Creator<ResponseResult> CREATOR = new C24771a();
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_SUCCESS = 1;
    public static final String SUCCESS = "success";
    private T data;
    private String errorMsg;
    private String msg;
    private String rawData;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.been.ResponseResult$a */
    public class C24771a implements Parcelable.Creator<ResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseResult createFromParcel(Parcel parcel) {
            return new ResponseResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseResult[] newArray(int i11) {
            return new ResponseResult[i11];
        }
    }

    public ResponseResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResponseResult(Parcel parcel) {
        this.rawData = parcel.readString();
        this.result = parcel.readInt();
        this.msg = parcel.readString();
        this.errorMsg = parcel.readString();
    }

    public T getData() {
        return this.data;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getRawData() {
        return this.rawData;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(T t11) {
        this.data = t11;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setRawData(String str) {
        this.rawData = str;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.rawData);
        parcel.writeInt(this.result);
        parcel.writeString(this.msg);
        parcel.writeString(this.errorMsg);
    }
}
