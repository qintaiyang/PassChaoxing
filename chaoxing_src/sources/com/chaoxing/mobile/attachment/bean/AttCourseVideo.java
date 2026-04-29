package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCourseVideo implements Parcelable {
    public static final Parcelable.Creator<AttCourseVideo> CREATOR = new C8283a();
    private String clazzId;
    private String courseId;
    private String cpi;
    private String knowledgeId;
    private String logo;
    private String mid;
    private String subTitle;
    private String title;
    private String transferLink;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttCourseVideo$a */
    public class C8283a implements Parcelable.Creator<AttCourseVideo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCourseVideo createFromParcel(Parcel parcel) {
            return new AttCourseVideo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCourseVideo[] newArray(int i11) {
            return new AttCourseVideo[i11];
        }
    }

    public AttCourseVideo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCourseVideo(Parcel parcel) {
        this.knowledgeId = parcel.readString();
        this.courseId = parcel.readString();
        this.clazzId = parcel.readString();
        this.cpi = parcel.readString();
        this.mid = parcel.readString();
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.logo = parcel.readString();
        this.transferLink = parcel.readString();
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getCpi() {
        return this.cpi;
    }

    public String getKnowledgeId() {
        return this.knowledgeId;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getMid() {
        return this.mid;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTransferLink() {
        return this.transferLink;
    }

    public void setClazzId(String str) {
        this.clazzId = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setCpi(String str) {
        this.cpi = str;
    }

    public void setKnowledgeId(String str) {
        this.knowledgeId = str;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTransferLink(String str) {
        this.transferLink = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.knowledgeId);
        parcel.writeString(this.courseId);
        parcel.writeString(this.clazzId);
        parcel.writeString(this.cpi);
        parcel.writeString(this.mid);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.logo);
        parcel.writeString(this.transferLink);
    }
}
