package com.chaoxing.study.contacts.coursebean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CourseBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CourseBaseResponse> CREATOR = new C24165a();
    public static final int STATUS_ERROR = 0;
    public static final int STATUS_SUCCESS = 1;
    private int code;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.coursebean.CourseBaseResponse$a */
    public class C24165a implements Parcelable.Creator<CourseBaseResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse createFromParcel(Parcel in2) {
            return new CourseBaseResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse[] newArray(int size) {
            return new CourseBaseResponse[size];
        }
    }

    public CourseBaseResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseBaseResponse(Parcel in2) {
        this.msg = in2.readString();
        this.code = in2.readInt();
        this.result = in2.readInt();
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.msg);
        dest.writeInt(this.code);
        dest.writeInt(this.result);
    }
}
