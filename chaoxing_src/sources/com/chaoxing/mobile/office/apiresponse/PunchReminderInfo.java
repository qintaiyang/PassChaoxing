package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchReminderInfo implements Parcelable {
    public static final Parcelable.Creator<PunchReminderInfo> CREATOR = new C19848a();
    private String noticeCycleConfig;
    private String noticeName;
    private String noticeTime;
    private int openStatus;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.PunchReminderInfo$a */
    public class C19848a implements Parcelable.Creator<PunchReminderInfo> {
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

    public PunchReminderInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            PunchReminderInfo punchReminderInfo = (PunchReminderInfo) o11;
            if (this.openStatus == punchReminderInfo.openStatus && Objects.equals(this.noticeTime, punchReminderInfo.noticeTime) && Objects.equals(this.noticeName, punchReminderInfo.noticeName) && Objects.equals(this.noticeCycleConfig, punchReminderInfo.noticeCycleConfig)) {
                return true;
            }
        }
        return false;
    }

    public PunchReminderInfo(Parcel in2) {
        this.openStatus = in2.readInt();
        this.noticeTime = in2.readString();
        this.noticeName = in2.readString();
        this.noticeCycleConfig = in2.readString();
    }

    public String getNoticeCycleConfig() {
        return this.noticeCycleConfig;
    }

    public String getNoticeName() {
        return this.noticeName;
    }

    public String getNoticeTime() {
        return this.noticeTime;
    }

    public int getOpenStatus() {
        return this.openStatus;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.openStatus), this.noticeTime, this.noticeName, this.noticeCycleConfig);
    }

    public void setNoticeCycleConfig(String noticeCycleConfig) {
        this.noticeCycleConfig = noticeCycleConfig;
    }

    public void setNoticeName(String noticeName) {
        this.noticeName = noticeName;
    }

    public void setNoticeTime(String noticeTime) {
        this.noticeTime = noticeTime;
    }

    public void setOpenStatus(int openStatus) {
        this.openStatus = openStatus;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.openStatus);
        dest.writeString(this.noticeTime);
        dest.writeString(this.noticeName);
        dest.writeString(this.noticeCycleConfig);
    }
}
