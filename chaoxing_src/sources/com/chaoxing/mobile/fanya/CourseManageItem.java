package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseManageItem implements Parcelable {
    public static final int COURSE_ASSISTANT_TEAM = 17923;
    public static final int COURSE_CHAPTER_SERIAL_NUMBER = 17926;
    public static final int COURSE_CLONE = 17927;
    public static final int COURSE_DELETE = 17924;
    public static final int COURSE_DETAIL = 17920;
    public static final int COURSE_INTRODUCTION = 17921;
    public static final int COURSE_TEACHER_ITEM = 17925;
    public static final int COURSE_TEACHER_TEAM = 17922;
    public static final Parcelable.Creator<CourseManageItem> CREATOR = new C12235a();
    private CourseTeacher courseTeacher;
    private boolean isEmpty;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.CourseManageItem$a */
    public class C12235a implements Parcelable.Creator<CourseManageItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseManageItem createFromParcel(Parcel source) {
            return new CourseManageItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseManageItem[] newArray(int size) {
            return new CourseManageItem[size];
        }
    }

    public CourseManageItem() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseManageItem(Parcel in2) {
        this.courseTeacher = (CourseTeacher) in2.readParcelable(CourseTeacher.class.getClassLoader());
        this.type = in2.readInt();
        this.isEmpty = in2.readByte() != 0;
    }

    public CourseTeacher getCourseTeacher() {
        return this.courseTeacher;
    }

    public int getType() {
        return this.type;
    }

    public boolean isEmpty() {
        return this.isEmpty;
    }

    public void setCourseTeacher(CourseTeacher courseTeacher) {
        this.courseTeacher = courseTeacher;
    }

    public void setEmpty(boolean empty) {
        this.isEmpty = empty;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.courseTeacher, i11);
        parcel.writeInt(this.type);
        parcel.writeByte(this.isEmpty ? (byte) 1 : (byte) 0);
    }
}
