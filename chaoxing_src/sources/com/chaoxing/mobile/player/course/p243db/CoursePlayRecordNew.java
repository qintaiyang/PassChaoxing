package com.chaoxing.mobile.player.course.p243db;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import ht.C33688c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Entity(primaryKeys = {C33688c.d.f128909b, "chapter_id", "puid", "courseId", "classId"}, tableName = "records_coursePlay_new")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CoursePlayRecordNew implements Parcelable {
    public static final Parcelable.Creator<CoursePlayRecordNew> CREATOR = new C20555a();

    @NonNull
    @ColumnInfo(name = "chapter_id")
    private String chapterId;

    @NonNull
    @ColumnInfo(defaultValue = "-1")
    private String classId;

    @NonNull
    @ColumnInfo(defaultValue = "-1")
    private String courseId;
    private long duration;

    @ColumnInfo(name = "insert_time")
    private long insertTime;

    @ColumnInfo(name = "max_played_time")
    private long maxPlayedTime;

    @ColumnInfo(name = "playing_time")
    private long playingTime;

    @NonNull
    private String puid;

    @NonNull
    @ColumnInfo(name = C33688c.d.f128909b)
    private String videoId;

    @ColumnInfo(name = C33688c.d.f128910c)
    private String videoName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.db.CoursePlayRecordNew$a */
    public class C20555a implements Parcelable.Creator<CoursePlayRecordNew> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoursePlayRecordNew createFromParcel(Parcel in2) {
            return new CoursePlayRecordNew(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CoursePlayRecordNew[] newArray(int size) {
            return new CoursePlayRecordNew[size];
        }
    }

    public CoursePlayRecordNew() {
        this.courseId = "-1";
        this.classId = "-1";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getChapterId() {
        return this.chapterId;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public long getMaxPlayedTime() {
        return this.maxPlayedTime;
    }

    public long getPlayingTime() {
        return this.playingTime;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public void setChapterId(String chapterId) {
        this.chapterId = chapterId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setMaxPlayedTime(long maxPlayedTime) {
        this.maxPlayedTime = maxPlayedTime;
    }

    public void setPlayingTime(long playingTime) {
        this.playingTime = playingTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public void setVideoName(String videoName) {
        this.videoName = videoName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.videoId);
        dest.writeString(this.chapterId);
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeString(this.puid);
        dest.writeString(this.videoName);
        dest.writeLong(this.duration);
        dest.writeLong(this.playingTime);
        dest.writeLong(this.maxPlayedTime);
        dest.writeLong(this.insertTime);
    }

    public CoursePlayRecordNew(Parcel in2) {
        this.courseId = "-1";
        this.classId = "-1";
        this.videoId = in2.readString();
        this.chapterId = in2.readString();
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.puid = in2.readString();
        this.videoName = in2.readString();
        this.duration = in2.readLong();
        this.playingTime = in2.readLong();
        this.maxPlayedTime = in2.readLong();
        this.insertTime = in2.readLong();
    }
}
