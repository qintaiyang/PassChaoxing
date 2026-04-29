package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudThirdDataResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudThirdDataResponse> CREATOR = new C10320a();
    private CloudDiskFile1 data;
    private int previewMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudThirdDataResponse$a */
    public class C10320a implements Parcelable.Creator<CloudThirdDataResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudThirdDataResponse createFromParcel(Parcel in2) {
            return new CloudThirdDataResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudThirdDataResponse[] newArray(int size) {
            return new CloudThirdDataResponse[size];
        }
    }

    public CloudThirdDataResponse(Parcel in2) {
        this.previewMode = -1;
        this.data = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.previewMode = in2.readInt();
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudDiskFile1 getData() {
        return this.data;
    }

    public int getPreviewMode() {
        return this.previewMode;
    }

    public void setData(CloudDiskFile1 data) {
        this.data = data;
    }

    public void setPreviewMode(int previewMode) {
        this.previewMode = previewMode;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
        dest.writeInt(this.previewMode);
    }

    public CloudThirdDataResponse() {
        this.previewMode = -1;
    }
}
