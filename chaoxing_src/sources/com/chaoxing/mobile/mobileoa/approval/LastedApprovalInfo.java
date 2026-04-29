package com.chaoxing.mobile.mobileoa.approval;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LastedApprovalInfo implements Parcelable {
    public static final Parcelable.Creator<LastedApprovalInfo> CREATOR = new C17191a();
    public String applicantName;
    public String approveTitle;
    public String aprvStatusType;
    public int aprvStatusTypeId;
    public String aprvType;
    public long inserttime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.LastedApprovalInfo$a */
    public class C17191a implements Parcelable.Creator<LastedApprovalInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LastedApprovalInfo createFromParcel(Parcel source) {
            return new LastedApprovalInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LastedApprovalInfo[] newArray(int size) {
            return new LastedApprovalInfo[size];
        }
    }

    public LastedApprovalInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LastedApprovalInfo(Parcel in2) {
        this.applicantName = in2.readString();
        this.approveTitle = in2.readString();
        this.aprvStatusType = in2.readString();
        this.aprvStatusTypeId = in2.readInt();
        this.aprvType = in2.readString();
        this.inserttime = in2.readLong();
    }

    public String getApplicantName() {
        return this.applicantName;
    }

    public String getApproveTitle() {
        return this.approveTitle;
    }

    public String getAprvStatusType() {
        return this.aprvStatusType;
    }

    public int getAprvStatusTypeId() {
        return this.aprvStatusTypeId;
    }

    public String getAprvType() {
        return this.aprvType;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public void setApproveTitle(String approveTitle) {
        this.approveTitle = approveTitle;
    }

    public void setAprvStatusType(String aprvStatusType) {
        this.aprvStatusType = aprvStatusType;
    }

    public void setAprvStatusTypeId(int aprvStatusTypeId) {
        this.aprvStatusTypeId = aprvStatusTypeId;
    }

    public void setAprvType(String aprvType) {
        this.aprvType = aprvType;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.applicantName);
        dest.writeString(this.approveTitle);
        dest.writeString(this.aprvStatusType);
        dest.writeInt(this.aprvStatusTypeId);
        dest.writeString(this.aprvType);
        dest.writeLong(this.inserttime);
    }
}
