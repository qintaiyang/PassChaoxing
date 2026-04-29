package com.chaoxing.study.account;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.account.model.Account;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginResult implements Parcelable {
    public static final Parcelable.Creator<LoginResult> CREATOR = new C24047a();
    private int errorCode;
    private String errorMsg;
    private Account msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.LoginResult$a */
    public class C24047a implements Parcelable.Creator<LoginResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginResult createFromParcel(Parcel parcel) {
            return new LoginResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginResult[] newArray(int i11) {
            return new LoginResult[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public Account getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setMsg(Account account) {
        this.msg = account;
    }

    public void setResult(int i11) {
        this.result = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.msg, i11);
        parcel.writeInt(this.result);
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.errorMsg);
    }

    public LoginResult(Parcel parcel) {
        this.msg = (Account) parcel.readParcelable(Account.class.getClassLoader());
        this.result = parcel.readInt();
        this.errorCode = parcel.readInt();
        this.errorMsg = parcel.readString();
    }
}
