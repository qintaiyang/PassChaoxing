package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudListResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudListResponse> CREATOR = new C10315a();
    private String curDir;
    private List<CloudDiskFile1> data;
    private int newCode;
    private int shareCount;
    private FolderShare shareInfo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudListResponse$a */
    public class C10315a implements Parcelable.Creator<CloudListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudListResponse createFromParcel(Parcel source) {
            return new CloudListResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudListResponse[] newArray(int size) {
            return new CloudListResponse[size];
        }
    }

    public CloudListResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudListResponse(Parcel in2) {
        super(in2);
        this.curDir = in2.readString();
        this.shareCount = in2.readInt();
        this.data = in2.createTypedArrayList(CloudDiskFile1.CREATOR);
        this.shareInfo = (FolderShare) in2.readParcelable(FolderShare.class.getClassLoader());
        this.newCode = in2.readInt();
    }

    public String getCurDir() {
        return this.curDir;
    }

    public List<CloudDiskFile1> getData() {
        return this.data;
    }

    public int getNewCode() {
        return this.newCode;
    }

    public int getShareCount() {
        return this.shareCount;
    }

    public FolderShare getShareInfo() {
        return this.shareInfo;
    }

    public void setCurDir(String curDir) {
        this.curDir = curDir;
    }

    public void setData(List<CloudDiskFile1> data) {
        this.data = data;
    }

    public void setNewCode(int newCode) {
        this.newCode = newCode;
    }

    public void setShareCount(int shareCount) {
        this.shareCount = shareCount;
    }

    public void setShareInfo(FolderShare shareInfo) {
        this.shareInfo = shareInfo;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeString(this.curDir);
        dest.writeInt(this.shareCount);
        dest.writeTypedList(this.data);
        dest.writeParcelable(this.shareInfo, flags);
        dest.writeInt(this.newCode);
    }
}
