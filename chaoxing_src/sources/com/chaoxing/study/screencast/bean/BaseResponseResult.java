package com.chaoxing.study.screencast.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BaseResponseResult implements Parcelable {
    public static final Parcelable.Creator<BaseResponseResult> CREATOR = new C24746a();
    private String errorMsg;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.bean.BaseResponseResult$a */
    public class C24746a implements Parcelable.Creator<BaseResponseResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaseResponseResult createFromParcel(Parcel parcel) {
            return new BaseResponseResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaseResponseResult[] newArray(int i11) {
            return new BaseResponseResult[i11];
        }
    }

    public BaseResponseResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BaseResponseResult(Parcel parcel) {
        this.result = parcel.readInt();
        this.msg = parcel.readString();
        this.errorMsg = parcel.readString();
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeString(this.msg);
        parcel.writeString(this.errorMsg);
    }
}
