package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudCommonListResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<CloudCommonListResponse> CREATOR = new C10305a();
    private List<CloudDiskFile1> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.CloudCommonListResponse$a */
    public class C10305a implements Parcelable.Creator<CloudCommonListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CloudCommonListResponse createFromParcel(Parcel in2) {
            return new CloudCommonListResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CloudCommonListResponse[] newArray(int size) {
            return new CloudCommonListResponse[size];
        }
    }

    public CloudCommonListResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudCommonListResponse(Parcel in2) {
        this.data = in2.createTypedArrayList(CloudDiskFile1.CREATOR);
    }

    public List<CloudDiskFile1> getData() {
        return this.data;
    }

    public void setData(List<CloudDiskFile1> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
    }
}
