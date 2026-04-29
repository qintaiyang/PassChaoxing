package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StudentMissionData implements Parcelable {
    public static final Parcelable.Creator<StudentMissionData> CREATOR = new C7423a();
    private List<StudentMission> childList;
    private String ext;
    private StudentMissionGroup group;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.StudentMissionData$a */
    public class C7423a implements Parcelable.Creator<StudentMissionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StudentMissionData createFromParcel(Parcel source) {
            return new StudentMissionData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StudentMissionData[] newArray(int size) {
            return new StudentMissionData[size];
        }
    }

    public StudentMissionData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StudentMissionData(Parcel in2) {
        this.group = (StudentMissionGroup) in2.readParcelable(StudentMissionGroup.class.getClassLoader());
        this.childList = in2.createTypedArrayList(StudentMission.CREATOR);
        this.ext = in2.readString();
    }

    public List<StudentMission> getChildList() {
        return this.childList;
    }

    public String getExt() {
        return this.ext;
    }

    public StudentMissionGroup getGroup() {
        return this.group;
    }

    public void setChildList(List<StudentMission> childList) {
        this.childList = childList;
    }

    public void setExt(String ext) {
        this.ext = ext;
    }

    public void setGroup(StudentMissionGroup group) {
        this.group = group;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.group, flags);
        dest.writeTypedList(this.childList);
        dest.writeString(this.ext);
    }
}
