package com.chaoxing.mobile.courseschedule.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"puid", "week"}, tableName = "week_info")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class WeekInfo implements Parcelable {
    public static final Parcelable.Creator<WeekInfo> CREATOR = new C12013a();
    private String lesson;

    @NonNull
    private String puid;

    @NonNull
    private String week;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.bean.WeekInfo$a */
    public class C12013a implements Parcelable.Creator<WeekInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeekInfo createFromParcel(Parcel source) {
            return new WeekInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WeekInfo[] newArray(int size) {
            return new WeekInfo[size];
        }
    }

    public WeekInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WeekInfo(Parcel in2) {
        this.puid = in2.readString();
        this.week = in2.readString();
        this.lesson = in2.readString();
    }

    public String getLesson() {
        return this.lesson;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getWeek() {
        return this.week;
    }

    public void setLesson(String lesson) {
        this.lesson = lesson;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setWeek(String week) {
        this.week = week;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.week);
        dest.writeString(this.lesson);
    }
}
