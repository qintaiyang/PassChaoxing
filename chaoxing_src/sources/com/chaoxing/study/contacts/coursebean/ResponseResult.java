package com.chaoxing.study.contacts.coursebean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ResponseResult<T> implements Parcelable {
    public static final Parcelable.Creator<ResponseResult> CREATOR = new C24166a();
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_SUCCESS = 1;
    public static final String SUCCESS = "success";
    private T data;
    private String errorMsg;
    private String msg;
    private String rawData;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.coursebean.ResponseResult$a */
    public class C24166a implements Parcelable.Creator<ResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseResult createFromParcel(Parcel in2) {
            return new ResponseResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseResult[] newArray(int size) {
            return new ResponseResult[size];
        }
    }

    public ResponseResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResponseResult(Parcel in2) {
        this.rawData = in2.readString();
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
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

    public void setData(T data) {
        this.data = data;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setRawData(String rawData) {
        this.rawData = rawData;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.rawData);
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
    }
}
