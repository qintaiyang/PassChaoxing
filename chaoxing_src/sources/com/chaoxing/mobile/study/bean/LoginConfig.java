package com.chaoxing.mobile.study.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginConfig implements Parcelable {
    public static final Parcelable.Creator<LoginConfig> CREATOR = new C22110a();
    private boolean allowSecVerify;
    private boolean allowVoice;
    private int secVerifyByLocalPhoneNum;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.bean.LoginConfig$a */
    public class C22110a implements Parcelable.Creator<LoginConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginConfig createFromParcel(Parcel in2) {
            return new LoginConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginConfig[] newArray(int size) {
            return new LoginConfig[size];
        }
    }

    public LoginConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LoginConfig(Parcel in2) {
        this.secVerifyByLocalPhoneNum = in2.readInt();
        this.allowSecVerify = in2.readByte() != 0;
        this.allowVoice = in2.readByte() != 0;
    }

    public int getSecVerifyByLocalPhoneNum() {
        return this.secVerifyByLocalPhoneNum;
    }

    public boolean isAllowSecVerify() {
        return this.allowSecVerify;
    }

    public boolean isAllowVoice() {
        return this.allowVoice;
    }

    public void setAllowSecVerify(boolean allowSecVerify) {
        this.allowSecVerify = allowSecVerify;
    }

    public void setAllowVoice(boolean allowVoice) {
        this.allowVoice = allowVoice;
    }

    public void setSecVerifyByLocalPhoneNum(int secVerifyByLocalPhoneNum) {
        this.secVerifyByLocalPhoneNum = secVerifyByLocalPhoneNum;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.secVerifyByLocalPhoneNum);
        parcel.writeByte(this.allowSecVerify ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowVoice ? (byte) 1 : (byte) 0);
    }
}
