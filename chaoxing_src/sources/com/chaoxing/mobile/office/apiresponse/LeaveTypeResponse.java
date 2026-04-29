package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.LeavePageBean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class LeaveTypeResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<LeaveTypeResponse> CREATOR = new C19844a();
    private LeavePageBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.LeaveTypeResponse$a */
    public class C19844a implements Parcelable.Creator<LeaveTypeResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LeaveTypeResponse createFromParcel(Parcel in2) {
            return new LeaveTypeResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LeaveTypeResponse[] newArray(int size) {
            return new LeaveTypeResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LeavePageBean getData() {
        if (this.data == null) {
            this.data = new LeavePageBean();
        }
        return this.data;
    }

    public void setData(LeavePageBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public LeaveTypeResponse(Parcel in2) {
        this.data = (LeavePageBean) in2.readParcelable(LeavePageBean.class.getClassLoader());
    }
}
