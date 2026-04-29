package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.PunchRecordListBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchRecordResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<PunchRecordResponse> CREATOR = new C19846a();
    private PunchRecordListBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.PunchRecordResponse$a */
    public class C19846a implements Parcelable.Creator<PunchRecordResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchRecordResponse createFromParcel(Parcel in2) {
            return new PunchRecordResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchRecordResponse[] newArray(int size) {
            return new PunchRecordResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PunchRecordListBean getData() {
        if (this.data == null) {
            this.data = new PunchRecordListBean();
        }
        return this.data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public boolean isSuccess() {
        return this.success;
    }

    public void setData(PunchRecordListBean data) {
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

    public PunchRecordResponse(Parcel in2) {
        this.data = (PunchRecordListBean) in2.readParcelable(PunchRecordListBean.class.getClassLoader());
    }
}
