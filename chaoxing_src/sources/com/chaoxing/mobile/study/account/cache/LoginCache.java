package com.chaoxing.mobile.study.account.cache;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LoginCache implements Parcelable {
    public static final Parcelable.Creator<LoginCache> CREATOR = new C22084a();
    private long createTime;
    private String encryptPwd;
    private String mobile;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.LoginCache$a */
    public class C22084a implements Parcelable.Creator<LoginCache> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LoginCache createFromParcel(Parcel in2) {
            return new LoginCache(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LoginCache[] newArray(int size) {
            return new LoginCache[size];
        }
    }

    public LoginCache() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LoginCache(Parcel in2) {
        this.mobile = in2.readString();
        this.encryptPwd = in2.readString();
        this.createTime = in2.readLong();
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getEncryptPwd() {
        return this.encryptPwd;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setEncryptPwd(String encryptPwd) {
        this.encryptPwd = encryptPwd;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mobile);
        dest.writeString(this.encryptPwd);
        dest.writeLong(this.createTime);
    }
}
