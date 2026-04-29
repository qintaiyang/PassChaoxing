package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.PunchBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<PunchResponse> CREATOR = new C19849a();
    private PunchBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.PunchResponse$a */
    public class C19849a implements Parcelable.Creator<PunchResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchResponse createFromParcel(Parcel in2) {
            return new PunchResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchResponse[] newArray(int size) {
            return new PunchResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PunchBean getData() {
        return this.data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public String getMsg() {
        return this.msg;
    }

    public void setData(PunchBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse
    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public PunchResponse(Parcel in2) {
        this.data = (PunchBean) in2.readParcelable(PunchBean.class.getClassLoader());
    }
}
