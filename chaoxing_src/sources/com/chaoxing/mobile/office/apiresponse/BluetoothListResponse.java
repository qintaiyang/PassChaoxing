package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.BluetoothListBean;
import com.chaoxing.mobile.office.utils.C20086d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BluetoothListResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<BluetoothListResponse> CREATOR = new C19836a();
    private BluetoothListBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.BluetoothListResponse$a */
    public class C19836a implements Parcelable.Creator<BluetoothListResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothListResponse createFromParcel(Parcel in2) {
            return new BluetoothListResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothListResponse[] newArray(int size) {
            return new BluetoothListResponse[size];
        }
    }

    public BluetoothListResponse() {
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothListResponse(Parcel in2) {
        this.data = (BluetoothListBean) in2.readParcelable(BluetoothListBean.class.getClassLoader());
    }

    public BluetoothListBean getData() {
        if (C20086d1.m79258a(this.data)) {
            this.data = new BluetoothListBean();
        }
        return this.data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public boolean isSuccess() {
        return this.success;
    }

    public void setData(BluetoothListBean data) {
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
