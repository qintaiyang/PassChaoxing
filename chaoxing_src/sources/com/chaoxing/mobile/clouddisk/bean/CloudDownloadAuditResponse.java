package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDownloadAuditResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudDownloadAuditResponse> CREATOR = new C10313a();
    private boolean audit;
    private long newCode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudDownloadAuditResponse$a */
    public class C10313a implements Parcelable.Creator<CloudDownloadAuditResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudDownloadAuditResponse createFromParcel(Parcel in2) {
            return new CloudDownloadAuditResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudDownloadAuditResponse[] newArray(int size) {
            return new CloudDownloadAuditResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getNewCode() {
        return this.newCode;
    }

    public boolean isAudit() {
        return this.audit;
    }

    public void setAudit(boolean audit) {
        this.audit = audit;
    }

    public void setNewCode(long newCode) {
        this.newCode = newCode;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.newCode);
        parcel.writeByte(this.audit ? (byte) 1 : (byte) 0);
    }

    public CloudDownloadAuditResponse(Parcel in2) {
        boolean z11;
        this.newCode = in2.readLong();
        if (in2.readByte() != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.audit = z11;
    }
}
