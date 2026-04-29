package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TDataReaderList implements Parcelable {
    public static final Parcelable.Creator<TDataReaderList> CREATOR = new C19058a();
    private ReaderList data;
    private int errorCode;
    private String errorMsg;
    private String jsonData;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.TDataReaderList$a */
    public class C19058a implements Parcelable.Creator<TDataReaderList> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TDataReaderList createFromParcel(Parcel source) {
            return new TDataReaderList(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TDataReaderList[] newArray(int size) {
            return new TDataReaderList[size];
        }
    }

    public TDataReaderList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TDataReaderList(Parcel in2) {
        this.data = (ReaderList) in2.readParcelable(ReaderList.class.getClassLoader());
        this.jsonData = in2.readString();
        this.msg = in2.readString();
        this.errorMsg = in2.readString();
        this.result = in2.readInt();
        this.errorCode = in2.readInt();
    }

    public ReaderList getData() {
        return this.data;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getJsonData() {
        return this.jsonData;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setData(ReaderList data) {
        this.data = data;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setJsonData(String jsonData) {
        this.jsonData = jsonData;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.jsonData);
        dest.writeString(this.msg);
        dest.writeString(this.errorMsg);
        dest.writeInt(this.result);
        dest.writeInt(this.errorCode);
    }
}
