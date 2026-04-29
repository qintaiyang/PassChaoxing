package com.chaoxing.mobile.course.persistence.p224db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {"aid", "puid"}, tableName = "course_task_red_count")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskRedCount implements Parcelable {
    public static final Parcelable.Creator<TaskRedCount> CREATOR = new C11567a();

    @NonNull
    private String aid;
    private String classId;
    private String courseId;

    @NonNull
    private String puid;
    private int read;
    private long startTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.db.TaskRedCount$a */
    public class C11567a implements Parcelable.Creator<TaskRedCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaskRedCount createFromParcel(Parcel source) {
            return new TaskRedCount(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TaskRedCount[] newArray(int size) {
            return new TaskRedCount[size];
        }
    }

    public TaskRedCount() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TaskRedCount(Parcel in2) {
        this.aid = in2.readString();
        this.puid = in2.readString();
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.read = in2.readInt();
        this.startTime = in2.readLong();
    }

    @NonNull
    public String getAid() {
        return this.aid;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    @NonNull
    public String getPuid() {
        return this.puid;
    }

    public int getRead() {
        return this.read;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public void setAid(@NonNull String aid) {
        this.aid = aid;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setPuid(@NonNull String puid) {
        this.puid = puid;
    }

    public void setRead(int read) {
        this.read = read;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.aid);
        dest.writeString(this.puid);
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeInt(this.read);
        dest.writeLong(this.startTime);
    }
}
