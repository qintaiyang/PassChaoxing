package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.CountBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyCountResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<DailyCountResponse> CREATOR = new C19838a();
    private CountBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.DailyCountResponse$a */
    public class C19838a implements Parcelable.Creator<DailyCountResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyCountResponse createFromParcel(Parcel in2) {
            return new DailyCountResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyCountResponse[] newArray(int size) {
            return new DailyCountResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CountBean getData() {
        if (this.data == null) {
            this.data = new CountBean();
        }
        return this.data;
    }

    public void setData(CountBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public DailyCountResponse(Parcel in2) {
        this.data = (CountBean) in2.readParcelable(CountBean.class.getClassLoader());
    }
}
