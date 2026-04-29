package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TimeTipGreeting implements Parcelable {
    public static final Parcelable.Creator<TimeTipGreeting> CREATOR = new C11552a();
    private String curAlertTip;
    private String curIconUrl;
    private long duration;
    private String nextAlertTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.TimeTipGreeting$a */
    public class C11552a implements Parcelable.Creator<TimeTipGreeting> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeTipGreeting createFromParcel(Parcel in2) {
            return new TimeTipGreeting(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeTipGreeting[] newArray(int size) {
            return new TimeTipGreeting[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCurAlertTip() {
        return this.curAlertTip;
    }

    public String getCurIconUrl() {
        return this.curIconUrl;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getNextAlertTime() {
        return this.nextAlertTime;
    }

    public void setCurAlertTip(String curAlertTip) {
        this.curAlertTip = curAlertTip;
    }

    public void setCurIconUrl(String curIconUrl) {
        this.curIconUrl = curIconUrl;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setNextAlertTime(String nextAlertTime) {
        this.nextAlertTime = nextAlertTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.curAlertTip);
        dest.writeString(this.nextAlertTime);
        dest.writeString(this.curIconUrl);
        dest.writeLong(this.duration);
    }

    public TimeTipGreeting(Parcel in2) {
        this.curAlertTip = in2.readString();
        this.nextAlertTime = in2.readString();
        this.curIconUrl = in2.readString();
        this.duration = in2.readLong();
    }
}
