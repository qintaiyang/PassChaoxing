package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ZhiBoStatus implements Parcelable {
    public static final Parcelable.Creator<ZhiBoStatus> CREATOR = new C11554a();
    private String appurl;
    private int code;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.ZhiBoStatus$a */
    public class C11554a implements Parcelable.Creator<ZhiBoStatus> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ZhiBoStatus createFromParcel(Parcel in2) {
            return new ZhiBoStatus(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ZhiBoStatus[] newArray(int size) {
            return new ZhiBoStatus[size];
        }
    }

    public ZhiBoStatus() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ZhiBoStatus(Parcel in2) {
        this.appurl = in2.readString();
        this.code = in2.readInt();
    }

    public String getAppurl() {
        return this.appurl;
    }

    public int getCode() {
        return this.code;
    }

    public void setAppurl(String appurl) {
        this.appurl = appurl;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.appurl);
        dest.writeInt(this.code);
    }
}
