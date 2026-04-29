package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDetailsResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudDetailsResponse> CREATOR = new C10311a();
    private CloudDiskFile1 data;
    private String objectIdPreviewUrl;
    private int previewMode;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse$a */
    public class C10311a implements Parcelable.Creator<CloudDetailsResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse createFromParcel(Parcel in2) {
            return new CloudDetailsResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse[] newArray(int size) {
            return new CloudDetailsResponse[size];
        }
    }

    public CloudDetailsResponse() {
        this.previewMode = -1;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudDiskFile1 getData() {
        return this.data;
    }

    public String getObjectIdPreviewUrl() {
        return this.objectIdPreviewUrl;
    }

    public int getPreviewMode() {
        return this.previewMode;
    }

    public String getUrl() {
        return this.url;
    }

    public void setData(CloudDiskFile1 data) {
        this.data = data;
    }

    public void setObjectIdPreviewUrl(String objectIdPreviewUrl) {
        this.objectIdPreviewUrl = objectIdPreviewUrl;
    }

    public void setPreviewMode(int previewMode) {
        this.previewMode = previewMode;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
        dest.writeString(this.url);
        dest.writeString(this.objectIdPreviewUrl);
        dest.writeInt(this.previewMode);
    }

    public CloudDetailsResponse(Parcel in2) {
        this.previewMode = -1;
        this.data = (CloudDiskFile1) in2.readParcelable(CloudDiskFile1.class.getClassLoader());
        this.url = in2.readString();
        this.objectIdPreviewUrl = in2.readString();
        this.previewMode = in2.readInt();
    }
}
