package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCreateShareResponse extends CloudBaseResponse {
    public static final Parcelable.Creator<CloudCreateShareResponse> CREATOR = new C10310a();
    private FolderShare data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudCreateShareResponse$a */
    public class C10310a implements Parcelable.Creator<CloudCreateShareResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudCreateShareResponse createFromParcel(Parcel source) {
            return new CloudCreateShareResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudCreateShareResponse[] newArray(int size) {
            return new CloudCreateShareResponse[size];
        }
    }

    public CloudCreateShareResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudCreateShareResponse(Parcel in2) {
        super(in2);
        this.data = (FolderShare) in2.readParcelable(FolderShare.class.getClassLoader());
    }

    public FolderShare getData() {
        return this.data;
    }

    public void setData(FolderShare data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeParcelable(this.data, flags);
    }
}
