package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceGroupResponse extends WiFiBaseResponse {
    public static final Parcelable.Creator<AttendanceGroupResponse> CREATOR = new C19833a();
    private List<AttendanceRules> data;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.AttendanceGroupResponse$a */
    public class C19833a implements Parcelable.Creator<AttendanceGroupResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttendanceGroupResponse createFromParcel(Parcel in2) {
            return new AttendanceGroupResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttendanceGroupResponse[] newArray(int size) {
            return new AttendanceGroupResponse[size];
        }
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<AttendanceRules> getData() {
        return this.data;
    }

    public void setData(List<AttendanceRules> data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.data);
    }

    public AttendanceGroupResponse(Parcel in2) {
        this.data = in2.createTypedArrayList(AttendanceRules.CREATOR);
    }
}
