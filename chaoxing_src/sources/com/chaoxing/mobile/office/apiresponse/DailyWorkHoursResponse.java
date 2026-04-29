package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.DailyWorkHoursBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DailyWorkHoursResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<DailyWorkHoursResponse> CREATOR = new C19841a();
    private DailyWorkHoursBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.DailyWorkHoursResponse$a */
    public class C19841a implements Parcelable.Creator<DailyWorkHoursResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DailyWorkHoursResponse createFromParcel(Parcel in2) {
            return new DailyWorkHoursResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DailyWorkHoursResponse[] newArray(int size) {
            return new DailyWorkHoursResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DailyWorkHoursBean getData() {
        return this.data;
    }

    public void setData(DailyWorkHoursBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public DailyWorkHoursResponse(Parcel in2) {
        this.data = (DailyWorkHoursBean) in2.readParcelable(DailyWorkHoursBean.class.getClassLoader());
    }
}
