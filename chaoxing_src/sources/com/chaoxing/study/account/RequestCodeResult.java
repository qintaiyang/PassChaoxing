package com.chaoxing.study.account;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RequestCodeResult implements Parcelable {
    public static final Parcelable.Creator<RequestCodeResult> CREATOR = new C24053a();
    private String mes;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.RequestCodeResult$a */
    public class C24053a implements Parcelable.Creator<RequestCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RequestCodeResult createFromParcel(Parcel parcel) {
            return new RequestCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RequestCodeResult[] newArray(int i11) {
            return new RequestCodeResult[i11];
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

    public void setMes(String str) {
        this.mes = str;
    }

    public void setStatus(boolean z11) {
        this.status = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mes);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
    }

    public RequestCodeResult(Parcel parcel) {
        boolean z11;
        this.mes = parcel.readString();
        if (parcel.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.status = z11;
    }
}
