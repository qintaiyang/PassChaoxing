package com.chaoxing.mobile.mobileoa.approval;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ApprovalInfo implements Parcelable {
    public static final Parcelable.Creator<ApprovalInfo> CREATOR = new C17189a();
    private String applicantName;
    private String applicantUserId;
    private String approveTitle;
    private int aprvId;
    private String aprvStatusType;
    private int aprvStatusTypeId;
    private String aprvSummary;
    private String aprvType;
    private int aprvTypeId;
    private String aprvUserId;
    private String aprvUserName;
    private String currentUserId;
    private String linkUrl;
    private boolean readStatus;
    private int sendStatus;
    private String taskFlag;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.approval.ApprovalInfo$a */
    public class C17189a implements Parcelable.Creator<ApprovalInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ApprovalInfo createFromParcel(Parcel source) {
            return new ApprovalInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApprovalInfo[] newArray(int size) {
            return new ApprovalInfo[size];
        }
    }

    public ApprovalInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ApprovalInfo(Parcel in2) {
        this.aprvId = in2.readInt();
        this.aprvTypeId = in2.readInt();
        this.aprvType = in2.readString();
        this.applicantUserId = in2.readString();
        this.applicantName = in2.readString();
        this.aprvUserId = in2.readString();
        this.aprvUserName = in2.readString();
        this.sendStatus = in2.readInt();
        this.readStatus = in2.readByte() != 0;
        this.updatetime = in2.readLong();
        this.aprvStatusTypeId = in2.readInt();
        this.aprvStatusType = in2.readString();
        this.aprvSummary = in2.readString();
        this.taskFlag = in2.readString();
        this.currentUserId = in2.readString();
        this.linkUrl = in2.readString();
        this.approveTitle = in2.readString();
    }

    public String getApplicantName() {
        return this.applicantName;
    }

    public String getApplicantUserId() {
        return this.applicantUserId;
    }

    public String getApproveTitle() {
        return this.approveTitle;
    }

    public int getAprvId() {
        return this.aprvId;
    }

    public String getAprvStatusType() {
        return this.aprvStatusType;
    }

    public int getAprvStatusTypeId() {
        return this.aprvStatusTypeId;
    }

    public String getAprvSummary() {
        return this.aprvSummary;
    }

    public String getAprvType() {
        return this.aprvType;
    }

    public int getAprvTypeId() {
        return this.aprvTypeId;
    }

    public String getAprvUserId() {
        return this.aprvUserId;
    }

    public String getAprvUserName() {
        return this.aprvUserName;
    }

    public String getCurrentUserId() {
        return this.currentUserId;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public int getSendStatus() {
        return this.sendStatus;
    }

    public String getTaskFlag() {
        return this.taskFlag;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public boolean isReadStatus() {
        return this.readStatus;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public void setApplicantUserId(String applicantUserId) {
        this.applicantUserId = applicantUserId;
    }

    public void setApproveTitle(String approveTitle) {
        this.approveTitle = approveTitle;
    }

    public void setAprvId(int aprvId) {
        this.aprvId = aprvId;
    }

    public void setAprvStatusType(String aprvStatusType) {
        this.aprvStatusType = aprvStatusType;
    }

    public void setAprvStatusTypeId(int aprvStatusTypeId) {
        this.aprvStatusTypeId = aprvStatusTypeId;
    }

    public void setAprvSummary(String aprvSummary) {
        this.aprvSummary = aprvSummary;
    }

    public void setAprvType(String aprvType) {
        this.aprvType = aprvType;
    }

    public void setAprvTypeId(int aprvTypeId) {
        this.aprvTypeId = aprvTypeId;
    }

    public void setAprvUserId(String aprvUserId) {
        this.aprvUserId = aprvUserId;
    }

    public void setAprvUserName(String aprvUserName) {
        this.aprvUserName = aprvUserName;
    }

    public void setCurrentUserId(String currentUserId) {
        this.currentUserId = currentUserId;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }

    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }

    public void setSendStatus(int sendStatus) {
        this.sendStatus = sendStatus;
    }

    public void setTaskFlag(String taskFlag) {
        this.taskFlag = taskFlag;
    }

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.aprvId);
        parcel.writeInt(this.aprvTypeId);
        parcel.writeString(this.aprvType);
        parcel.writeString(this.applicantUserId);
        parcel.writeString(this.applicantName);
        parcel.writeString(this.aprvUserId);
        parcel.writeString(this.aprvUserName);
        parcel.writeInt(this.sendStatus);
        parcel.writeByte(this.readStatus ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.updatetime);
        parcel.writeInt(this.aprvStatusTypeId);
        parcel.writeString(this.aprvStatusType);
        parcel.writeString(this.aprvSummary);
        parcel.writeString(this.taskFlag);
        parcel.writeString(this.currentUserId);
        parcel.writeString(this.linkUrl);
        parcel.writeString(this.approveTitle);
    }
}
