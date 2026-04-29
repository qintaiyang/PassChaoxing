package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.WiFiListBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiListBeanResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<WiFiListBeanResponse> CREATOR = new C19851a();
    private WiFiListBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.WiFiListBeanResponse$a */
    public class C19851a implements Parcelable.Creator<WiFiListBeanResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WiFiListBeanResponse createFromParcel(Parcel in2) {
            return new WiFiListBeanResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiListBeanResponse[] newArray(int size) {
            return new WiFiListBeanResponse[size];
        }
    }

    public WiFiListBeanResponse() {
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WiFiListBeanResponse(Parcel in2) {
        this.data = (WiFiListBean) in2.readParcelable(WiFiListBean.class.getClassLoader());
    }

    public WiFiListBean getData() {
        if (this.data == null) {
            this.data = new WiFiListBean();
        }
        return this.data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public boolean isSuccess() {
        return this.success;
    }

    public void setData(WiFiListBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public void setSuccess(boolean success) {
        this.success = success;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }
}
