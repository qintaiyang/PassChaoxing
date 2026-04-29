package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.RemindInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiReminder implements Parcelable {
    public static final Parcelable.Creator<WiFiReminder> CREATOR = new C19852a();
    private List<RemindInfo> remindInfoList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.WiFiReminder$a */
    public class C19852a implements Parcelable.Creator<WiFiReminder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WiFiReminder createFromParcel(Parcel in2) {
            return new WiFiReminder(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiReminder[] newArray(int size) {
            return new WiFiReminder[size];
        }
    }

    public WiFiReminder() {
        this.remindInfoList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<RemindInfo> getRemindInfoList() {
        return this.remindInfoList;
    }

    public void setRemindInfoList(List<RemindInfo> remindInfoList) {
        this.remindInfoList = remindInfoList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.remindInfoList);
    }

    public WiFiReminder(Parcel in2) {
        this.remindInfoList = new ArrayList();
        this.remindInfoList = in2.createTypedArrayList(RemindInfo.CREATOR);
    }
}
