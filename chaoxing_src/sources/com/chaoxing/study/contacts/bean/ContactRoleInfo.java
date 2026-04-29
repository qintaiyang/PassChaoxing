package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactRoleInfo implements Parcelable {
    public static final Parcelable.Creator<ContactRoleInfo> CREATOR = new C24140a();
    private long createTime;
    private String creatorUid;
    private String fid;

    /* renamed from: id */
    private String f90742id;
    private String role;
    private String roleGroupId;
    private String roleName;
    private String siteRoleId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.ContactRoleInfo$a */
    public class C24140a implements Parcelable.Creator<ContactRoleInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContactRoleInfo createFromParcel(Parcel in2) {
            return new ContactRoleInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ContactRoleInfo[] newArray(int size) {
            return new ContactRoleInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getCreatorUid() {
        return this.creatorUid;
    }

    public String getFid() {
        return this.fid;
    }

    public String getId() {
        return this.f90742id;
    }

    public String getRole() {
        return this.role;
    }

    public String getRoleGroupId() {
        return this.roleGroupId;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public String getSiteRoleId() {
        return this.siteRoleId;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreatorUid(String creatorUid) {
        this.creatorUid = creatorUid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setId(String id2) {
        this.f90742id = id2;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setRoleGroupId(String roleGroupId) {
        this.roleGroupId = roleGroupId;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public void setSiteRoleId(String siteRoleId) {
        this.siteRoleId = siteRoleId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.fid);
        dest.writeString(this.siteRoleId);
        dest.writeString(this.creatorUid);
        dest.writeString(this.role);
        dest.writeLong(this.createTime);
        dest.writeString(this.roleName);
        dest.writeString(this.f90742id);
        dest.writeString(this.roleGroupId);
    }

    public ContactRoleInfo(Parcel in2) {
        this.fid = in2.readString();
        this.siteRoleId = in2.readString();
        this.creatorUid = in2.readString();
        this.role = in2.readString();
        this.createTime = in2.readLong();
        this.roleName = in2.readString();
        this.f90742id = in2.readString();
        this.roleGroupId = in2.readString();
    }
}
