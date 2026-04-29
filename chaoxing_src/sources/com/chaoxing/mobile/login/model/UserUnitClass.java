package com.chaoxing.mobile.login.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserUnitClass implements Parcelable {
    public static final Parcelable.Creator<UserUnitClass> CREATOR = new C16773a();
    private String group1;
    private String group1Name;
    private String group2;
    private String group2Name;
    private String group3;
    private String group3Name;
    private String schoolid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.model.UserUnitClass$a */
    public class C16773a implements Parcelable.Creator<UserUnitClass> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserUnitClass createFromParcel(Parcel in2) {
            return new UserUnitClass(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserUnitClass[] newArray(int size) {
            return new UserUnitClass[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getGroup1() {
        return this.group1;
    }

    public String getGroup1Name() {
        return this.group1Name;
    }

    public String getGroup2() {
        return this.group2;
    }

    public String getGroup2Name() {
        return this.group2Name;
    }

    public String getGroup3() {
        return this.group3;
    }

    public String getGroup3Name() {
        return this.group3Name;
    }

    public String getSchoolid() {
        return this.schoolid;
    }

    public void setGroup1(String group1) {
        this.group1 = group1;
    }

    public void setGroup1Name(String group1Name) {
        this.group1Name = group1Name;
    }

    public void setGroup2(String group2) {
        this.group2 = group2;
    }

    public void setGroup2Name(String group2Name) {
        this.group2Name = group2Name;
    }

    public void setGroup3(String group3) {
        this.group3 = group3;
    }

    public void setGroup3Name(String group3Name) {
        this.group3Name = group3Name;
    }

    public void setSchoolid(String schoolid) {
        this.schoolid = schoolid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.schoolid);
        dest.writeString(this.group1);
        dest.writeString(this.group2);
        dest.writeString(this.group3);
        dest.writeString(this.group1Name);
        dest.writeString(this.group2Name);
        dest.writeString(this.group3Name);
    }

    public UserUnitClass(Parcel in2) {
        this.schoolid = in2.readString();
        this.group1 = in2.readString();
        this.group2 = in2.readString();
        this.group3 = in2.readString();
        this.group1Name = in2.readString();
        this.group2Name = in2.readString();
        this.group3Name = in2.readString();
    }
}
