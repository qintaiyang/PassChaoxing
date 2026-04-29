package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupErrorData implements Parcelable {
    public static final Parcelable.Creator<GroupErrorData> CREATOR = new C13690a();
    private String errorMsg;
    private ErrorMsgBean msg;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.GroupErrorData$a */
    public class C13690a implements Parcelable.Creator<GroupErrorData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupErrorData createFromParcel(Parcel source) {
            return new GroupErrorData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupErrorData[] newArray(int size) {
            return new GroupErrorData[size];
        }
    }

    public GroupErrorData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupErrorData(Parcel in2) {
        this.result = in2.readInt();
        this.errorMsg = in2.readString();
        this.msg = (ErrorMsgBean) in2.readParcelable(ErrorMsgBean.class.getClassLoader());
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public ErrorMsgBean getMsg() {
        return this.msg;
    }

    public int getResult() {
        return this.result;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public void setMsg(ErrorMsgBean msg) {
        this.msg = msg;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeString(this.errorMsg);
        dest.writeParcelable(this.msg, flags);
    }
}
