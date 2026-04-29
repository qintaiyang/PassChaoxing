package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class CourseRedCount implements Parcelable {
    public static final Parcelable.Creator<CourseRedCount> CREATOR = new C20810a();
    private String classId;
    private int count;
    private String courseId;
    private long starttime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseRedCount$a */
    public class C20810a implements Parcelable.Creator<CourseRedCount> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseRedCount createFromParcel(Parcel in2) {
            return new CourseRedCount(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseRedCount[] newArray(int size) {
            return new CourseRedCount[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClassId() {
        return this.classId;
    }

    public int getCount() {
        return this.count;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public long getStarttime() {
        return this.starttime;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setStarttime(long starttime) {
        this.starttime = starttime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeInt(this.count);
        dest.writeLong(this.starttime);
    }

    public CourseRedCount(Parcel in2) {
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.count = in2.readInt();
        this.starttime = in2.readLong();
    }
}
