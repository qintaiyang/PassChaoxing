package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.attachment.bean.CourseCloneJson;
import com.chaoxing.mobile.fanya.CourseTeacher;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherCourseManageResponse implements Parcelable {
    public static final Parcelable.Creator<TeacherCourseManageResponse> CREATOR = new C12301a();
    private int auditStatus;
    private CourseCloneJson cloneJson;
    private int clonecourse;
    private DataBean data;
    private int isCreater;
    private int isMuTeachMaterial;
    private int result;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DataBean implements Parcelable {
        public static final Parcelable.Creator<DataBean> CREATOR = new C12300a();
        private String courseId;
        private int courseWeight;
        private List<CourseTeacher> teamAssistantList;
        private List<CourseTeacher> teamTeacherList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse$DataBean$a */
        public class C12300a implements Parcelable.Creator<DataBean> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DataBean createFromParcel(Parcel source) {
                return new DataBean(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DataBean[] newArray(int size) {
                return new DataBean[size];
            }
        }

        public DataBean() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DataBean(Parcel in2) {
            this.courseId = in2.readString();
            Parcelable.Creator<CourseTeacher> creator = CourseTeacher.CREATOR;
            this.teamTeacherList = in2.createTypedArrayList(creator);
            this.teamAssistantList = in2.createTypedArrayList(creator);
            this.courseWeight = in2.readInt();
        }

        public String getCourseId() {
            return this.courseId;
        }

        public int getCourseWeight() {
            return this.courseWeight;
        }

        public List<CourseTeacher> getTeamAssistantList() {
            return this.teamAssistantList;
        }

        public List<CourseTeacher> getTeamTeacherList() {
            return this.teamTeacherList;
        }

        public void setCourseId(String courseId) {
            this.courseId = courseId;
        }

        public void setCourseWeight(int courseWeight) {
            this.courseWeight = courseWeight;
        }

        public void setTeamAssistantList(List<CourseTeacher> teamAssistantList) {
            this.teamAssistantList = teamAssistantList;
        }

        public void setTeamTeacherList(List<CourseTeacher> teamTeacherList) {
            this.teamTeacherList = teamTeacherList;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.courseId);
            dest.writeTypedList(this.teamTeacherList);
            dest.writeTypedList(this.teamAssistantList);
            dest.writeInt(this.courseWeight);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse$a */
    public class C12301a implements Parcelable.Creator<TeacherCourseManageResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeacherCourseManageResponse createFromParcel(Parcel source) {
            return new TeacherCourseManageResponse(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeacherCourseManageResponse[] newArray(int size) {
            return new TeacherCourseManageResponse[size];
        }
    }

    public TeacherCourseManageResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TeacherCourseManageResponse(Parcel in2) {
        this.result = in2.readInt();
        this.isCreater = in2.readInt();
        this.cloneJson = (CourseCloneJson) in2.readParcelable(CourseCloneJson.class.getClassLoader());
        this.data = (DataBean) in2.readParcelable(DataBean.class.getClassLoader());
        this.isMuTeachMaterial = in2.readInt();
        this.auditStatus = in2.readInt();
        this.clonecourse = in2.readInt();
    }

    public int getAuditStatus() {
        return this.auditStatus;
    }

    public CourseCloneJson getCloneJson() {
        return this.cloneJson;
    }

    public int getClonecourse() {
        return this.clonecourse;
    }

    public DataBean getData() {
        return this.data;
    }

    public int getIsCreater() {
        return this.isCreater;
    }

    public int getIsMuTeachMaterial() {
        return this.isMuTeachMaterial;
    }

    public int getResult() {
        return this.result;
    }

    public void setAuditStatus(int auditStatus) {
        this.auditStatus = auditStatus;
    }

    public void setCloneJson(CourseCloneJson cloneJson) {
        this.cloneJson = cloneJson;
    }

    public void setClonecourse(int clonecourse) {
        this.clonecourse = clonecourse;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public void setIsCreater(int isCreater) {
        this.isCreater = isCreater;
    }

    public void setIsMuTeachMaterial(int isMuTeachMaterial) {
        this.isMuTeachMaterial = isMuTeachMaterial;
    }

    public void setResult(int result) {
        this.result = result;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.result);
        dest.writeInt(this.isCreater);
        dest.writeParcelable(this.cloneJson, flags);
        dest.writeParcelable(this.data, flags);
        dest.writeInt(this.isMuTeachMaterial);
        dest.writeInt(this.auditStatus);
        dest.writeInt(this.clonecourse);
    }
}
