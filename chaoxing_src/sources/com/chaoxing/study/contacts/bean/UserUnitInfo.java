package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UserUnitInfo implements Parcelable {
    public static final Parcelable.Creator<UserUnitInfo> CREATOR = new C24153a();
    private String deptUserInfo;
    private int fid;
    private String fidUserInfo;
    private long insertTime;
    private String name;
    private int showCollegeClass;
    private String showUserFids;
    private long updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.UserUnitInfo$a */
    public class C24153a implements Parcelable.Creator<UserUnitInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UserUnitInfo createFromParcel(Parcel source) {
            return new UserUnitInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public UserUnitInfo[] newArray(int size) {
            return new UserUnitInfo[size];
        }
    }

    public UserUnitInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserUnitInfo(Parcel in2) {
        this.fid = in2.readInt();
        this.name = in2.readString();
        this.showCollegeClass = in2.readInt();
        this.showUserFids = in2.readString();
        this.deptUserInfo = in2.readString();
        this.fidUserInfo = in2.readString();
        this.updateTime = in2.readLong();
        this.insertTime = in2.readLong();
    }

    public String getDeptUserInfo() {
        return this.deptUserInfo;
    }

    public int getFid() {
        return this.fid;
    }

    public String getFidUserInfo() {
        return this.fidUserInfo;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public String getName() {
        return this.name;
    }

    public int getShowCollegeClass() {
        return this.showCollegeClass;
    }

    public String getShowUserFids() {
        return this.showUserFids;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public void setDeptUserInfo(String deptUserInfo) {
        this.deptUserInfo = deptUserInfo;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFidUserInfo(String fidUserInfo) {
        this.fidUserInfo = fidUserInfo;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShowCollegeClass(int showCollegeClass) {
        this.showCollegeClass = showCollegeClass;
    }

    public void setShowUserFids(String showUserFids) {
        this.showUserFids = showUserFids;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeString(this.name);
        dest.writeInt(this.showCollegeClass);
        dest.writeString(this.showUserFids);
        dest.writeString(this.deptUserInfo);
        dest.writeString(this.fidUserInfo);
        dest.writeLong(this.updateTime);
        dest.writeLong(this.insertTime);
    }

    public void readFromParcel(Parcel source) {
        this.fid = source.readInt();
        this.name = source.readString();
        this.showCollegeClass = source.readInt();
        this.showUserFids = source.readString();
        this.deptUserInfo = source.readString();
        this.fidUserInfo = source.readString();
        this.updateTime = source.readLong();
        this.insertTime = source.readLong();
    }
}
