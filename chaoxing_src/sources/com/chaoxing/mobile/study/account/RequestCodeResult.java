package com.chaoxing.mobile.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RequestCodeResult implements Parcelable {
    public static final Parcelable.Creator<RequestCodeResult> CREATOR = new C22080a();
    private String mes;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.RequestCodeResult$a */
    public class C22080a implements Parcelable.Creator<RequestCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestCodeResult createFromParcel(Parcel in2) {
            return new RequestCodeResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RequestCodeResult[] newArray(int size) {
            return new RequestCodeResult[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getMes() {
        return this.mes;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mes);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }

    public RequestCodeResult(Parcel in2) {
        boolean z11;
        this.mes = in2.readString();
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.status = z11;
    }
}
