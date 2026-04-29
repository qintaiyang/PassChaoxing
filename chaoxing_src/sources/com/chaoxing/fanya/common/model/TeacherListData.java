package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.model.CourseBaseResponse;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherListData extends CourseBaseResponse {
    public static final Parcelable.Creator<TeacherListData> CREATOR = new C7426a();
    private List<StudentClassMember> teamAssistantData;
    private List<StudentClassMember> teamTeacherData;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.TeacherListData$a */
    public class C7426a implements Parcelable.Creator<TeacherListData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeacherListData createFromParcel(Parcel in2) {
            return new TeacherListData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeacherListData[] newArray(int size) {
            return new TeacherListData[size];
        }
    }

    public TeacherListData() {
    }

    public TeacherListData(Parcel in2) {
        super(in2);
        Parcelable.Creator<StudentClassMember> creator = StudentClassMember.CREATOR;
        this.teamTeacherData = in2.createTypedArrayList(creator);
        this.teamAssistantData = in2.createTypedArrayList(creator);
    }

    public List<StudentClassMember> getTeamAssistantData() {
        return this.teamAssistantData;
    }

    public List<StudentClassMember> getTeamTeacherData() {
        return this.teamTeacherData;
    }

    public void setTeamAssistantData(List<StudentClassMember> teamAssistantData) {
        this.teamAssistantData = teamAssistantData;
    }

    public void setTeamTeacherData(List<StudentClassMember> teamTeacherData) {
        this.teamTeacherData = teamTeacherData;
    }

    @Override // com.chaoxing.fanya.model.CourseBaseResponse, android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        super.writeToParcel(dest, flags);
        dest.writeTypedList(this.teamTeacherData);
        dest.writeTypedList(this.teamAssistantData);
    }
}
