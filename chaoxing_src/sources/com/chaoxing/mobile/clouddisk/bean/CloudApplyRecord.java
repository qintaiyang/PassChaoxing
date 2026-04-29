package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudApplyRecord implements Parcelable {
    public static final Parcelable.Creator<CloudApplyRecord> CREATOR = new C10302a();
    private String applyTime;
    private String auditDetailUrl;
    private String auditRecordIdEnc;
    private int auditStatus;
    private String auditTime;
    public int auditType;
    private String category;
    public ArrayList<CloudApplyRecord> childList = new ArrayList<>();
    private String downloadUrl;
    private CloudDiskFile1 fileInfo;
    private boolean isExpanded;
    public int layer;
    public String layerName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudApplyRecord$a */
    public class C10302a implements Parcelable.Creator<CloudApplyRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudApplyRecord createFromParcel(Parcel in2) {
            return new CloudApplyRecord(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudApplyRecord[] newArray(int size) {
            return new CloudApplyRecord[size];
        }
    }

    public CloudApplyRecord(int layer, String layerName, boolean isExpanded) {
        this.layer = layer;
        this.layerName = layerName;
        this.isExpanded = isExpanded;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getApplyTime() {
        return this.applyTime;
    }

    public String getAuditDetailUrl() {
        return this.auditDetailUrl;
    }

    public String getAuditRecordIdEnc() {
        return this.auditRecordIdEnc;
    }

    public int getAuditStatus() {
        return this.auditStatus;
    }

    public String getAuditTime() {
        return this.auditTime;
    }

    public int getAuditType() {
        return this.auditType;
    }

    public String getCategory() {
        return this.category;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public CloudDiskFile1 getFileInfo() {
        return this.fileInfo;
    }

    public int getLayer() {
        return this.layer;
    }

    public String getLayerName() {
        return this.layerName;
    }

    public boolean isExpanded() {
        return this.isExpanded;
    }

    public void setApplyTime(String applyTime) {
        this.applyTime = applyTime;
    }

    public void setAuditDetailUrl(String auditDetailUrl) {
        this.auditDetailUrl = auditDetailUrl;
    }

    public void setAuditRecordIdEnc(String auditRecordIdEnc) {
        this.auditRecordIdEnc = auditRecordIdEnc;
    }

    public void setAuditStatus(int auditStatus) {
        this.auditStatus = auditStatus;
    }

    public void setAuditTime(String auditTime) {
        this.auditTime = auditTime;
    }

    public void setAuditType(int auditType) {
        this.auditType = auditType;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setExpanded(boolean expanded) {
        this.isExpanded = expanded;
    }

    public void setFileInfo(CloudDiskFile1 fileInfo) {
        this.fileInfo = fileInfo;
    }

    public void setLayer(int layer) {
        this.layer = layer;
    }

    public void setLayerName(String layerName) {
        this.layerName = layerName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.applyTime);
        dest.writeString(this.auditDetailUrl);
        dest.writeString(this.auditRecordIdEnc);
        dest.writeInt(this.auditStatus);
        dest.writeString(this.auditTime);
        dest.writeString(this.category);
        dest.writeString(this.downloadUrl);
        dest.writeParcelable(this.fileInfo, flags);
    }

    public CloudApplyRecord(Parcel in2) {
        this.applyTime = in2.readString();
        this.auditDetailUrl = in2.readString();
        this.auditRecordIdEnc = in2.readString();
        this.auditStatus = in2.readInt();
        this.auditTime = in2.readString();
        this.category = in2.readString();
        this.downloadUrl = in2.readString();
        this.fileInfo = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
    }
}
