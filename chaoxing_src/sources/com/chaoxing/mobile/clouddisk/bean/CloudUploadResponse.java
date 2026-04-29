package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudUploadResponse extends CloudBaseResponse {
    public static final Parcelable.Creator<CloudUploadResponse> CREATOR = new C10321a();
    private CloudDiskFile1 data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse$a */
    public class C10321a implements Parcelable.Creator<CloudUploadResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse createFromParcel(Parcel source) {
            return new CloudUploadResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudUploadResponse[] newArray(int size) {
            return new CloudUploadResponse[size];
        }
    }

    public CloudUploadResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudUploadResponse(Parcel in2) {
        super(in2);
        this.data = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
    }

    public CloudDiskFile1 getData() {
        return this.data;
    }

    public void setData(CloudDiskFile1 data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.data, flags);
    }
}
