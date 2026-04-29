package com.chaoxing.study.contacts;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonsDeptsInfo implements Parcelable {
    public static final Parcelable.Creator<PersonsDeptsInfo> CREATOR = new C24132a();
    private String category;
    private int deptid;
    private int fid;
    private String ppath;
    private String puid;
    private int rootDeptid;
    private String uid;
    private String unitFid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.PersonsDeptsInfo$a */
    public class C24132a implements Parcelable.Creator<PersonsDeptsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PersonsDeptsInfo createFromParcel(Parcel source) {
            return new PersonsDeptsInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PersonsDeptsInfo[] newArray(int size) {
            return new PersonsDeptsInfo[size];
        }
    }

    public PersonsDeptsInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PersonsDeptsInfo(Parcel in2) {
        this.uid = in2.readString();
        this.deptid = in2.readInt();
        this.fid = in2.readInt();
        this.rootDeptid = in2.readInt();
        this.ppath = in2.readString();
        this.unitFid = in2.readString();
        this.category = in2.readString();
    }

    public String getCategory() {
        return this.category;
    }

    public int getDeptid() {
        return this.deptid;
    }

    public int getFid() {
        return this.fid;
    }

    public String getPpath() {
        return this.ppath;
    }

    public String getPuid() {
        return this.puid;
    }

    public int getRootDeptid() {
        return this.rootDeptid;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUnitFid() {
        return this.unitFid;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDeptid(int deptid) {
        this.deptid = deptid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setPpath(String pPpath) {
        this.ppath = pPpath;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setRootDeptid(int rootDeptid) {
        this.rootDeptid = rootDeptid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUnitFid(String unitFid) {
        this.unitFid = unitFid;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeInt(this.deptid);
        dest.writeInt(this.fid);
        dest.writeInt(this.rootDeptid);
        dest.writeString(this.ppath);
        dest.writeString(this.unitFid);
        dest.writeString(this.category);
    }

    public void readFromParcel(Parcel source) {
        this.uid = source.readString();
        this.deptid = source.readInt();
        this.fid = source.readInt();
        this.rootDeptid = source.readInt();
        this.ppath = source.readString();
        this.unitFid = source.readString();
        this.category = source.readString();
    }
}
