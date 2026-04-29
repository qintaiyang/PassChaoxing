package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class StudentInClazzResult implements Parcelable {
    public static final Parcelable.Creator<StudentInClazzResult> CREATOR = new C11548a();
    public static final int ERROR = 3;
    public static final int LOOK = 0;
    public static final int NOCLAZZ = 2;
    public static final int STUDY = 1;
    public static final int VERIFY = 4;
    private String clazzid;
    private String createtime;
    private String personid;
    private int popupagreement;
    private int updatePersonId;
    private int whetherStudentInClazz;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.StudentInClazzResult$a */
    public class C11548a implements Parcelable.Creator<StudentInClazzResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentInClazzResult createFromParcel(Parcel source) {
            return new StudentInClazzResult(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentInClazzResult[] newArray(int size) {
            return new StudentInClazzResult[size];
        }
    }

    public StudentInClazzResult() {
        this.updatePersonId = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClazzid() {
        return this.clazzid;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getPersonid() {
        return this.personid;
    }

    public int getPopupagreement() {
        return this.popupagreement;
    }

    public int getUpdatePersonId() {
        return this.updatePersonId;
    }

    public int getWhetherStudentInClazz() {
        return this.whetherStudentInClazz;
    }

    public void setClazzid(String clazzid) {
        this.clazzid = clazzid;
    }

    public void setCreatetime(String createtime) {
        this.createtime = createtime;
    }

    public void setPersonid(String personid) {
        this.personid = personid;
    }

    public void setPopupagreement(int popupagreement) {
        this.popupagreement = popupagreement;
    }

    public void setUpdatePersonId(int updatePersonId) {
        this.updatePersonId = updatePersonId;
    }

    public void setWhetherStudentInClazz(int whetherStudentInClazz) {
        this.whetherStudentInClazz = whetherStudentInClazz;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.whetherStudentInClazz);
        dest.writeString(this.clazzid);
        dest.writeInt(this.popupagreement);
        dest.writeString(this.personid);
        dest.writeString(this.createtime);
        dest.writeInt(this.updatePersonId);
    }

    public StudentInClazzResult(Parcel in2) {
        this.updatePersonId = -1;
        this.whetherStudentInClazz = in2.readInt();
        this.clazzid = in2.readString();
        this.popupagreement = in2.readInt();
        this.personid = in2.readString();
        this.createtime = in2.readString();
        this.updatePersonId = in2.readInt();
    }
}
