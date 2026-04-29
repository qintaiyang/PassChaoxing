package com.chaoxing.study.contacts.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SecondAuths implements Parcelable {
    public static final Parcelable.Creator<SecondAuths> CREATOR = new C24150a();
    private AllowConfig allowConfig;
    private int chooseRoleGroup;
    private int fid;
    private String showAllDept;
    private int showFilterRole;
    private int showRoleGroup;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.bean.SecondAuths$a */
    public class C24150a implements Parcelable.Creator<SecondAuths> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SecondAuths createFromParcel(Parcel in2) {
            return new SecondAuths(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SecondAuths[] newArray(int size) {
            return new SecondAuths[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AllowConfig getAllowConfig() {
        return this.allowConfig;
    }

    public int getChooseRoleGroup() {
        return this.chooseRoleGroup;
    }

    public int getFid() {
        return this.fid;
    }

    public String getShowAllDept() {
        return this.showAllDept;
    }

    public int getShowFilterRole() {
        return this.showFilterRole;
    }

    public int getShowRoleGroup() {
        return this.showRoleGroup;
    }

    public void setAllowConfig(AllowConfig allowConfig) {
        this.allowConfig = allowConfig;
    }

    public void setChooseRoleGroup(int chooseRoleGroup) {
        this.chooseRoleGroup = chooseRoleGroup;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setShowAllDept(String showAllDept) {
        this.showAllDept = showAllDept;
    }

    public void setShowFilterRole(int showFilterRole) {
        this.showFilterRole = showFilterRole;
    }

    public void setShowRoleGroup(int showRoleGroup) {
        this.showRoleGroup = showRoleGroup;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.fid);
        dest.writeParcelable(this.allowConfig, flags);
        dest.writeString(this.showAllDept);
        dest.writeInt(this.chooseRoleGroup);
        dest.writeInt(this.showRoleGroup);
        dest.writeInt(this.showFilterRole);
    }

    public SecondAuths(Parcel in2) {
        this.fid = in2.readInt();
        this.allowConfig = (AllowConfig) in2.readParcelable(AllowConfig.class.getClassLoader());
        this.showAllDept = in2.readString();
        this.chooseRoleGroup = in2.readInt();
        this.showRoleGroup = in2.readInt();
        this.showFilterRole = in2.readInt();
    }
}
