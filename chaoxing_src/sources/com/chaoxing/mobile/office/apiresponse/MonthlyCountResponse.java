package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.MonthlyCountBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyCountResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<MonthlyCountResponse> CREATOR = new C19845a();
    private MonthlyCountBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.MonthlyCountResponse$a */
    public class C19845a implements Parcelable.Creator<MonthlyCountResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MonthlyCountResponse createFromParcel(Parcel in2) {
            return new MonthlyCountResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MonthlyCountResponse[] newArray(int size) {
            return new MonthlyCountResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MonthlyCountBean getData() {
        if (this.data == null) {
            this.data = new MonthlyCountBean();
        }
        return this.data;
    }

    public void setData(MonthlyCountBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public MonthlyCountResponse(Parcel in2) {
        this.data = (MonthlyCountBean) in2.readParcelable(MonthlyCountBean.class.getClassLoader());
    }
}
