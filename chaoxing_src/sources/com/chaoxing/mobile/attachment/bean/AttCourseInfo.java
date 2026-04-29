package com.chaoxing.mobile.attachment.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p1101xw.InterfaceC41489a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCourseInfo implements Parcelable {
    public static final Parcelable.Creator<AttCourseInfo> CREATOR = new C8282a();

    @InterfaceC41489a
    public String bbsid;

    @InterfaceC41489a
    public String classid;

    @InterfaceC41489a
    public String courseid;

    @InterfaceC41489a
    public String coursename;

    @InterfaceC41489a
    public String imageUrl;

    @InterfaceC41489a
    public String teacherfactor;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.bean.AttCourseInfo$a */
    public class C8282a implements Parcelable.Creator<AttCourseInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCourseInfo createFromParcel(Parcel parcel) {
            return new AttCourseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCourseInfo[] newArray(int i11) {
            return new AttCourseInfo[i11];
        }
    }

    public AttCourseInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttCourseInfo(Parcel parcel) {
        this.bbsid = parcel.readString();
        this.courseid = parcel.readString();
        this.classid = parcel.readString();
        this.coursename = parcel.readString();
        this.imageUrl = parcel.readString();
        this.teacherfactor = parcel.readString();
    }

    public String getBbsid() {
        return this.bbsid;
    }

    public String getClassid() {
        return this.classid;
    }

    public String getCourseid() {
        return this.courseid;
    }

    public String getCoursename() {
        return this.coursename;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getTeacherfactor() {
        return this.teacherfactor;
    }

    public void setBbsid(String str) {
        this.bbsid = str;
    }

    public void setClassid(String str) {
        this.classid = str;
    }

    public void setCourseid(String str) {
        this.courseid = str;
    }

    public void setCoursename(String str) {
        this.coursename = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setTeacherfactor(String str) {
        this.teacherfactor = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bbsid);
        parcel.writeString(this.courseid);
        parcel.writeString(this.classid);
        parcel.writeString(this.coursename);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.teacherfactor);
    }
}
