package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceRulesResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<AttendanceRulesResponse> CREATOR = new C19835a();
    private AttendanceRulesBean data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.AttendanceRulesResponse$a */
    public class C19835a implements Parcelable.Creator<AttendanceRulesResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttendanceRulesResponse createFromParcel(Parcel in2) {
            return new AttendanceRulesResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttendanceRulesResponse[] newArray(int size) {
            return new AttendanceRulesResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttendanceRulesBean getData() {
        return this.data;
    }

    public void setData(AttendanceRulesBean data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public AttendanceRulesResponse(Parcel in2) {
        this.data = (AttendanceRulesBean) in2.readParcelable(AttendanceRulesBean.class.getClassLoader());
    }
}
