package com.chaoxing.mobile.intelligentclassroomfeitu.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ConnectCodeInfo implements Parcelable {
    public static final Parcelable.Creator<ConnectCodeInfo> CREATOR = new C16224a();
    private String data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.bean.ConnectCodeInfo$a */
    public class C16224a implements Parcelable.Creator<ConnectCodeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectCodeInfo createFromParcel(Parcel in2) {
            return new ConnectCodeInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConnectCodeInfo[] newArray(int size) {
            return new ConnectCodeInfo[size];
        }
    }

    public ConnectCodeInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConnectCodeInfo(Parcel in2) {
        this.data = in2.readString();
        this.msg = in2.readString();
        this.result = in2.readInt();
    }

    public String getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.data);
        dest.writeString(this.msg);
        dest.writeInt(this.result);
    }
}
