package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountInfo implements Parcelable {
    public static final Parcelable.Creator<AccountInfo> CREATOR = new C24078a();
    private CxFanya cx_fanya;
    private CxOpac cx_opac;
    private ImAccount imAccount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.AccountInfo$a */
    public class C24078a implements Parcelable.Creator<AccountInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountInfo createFromParcel(Parcel parcel) {
            return new AccountInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccountInfo[] newArray(int i11) {
            return new AccountInfo[i11];
        }
    }

    public AccountInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AccountInfo(Parcel parcel) {
        this.cx_opac = (CxOpac) parcel.readParcelable(CxOpac.class.getClassLoader());
        this.imAccount = (ImAccount) parcel.readParcelable(ImAccount.class.getClassLoader());
        this.cx_fanya = (CxFanya) parcel.readParcelable(CxFanya.class.getClassLoader());
    }

    public CxFanya getCx_fanya() {
        return this.cx_fanya;
    }

    public CxOpac getCx_opac() {
        return this.cx_opac;
    }

    public ImAccount getImAccount() {
        return this.imAccount;
    }

    public void setCx_fanya(CxFanya cxFanya) {
        this.cx_fanya = cxFanya;
    }

    public void setCx_opac(CxOpac cxOpac) {
        this.cx_opac = cxOpac;
    }

    public void setImAccount(ImAccount imAccount) {
        this.imAccount = imAccount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.cx_opac, i11);
        parcel.writeParcelable(this.imAccount, i11);
        parcel.writeParcelable(this.cx_fanya, i11);
    }
}
