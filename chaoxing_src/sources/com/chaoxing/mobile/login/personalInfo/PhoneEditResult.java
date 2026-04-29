package com.chaoxing.mobile.login.personalInfo;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PhoneEditResult implements Parcelable {
    public static final Parcelable.Creator<PhoneEditResult> CREATOR = new C16819a();
    private String changeUrl;
    private String errorMsg;
    private String loginUrl;
    private String mergeUrl;
    private int result;
    private int type;
    private int uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.PhoneEditResult$a */
    public class C16819a implements Parcelable.Creator<PhoneEditResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PhoneEditResult createFromParcel(Parcel in2) {
            return new PhoneEditResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PhoneEditResult[] newArray(int size) {
            return new PhoneEditResult[size];
        }
    }

    public PhoneEditResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PhoneEditResult(Parcel in2) {
        this.result = in2.readInt();
        this.uid = in2.readInt();
        this.type = in2.readInt();
        this.changeUrl = in2.readString();
        this.loginUrl = in2.readString();
        this.mergeUrl = in2.readString();
        this.errorMsg = in2.readString();
    }

    public String getChangeUrl() {
        return this.changeUrl;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getLoginUrl() {
        return this.loginUrl;
    }

    public String getMergeUrl() {
        return this.mergeUrl;
    }

    public int getResult() {
        return this.result;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public void setChangeUrl(String changeUrl) {
        this.changeUrl = changeUrl;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setLoginUrl(String loginUrl) {
        this.loginUrl = loginUrl;
    }

    public void setMergeUrl(String mergeUrl) {
        this.mergeUrl = mergeUrl;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeInt(this.uid);
        dest.writeInt(this.type);
        dest.writeString(this.changeUrl);
        dest.writeString(this.loginUrl);
        dest.writeString(this.mergeUrl);
        dest.writeString(this.errorMsg);
    }
}
