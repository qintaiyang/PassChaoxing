package com.chaoxing.mobile.courseschedule.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(tableName = "schedule_info")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ScheduleInfo implements Parcelable {
    public static final Parcelable.Creator<ScheduleInfo> CREATOR = new C12012a();
    private String currentWeek;
    private String curriculum;
    private String curriculumCode;
    private String lessonCode;

    @NonNull
    @PrimaryKey
    private String puid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.courseschedule.bean.ScheduleInfo$a */
    public class C12012a implements Parcelable.Creator<ScheduleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduleInfo createFromParcel(Parcel source) {
            return new ScheduleInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ScheduleInfo[] newArray(int size) {
            return new ScheduleInfo[size];
        }
    }

    public ScheduleInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ScheduleInfo(Parcel in2) {
        this.puid = in2.readString();
        this.curriculum = in2.readString();
        this.curriculumCode = in2.readString();
        this.lessonCode = in2.readString();
        this.currentWeek = in2.readString();
    }

    public String getCurrentWeek() {
        return this.currentWeek;
    }

    public String getCurriculum() {
        return this.curriculum;
    }

    public String getCurriculumCode() {
        return this.curriculumCode;
    }

    public String getLessonCode() {
        return this.lessonCode;
    }

    public String getPuid() {
        return this.puid;
    }

    public void setCurrentWeek(String currentWeek) {
        this.currentWeek = currentWeek;
    }

    public void setCurriculum(String curriculum) {
        this.curriculum = curriculum;
    }

    public void setCurriculumCode(String curriculumCode) {
        this.curriculumCode = curriculumCode;
    }

    public void setLessonCode(String lessonCode) {
        this.lessonCode = lessonCode;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.puid);
        dest.writeString(this.curriculum);
        dest.writeString(this.curriculumCode);
        dest.writeString(this.lessonCode);
        dest.writeString(this.currentWeek);
    }
}
