package com.chaoxing.mobile.rklive.bean.response;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PwdVerification implements Parcelable {
    public static final Parcelable.Creator<PwdVerification> CREATOR = new C21700a();
    private int data;
    private String msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.bean.response.PwdVerification$a */
    public class C21700a implements Parcelable.Creator<PwdVerification> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PwdVerification createFromParcel(Parcel in2) {
            return new PwdVerification(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PwdVerification[] newArray(int size) {
            return new PwdVerification[size];
        }
    }

    public PwdVerification() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PwdVerification(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.data = in2.readInt();
    }

    public int getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public boolean needVerify() {
        return this.data == 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeInt(this.data);
    }
}
