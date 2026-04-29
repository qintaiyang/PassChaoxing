package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchRemindData implements Parcelable {
    public static final Parcelable.Creator<PunchReminderInfo> CREATOR = new C19847a();
    private List<PunchReminderInfo> noticeConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.PunchRemindData$a */
    public class C19847a implements Parcelable.Creator<PunchReminderInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchReminderInfo createFromParcel(Parcel in2) {
            return new PunchReminderInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchReminderInfo[] newArray(int size) {
            return new PunchReminderInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<PunchReminderInfo> getNoticeConfig() {
        return this.noticeConfig;
    }

    public void setNoticeConfig(List<PunchReminderInfo> noticeConfig) {
        this.noticeConfig = noticeConfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.noticeConfig);
    }

    public PunchRemindData(Parcel in2) {
        this.noticeConfig = in2.createTypedArrayList(PunchReminderInfo.CREATOR);
    }
}
