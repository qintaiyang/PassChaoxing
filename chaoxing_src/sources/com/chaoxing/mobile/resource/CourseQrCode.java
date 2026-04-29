package com.chaoxing.mobile.resource;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CourseQrCode implements Parcelable {
    public static final Parcelable.Creator<CourseQrCode> CREATOR = new C20809a();
    private String clazzid;
    private String cls2dbcurl;
    private String createtime;

    /* renamed from: id */
    private String f76415id;
    private String invitecode;
    private long validtime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.CourseQrCode$a */
    public class C20809a implements Parcelable.Creator<CourseQrCode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseQrCode createFromParcel(Parcel in2) {
            return new CourseQrCode(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseQrCode[] newArray(int size) {
            return new CourseQrCode[size];
        }
    }

    public CourseQrCode() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseQrCode(Parcel in2) {
        this.createtime = in2.readString();
        this.invitecode = in2.readString();
        this.f76415id = in2.readString();
        this.clazzid = in2.readString();
        this.validtime = in2.readLong();
        this.cls2dbcurl = in2.readString();
    }

    public String getClazzid() {
        return this.clazzid;
    }

    public String getCls2dbcurl() {
        return this.cls2dbcurl;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public String getId() {
        return this.f76415id;
    }

    public String getInvitecode() {
        return this.invitecode;
    }

    public long getValidtime() {
        return this.validtime;
    }

    public void setClazzid(String clazzid) {
        this.clazzid = clazzid;
    }

    public void setCls2dbcurl(String cls2dbcurl) {
        this.cls2dbcurl = cls2dbcurl;
    }

    public void setCreatetime(String createtime) {
        this.createtime = createtime;
    }

    public void setId(String id2) {
        this.f76415id = id2;
    }

    public void setInvitecode(String invitecode) {
        this.invitecode = invitecode;
    }

    public void setValidtime(long validtime) {
        this.validtime = validtime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.createtime);
        dest.writeString(this.invitecode);
        dest.writeString(this.f76415id);
        dest.writeString(this.clazzid);
        dest.writeLong(this.validtime);
        dest.writeString(this.cls2dbcurl);
    }
}
