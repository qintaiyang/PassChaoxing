package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.contacts.ContactPersonInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApproveFlow implements Parcelable {
    public static final Parcelable.Creator<ApproveFlow> CREATOR = new C19021a();
    private ContactPersonInfo approveUser;
    private long insertTime;
    private String puid;
    private String remark;
    private int status;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.ApproveFlow$a */
    public class C19021a implements Parcelable.Creator<ApproveFlow> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApproveFlow createFromParcel(Parcel source) {
            return new ApproveFlow(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApproveFlow[] newArray(int size) {
            return new ApproveFlow[size];
        }
    }

    public ApproveFlow() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApproveFlow(Parcel in2) {
        this.status = in2.readInt();
        this.insertTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.approveUser = (ContactPersonInfo) in2.readParcelable(ContactPersonInfo.class.getClassLoader());
        this.puid = in2.readString();
        this.remark = in2.readString();
    }

    public ContactPersonInfo getApproveUser() {
        return this.approveUser;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getRemark() {
        return this.remark;
    }

    public int getStatus() {
        return this.status;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setApproveUser(ContactPersonInfo approveUser) {
        this.approveUser = approveUser;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.status);
        dest.writeLong(this.insertTime);
        dest.writeLong(this.updateTime);
        dest.writeParcelable(this.approveUser, flags);
        dest.writeString(this.puid);
        dest.writeString(this.remark);
    }
}
