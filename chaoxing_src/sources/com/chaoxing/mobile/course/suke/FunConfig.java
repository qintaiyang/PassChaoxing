package com.chaoxing.mobile.course.suke;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FunConfig implements Parcelable {
    public static final Parcelable.Creator<FunConfig> CREATOR = new C11633a();
    private String classId;
    private String courseId;
    private int funTag;
    private String iclassuid;
    private String pptName;
    private String synClassroomId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.suke.FunConfig$a */
    public class C11633a implements Parcelable.Creator<FunConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FunConfig createFromParcel(Parcel source) {
            return new FunConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FunConfig[] newArray(int size) {
            return new FunConfig[size];
        }
    }

    public FunConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public FunConfig(Parcel in2) {
        this.funTag = in2.readInt();
        this.iclassuid = in2.readString();
        this.courseId = in2.readString();
        this.classId = in2.readString();
        this.synClassroomId = in2.readString();
        this.pptName = in2.readString();
    }

    public String getClassId() {
        return this.classId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public int getFunTag() {
        return this.funTag;
    }

    public String getIclassuid() {
        return this.iclassuid;
    }

    public String getPptName() {
        return this.pptName;
    }

    public String getSynClassroomId() {
        return this.synClassroomId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setFunTag(int funTag) {
        this.funTag = funTag;
    }

    public void setIclassuid(String iclassuid) {
        this.iclassuid = iclassuid;
    }

    public void setPptName(String pptName) {
        this.pptName = pptName;
    }

    public void setSynClassroomId(String synClassroomId) {
        this.synClassroomId = synClassroomId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.funTag);
        dest.writeString(this.iclassuid);
        dest.writeString(this.courseId);
        dest.writeString(this.classId);
        dest.writeString(this.synClassroomId);
        dest.writeString(this.pptName);
    }
}
