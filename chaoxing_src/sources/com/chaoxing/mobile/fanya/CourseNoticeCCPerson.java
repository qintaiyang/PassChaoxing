package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseNoticeCCPerson implements Parcelable {
    public static final Parcelable.Creator<CourseNoticeCCPerson> CREATOR = new C12236a();
    private String img;
    private String loginName;
    private String name;
    private int role;
    private String uid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.CourseNoticeCCPerson$a */
    public class C12236a implements Parcelable.Creator<CourseNoticeCCPerson> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CourseNoticeCCPerson createFromParcel(Parcel source) {
            return new CourseNoticeCCPerson(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CourseNoticeCCPerson[] newArray(int size) {
            return new CourseNoticeCCPerson[size];
        }
    }

    public CourseNoticeCCPerson() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CourseNoticeCCPerson(Parcel in2) {
        this.uid = in2.readString();
        this.role = in2.readInt();
        this.name = in2.readString();
        this.img = in2.readString();
        this.loginName = in2.readString();
    }

    public String getImg() {
        return this.img;
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getName() {
        return this.name;
    }

    public int getRole() {
        return this.role;
    }

    public String getUid() {
        return this.uid;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeInt(this.role);
        dest.writeString(this.name);
        dest.writeString(this.img);
        dest.writeString(this.loginName);
    }
}
