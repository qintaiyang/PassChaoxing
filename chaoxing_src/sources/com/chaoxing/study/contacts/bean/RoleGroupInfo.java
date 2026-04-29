package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RoleGroupInfo implements Parcelable {
    public static final Parcelable.Creator<RoleGroupInfo> CREATOR = new C24149a();
    private long createTime;
    private String fid;
    private String groupName;

    /* renamed from: id */
    private String f90746id;
    private boolean status;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.RoleGroupInfo$a */
    public class C24149a implements Parcelable.Creator<RoleGroupInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RoleGroupInfo createFromParcel(Parcel source) {
            return new RoleGroupInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RoleGroupInfo[] newArray(int size) {
            return new RoleGroupInfo[size];
        }
    }

    public RoleGroupInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RoleGroupInfo(Parcel in2) {
        this.groupName = in2.readString();
        this.createTime = in2.readLong();
        this.f90746id = in2.readString();
        this.status = in2.readByte() != 0;
        this.fid = in2.readString();
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getFid() {
        return this.fid;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getId() {
        return this.f90746id;
    }

    public boolean isStatus() {
        return this.status;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setId(String id2) {
        this.f90746id = id2;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.groupName);
        parcel.writeLong(this.createTime);
        parcel.writeString(this.f90746id);
        parcel.writeByte(this.status ? (byte) 1 : (byte) 0);
        parcel.writeString(this.fid);
    }
}
