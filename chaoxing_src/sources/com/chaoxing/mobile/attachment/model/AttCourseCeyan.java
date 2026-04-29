package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttCourseCeyan implements Parcelable {
    public static final Parcelable.Creator<AttCourseCeyan> CREATOR = new C8308a();
    private String clazzId;
    private String courseId;
    private String logo;
    private String title;
    private int toolbarType;
    private String url;
    private String workid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AttCourseCeyan$a */
    public class C8308a implements Parcelable.Creator<AttCourseCeyan> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttCourseCeyan createFromParcel(Parcel parcel) {
            return new AttCourseCeyan(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttCourseCeyan[] newArray(int i11) {
            return new AttCourseCeyan[i11];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getClazzId() {
        return this.clazzId;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getTitle() {
        return this.title;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public String getWorkid() {
        return this.workid;
    }

    public void setClazzId(String str) {
        this.clazzId = str;
    }

    public void setCourseId(String str) {
        this.courseId = str;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setToolbarType(int i11) {
        this.toolbarType = i11;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWorkid(String str) {
        this.workid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.clazzId);
        parcel.writeString(this.workid);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.courseId);
        parcel.writeInt(this.toolbarType);
        parcel.writeString(this.logo);
    }

    public AttCourseCeyan(Parcel parcel) {
        this.clazzId = parcel.readString();
        this.workid = parcel.readString();
        this.title = parcel.readString();
        this.url = parcel.readString();
        this.courseId = parcel.readString();
        this.toolbarType = parcel.readInt();
        this.logo = parcel.readString();
    }
}
