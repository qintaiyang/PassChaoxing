package com.chaoxing.mobile.clouddisk.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SharePersonListResponse extends CloudBaseResponse implements Parcelable {
    public static final Parcelable.Creator<SharePersonListResponse> CREATOR = new C10342a();
    private List<SharePerson> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.bean.SharePersonListResponse$a */
    public class C10342a implements Parcelable.Creator<SharePersonListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharePersonListResponse createFromParcel(Parcel source) {
            return new SharePersonListResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SharePersonListResponse[] newArray(int size) {
            return new SharePersonListResponse[size];
        }
    }

    public SharePersonListResponse() {
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public SharePersonListResponse(Parcel in2) {
        super(in2);
        ArrayList arrayList = new ArrayList();
        this.data = arrayList;
        in2.readList(arrayList, SharePerson.class.getClassLoader());
    }

    public List<SharePerson> getData() {
        return this.data;
    }

    public void setData(List<SharePerson> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeList(this.data);
    }
}
