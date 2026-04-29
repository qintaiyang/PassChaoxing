package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttClassQRCodeInfo implements Parcelable {
    public static final Parcelable.Creator<AttClassQRCodeInfo> CREATOR = new C8304a();
    private String clazzId;
    private String courseDescription;
    private String courseId;
    private String courseLogo;
    private String courseName;
    private String courseTeacher;
    private String invitecode;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttClassQRCodeInfo$a */
    public class C8304a implements Parcelable.Creator<AttClassQRCodeInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttClassQRCodeInfo createFromParcel(Parcel parcel) {
            return new AttClassQRCodeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttClassQRCodeInfo[] newArray(int i11) {
            return new AttClassQRCodeInfo[i11];
        }
    }

    public AttClassQRCodeInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttClassQRCodeInfo(Parcel parcel) {
        this.courseId = parcel.readString();
        this.courseLogo = parcel.readString();
        this.courseName = parcel.readString();
        this.courseTeacher = parcel.readString();
        this.courseDescription = parcel.readString();
        this.clazzId = parcel.readString();
        this.invitecode = parcel.readString();
        this.url = parcel.readString();
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseDescription() {
        return this.courseDescription;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCourseLogo() {
        return this.courseLogo;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public String getCourseTeacher() {
        return this.courseTeacher;
    }

    public String getInvitecode() {
        return this.invitecode;
    }

    public String getUrl() {
        return this.url;
    }

    public void setClazzId(String str) {
        this.clazzId = str;
    }

    public void setCourseDescription(String str) {
        this.courseDescription = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setCourseLogo(String str) {
        this.courseLogo = str;
    }

    public void setCourseName(String str) {
        this.courseName = str;
    }

    public void setCourseTeacher(String str) {
        this.courseTeacher = str;
    }

    public void setInvitecode(String str) {
        this.invitecode = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.courseId);
        parcel.writeString(this.courseLogo);
        parcel.writeString(this.courseName);
        parcel.writeString(this.courseTeacher);
        parcel.writeString(this.courseDescription);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.invitecode);
        parcel.writeString(this.url);
    }
}
