package com.chaoxing.mobile.resource.p246ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResCourseTask implements Parcelable {
    public static final Parcelable.Creator<ResCourseTask> CREATOR = new C21497a();
    private int activeType;
    private Clazz clazz;
    private Course course;
    private String extraInfo;
    private String title;
    private String uniqueId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResCourseTask$a */
    public class C21497a implements Parcelable.Creator<ResCourseTask> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResCourseTask createFromParcel(Parcel source) {
            return new ResCourseTask(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResCourseTask[] newArray(int size) {
            return new ResCourseTask[size];
        }
    }

    public ResCourseTask() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ResCourseTask(Parcel in2) {
        this.uniqueId = in2.readString();
        this.activeType = in2.readInt();
        this.title = in2.readString();
        this.course = (Course) in2.readParcelable(Course.class.getClassLoader());
        this.clazz = (Clazz) in2.readParcelable(Clazz.class.getClassLoader());
        this.extraInfo = in2.readString();
    }

    public int getActiveType() {
        return this.activeType;
    }

    public Clazz getClazz() {
        return this.clazz;
    }

    public Course getCourse() {
        return this.course;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public void setActiveType(int activeType) {
        this.activeType = activeType;
    }

    public void setClazz(Clazz clazz) {
        this.clazz = clazz;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void setExtraInfo(String extraInfo) {
        this.extraInfo = extraInfo;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setUniqueId(String uniqueId) {
        this.uniqueId = uniqueId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uniqueId);
        dest.writeInt(this.activeType);
        dest.writeString(this.title);
        dest.writeParcelable(this.course, flags);
        dest.writeParcelable(this.clazz, flags);
        dest.writeString(this.extraInfo);
    }
}
