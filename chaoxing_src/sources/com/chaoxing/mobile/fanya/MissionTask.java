package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MissionTask implements Parcelable {
    public static final Parcelable.Creator<MissionTask> CREATOR = new C12245a();
    String classId;
    String content;
    String courseId;
    String currentVersion;
    String puid;
    String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.MissionTask$a */
    public class C12245a implements Parcelable.Creator<MissionTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MissionTask createFromParcel(Parcel source) {
            return new MissionTask(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MissionTask[] newArray(int size) {
            return new MissionTask[size];
        }
    }

    public MissionTask() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MissionTask(Parcel in2) {
        this.content = in2.readString();
        this.classId = in2.readString();
        this.courseId = in2.readString();
        this.title = in2.readString();
        this.puid = in2.readString();
        this.currentVersion = in2.readString();
    }

    public String getClassId() {
        return this.classId;
    }

    public String getContent() {
        return this.content;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCurrentVersion() {
        return this.currentVersion;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getTitle() {
        return this.title;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCurrentVersion(String currentVersion) {
        this.currentVersion = currentVersion;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeString(this.classId);
        dest.writeString(this.courseId);
        dest.writeString(this.title);
        dest.writeString(this.puid);
        dest.writeString(this.currentVersion);
    }
}
