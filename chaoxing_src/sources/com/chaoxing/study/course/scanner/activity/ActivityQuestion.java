package com.chaoxing.study.course.scanner.activity;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.study.course.scanner.Question;
import com.chaoxing.study.course.scanner.Student;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ActivityQuestion implements Question {
    public static final Parcelable.Creator<ActivityQuestion> CREATOR = new C24566a();
    private String activeId;
    private String classId;
    private String courseId;
    private String questionId;
    private String rightAnswer;
    private List<Student> students;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.course.scanner.activity.ActivityQuestion$a */
    public class C24566a implements Parcelable.Creator<ActivityQuestion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityQuestion createFromParcel(Parcel parcel) {
            return new ActivityQuestion(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityQuestion[] newArray(int i11) {
            return new ActivityQuestion[i11];
        }
    }

    public ActivityQuestion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ActivityQuestion(Parcel parcel) {
        this.title = parcel.readString();
        this.courseId = parcel.readString();
        this.classId = parcel.readString();
        this.activeId = parcel.readString();
        this.questionId = parcel.readString();
        this.rightAnswer = parcel.readString();
        this.students = parcel.createTypedArrayList(Student.CREATOR);
    }

    public String getActiveId() {
        return this.activeId;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getQuestionId() {
        return this.questionId;
    }

    public String getRightAnswer() {
        return this.rightAnswer;
    }

    public List<Student> getStudents() {
        return this.students;
    }

    public String getTitle() {
        return this.title;
    }

    public void setActiveId(String str) {
        this.activeId = str;
    }

    public void setClassId(String str) {
        this.classId = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setQuestionId(String str) {
        this.questionId = str;
    }

    public void setRightAnswer(String str) {
        this.rightAnswer = str;
    }

    public void setStudents(List<Student> list) {
        this.students = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.title);
        parcel.writeString(this.courseId);
        parcel.writeString(this.classId);
        parcel.writeString(this.activeId);
        parcel.writeString(this.questionId);
        parcel.writeString(this.rightAnswer);
        parcel.writeTypedList(this.students);
    }
}
