package com.chaoxing.mobile.study.home.invitecode;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeResult implements Parcelable {
    public static final Parcelable.Creator<InviteCodeResult> CREATOR = new C22157a();
    private InviteCodeResultData data;
    private int errorCode;
    private String errorMsg;
    private String msg;
    private int result;
    private String sysid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeResult$a */
    public class C22157a implements Parcelable.Creator<InviteCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InviteCodeResult createFromParcel(Parcel in2) {
            return new InviteCodeResult(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InviteCodeResult[] newArray(int size) {
            return new InviteCodeResult[size];
        }
    }

    public InviteCodeResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public InviteCodeResult(Parcel in2) {
        this.result = in2.readInt();
        this.msg = in2.readString();
        this.errorCode = in2.readInt();
        this.errorMsg = in2.readString();
        this.data = (InviteCodeResultData) in2.readParcelable(InviteCodeResultData.class.getClassLoader());
        this.sysid = in2.readString();
    }

    public InviteCodeResultData getData() {
        return this.data;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public String getSysid() {
        return this.sysid;
    }

    public void setData(InviteCodeResultData data) {
        this.data = data;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setSysid(String sysid) {
        this.sysid = sysid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.msg);
        dest.writeInt(this.errorCode);
        dest.writeString(this.errorMsg);
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.sysid);
    }
}
