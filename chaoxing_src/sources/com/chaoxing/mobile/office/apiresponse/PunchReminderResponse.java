package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchReminderResponse extends WiFiBaseResponse {
    private PunchRemindData data;

    public PunchRemindData getData() {
        return this.data;
    }

    public void setData(PunchRemindData data) {
        this.data = data;
    }

    @Override // com.chaoxing.mobile.office.apiresponse.WiFiBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.data, flags);
    }

    public PunchReminderResponse(Parcel in2) {
        this.data = (PunchRemindData) in2.readParcelable(PunchRemindData.class.getClassLoader());
    }
}
