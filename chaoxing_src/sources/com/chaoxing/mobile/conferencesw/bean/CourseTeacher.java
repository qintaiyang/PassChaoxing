package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseTeacher implements Parcelable {
    public static final Parcelable.Creator<CourseTeacher> CREATOR = new C11248a();
    private TeacherPerson person;
    private String personid;
    private int role;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.CourseTeacher$a */
    public class C11248a implements Parcelable.Creator<CourseTeacher> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseTeacher createFromParcel(Parcel in2) {
            return new CourseTeacher(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseTeacher[] newArray(int size) {
            return new CourseTeacher[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TeacherPerson getPerson() {
        return this.person;
    }

    public String getPersonid() {
        return this.personid;
    }

    public MeetRole getRole() {
        int i11 = this.role;
        MeetRole meetRole = MeetRole.CREATOR;
        if (i11 == meetRole.value) {
            return meetRole;
        }
        MeetRole meetRole2 = MeetRole.TEACHER;
        if (i11 == meetRole2.value) {
            return meetRole2;
        }
        MeetRole meetRole3 = MeetRole.ASSISTANT;
        if (i11 == meetRole3.value) {
            return meetRole3;
        }
        MeetRole meetRole4 = MeetRole.SPECTATOR;
        if (i11 == meetRole4.value) {
            return meetRole4;
        }
        MeetRole meetRole5 = MeetRole.ASS_SPECTATOR;
        return i11 == meetRole5.value ? meetRole5 : MeetRole.STUDENT;
    }

    public void setPerson(TeacherPerson person) {
        this.person = person;
    }

    public void setPersonid(String personid) {
        this.personid = personid;
    }

    public void setRole(int role) {
        this.role = role;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.role);
        dest.writeParcelable(this.person, flags);
        dest.writeString(this.personid);
    }

    public CourseTeacher(Parcel in2) {
        this.role = in2.readInt();
        this.person = (TeacherPerson) in2.readParcelable(TeacherPerson.class.getClassLoader());
        this.personid = in2.readString();
    }
}
