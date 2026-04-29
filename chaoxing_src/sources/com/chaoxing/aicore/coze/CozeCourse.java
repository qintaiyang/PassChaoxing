package com.chaoxing.aicore.coze;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CozeCourse implements Parcelable {
    public static final Parcelable.Creator<CozeCourse> CREATOR = new C5691a();
    private String clazzId;
    private String courseId;
    private String courseName;
    private boolean isTeacher;
    private String personId;
    private HashMap<String, String> reportParams;
    private String unitId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.CozeCourse$a */
    public class C5691a implements Parcelable.Creator<CozeCourse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeCourse createFromParcel(Parcel in2) {
            return new CozeCourse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CozeCourse[] newArray(int size) {
            return new CozeCourse[size];
        }
    }

    public CozeCourse() {
        this.courseId = "";
        this.courseName = "";
        this.clazzId = "";
        this.personId = "";
        this.unitId = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getPersonId() {
        return this.personId;
    }

    public HashMap<String, String> getReportParams() {
        return this.reportParams;
    }

    public String getUnitId() {
        return this.unitId;
    }

    public boolean isTeacher() {
        return this.isTeacher;
    }

    public void setClazzId(String clazzId) {
        this.clazzId = clazzId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setPersonId(String personId) {
        this.personId = personId;
    }

    public void setReportParams(HashMap<String, String> reportParams) {
        this.reportParams = reportParams;
    }

    public void setTeacher(boolean teacher) {
        this.isTeacher = teacher;
    }

    public void setUnitId(String unitId) {
        this.unitId = unitId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeString(this.courseId);
        parcel.writeString(this.courseName);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.personId);
        parcel.writeString(this.unitId);
        parcel.writeByte(this.isTeacher ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.reportParams);
    }

    public CozeCourse(Parcel in2) {
        this.courseId = "";
        this.courseName = "";
        this.clazzId = "";
        this.personId = "";
        this.unitId = "";
        this.courseId = in2.readString();
        this.courseName = in2.readString();
        this.clazzId = in2.readString();
        this.personId = in2.readString();
        this.unitId = in2.readString();
        this.isTeacher = in2.readByte() != 0;
        this.reportParams = (HashMap) in2.readParcelable(HashMap.class.getClassLoader());
    }
}
