package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountInfoMerge implements Parcelable {
    public static final Parcelable.Creator<AccountInfoMerge> CREATOR = new C24079a();
    private String boundUrl;

    /* renamed from: id */
    private int f90665id;
    private String jsonString;
    private String loginUrl;
    private String tipPwd;
    private String tipTitle;
    private String tipUname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.AccountInfoMerge$a */
    public class C24079a implements Parcelable.Creator<AccountInfoMerge> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AccountInfoMerge createFromParcel(Parcel parcel) {
            return new AccountInfoMerge(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AccountInfoMerge[] newArray(int i11) {
            return new AccountInfoMerge[i11];
        }
    }

    public AccountInfoMerge() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AccountInfoMerge(Parcel parcel) {
        this.f90665id = parcel.readInt();
        this.boundUrl = parcel.readString();
        this.loginUrl = parcel.readString();
        this.tipTitle = parcel.readString();
        this.tipUname = parcel.readString();
        this.tipPwd = parcel.readString();
        this.jsonString = parcel.readString();
    }

    public String getBoundUrl() {
        return this.boundUrl;
    }

    public int getId() {
        return this.f90665id;
    }

    public String getJsonString() {
        return this.jsonString;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getTipPwd() {
        return this.tipPwd;
    }

    public String getTipTitle() {
        return this.tipTitle;
    }

    public String getTipUname() {
        return this.tipUname;
    }

    public void setBoundUrl(String str) {
        this.boundUrl = str;
    }

    public void setId(int i11) {
        this.f90665id = i11;
    }

    public void setJsonString(String str) {
        this.jsonString = str;
    }

    public void setLoginUrl(String str) {
        this.loginUrl = str;
    }

    public void setTipPwd(String str) {
        this.tipPwd = str;
    }

    public void setTipTitle(String str) {
        this.tipTitle = str;
    }

    public void setTipUname(String str) {
        this.tipUname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f90665id);
        parcel.writeString(this.boundUrl);
        parcel.writeString(this.loginUrl);
        parcel.writeString(this.tipTitle);
        parcel.writeString(this.tipUname);
        parcel.writeString(this.tipPwd);
        parcel.writeString(this.jsonString);
    }
}
