package com.chaoxing.mobile.resource.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectResponse2<T> implements Parcelable {
    public static final Parcelable.Creator<SubjectResponse2> CREATOR = new C21090a();
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_SUCCESS = 1;
    public static final String SUCCESS = "success";
    private T data;
    private String msg;
    private int status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.bean.SubjectResponse2$a */
    public class C21090a implements Parcelable.Creator<SubjectResponse2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SubjectResponse2 createFromParcel(Parcel in2) {
            return new SubjectResponse2(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SubjectResponse2[] newArray(int size) {
            return new SubjectResponse2[size];
        }
    }

    public SubjectResponse2() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SubjectResponse2(Parcel in2) {
        this.status = in2.readInt();
        this.msg = in2.readString();
    }

    public T getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getStatus() {
        return this.status;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.status);
        dest.writeString(this.msg);
    }
}
