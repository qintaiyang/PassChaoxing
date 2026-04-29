package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DepartmentBean implements Parcelable {
    public static final Parcelable.Creator<DepartmentBean> CREATOR = new C19945a();
    private String category;
    private List<DepartmentBean> children;
    private long createtime;
    private int creatorid;
    private int custom;
    private int fid;
    private String fullpinyin;

    /* renamed from: id */
    private int f73498id;
    private int level;
    private String name;
    private int open;
    private int pid;
    private String ppath;
    private int privilege;
    private int rootdept;
    private String simplepinyin;
    private int subdeptcount;
    private int usercount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.DepartmentBean$a */
    public class C19945a implements Parcelable.Creator<DepartmentBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DepartmentBean createFromParcel(Parcel in2) {
            return new DepartmentBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DepartmentBean[] newArray(int size) {
            return new DepartmentBean[size];
        }
    }

    public DepartmentBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DepartmentBean(Parcel in2) {
        this.f73498id = in2.readInt();
        this.category = in2.readString();
        this.createtime = in2.readLong();
        this.creatorid = in2.readInt();
        this.custom = in2.readInt();
        this.fid = in2.readInt();
        this.level = in2.readInt();
        this.name = in2.readString();
        this.open = in2.readInt();
        this.pid = in2.readInt();
        this.ppath = in2.readString();
        this.privilege = in2.readInt();
        this.rootdept = in2.readInt();
        this.usercount = in2.readInt();
        this.subdeptcount = in2.readInt();
        this.simplepinyin = in2.readString();
        this.fullpinyin = in2.readString();
        this.children = in2.createTypedArrayList(CREATOR);
    }

    public String getCategory() {
        return this.category;
    }

    public List<DepartmentBean> getChildren() {
        return this.children;
    }

    public long getCreatetime() {
        return this.createtime;
    }

    public int getCreatorid() {
        return this.creatorid;
    }

    public int getCustom() {
        return this.custom;
    }

    public int getFid() {
        return this.fid;
    }

    public String getFullpinyin() {
        return this.fullpinyin;
    }

    public int getId() {
        return this.f73498id;
    }

    public int getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getOpen() {
        return this.open;
    }

    public int getPid() {
        return this.pid;
    }

    public String getPpath() {
        return this.ppath;
    }

    public int getPrivilege() {
        return this.privilege;
    }

    public int getRootdept() {
        return this.rootdept;
    }

    public String getSimplepinyin() {
        return this.simplepinyin;
    }

    public int getSubdeptcount() {
        return this.subdeptcount;
    }

    public int getUsercount() {
        return this.usercount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setChildren(List<DepartmentBean> children) {
        this.children = children;
    }

    public void setCreatetime(long createtime) {
        this.createtime = createtime;
    }

    public void setCreatorid(int creatorid) {
        this.creatorid = creatorid;
    }

    public void setCustom(int custom) {
        this.custom = custom;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public void setFullpinyin(String fullpinyin) {
        this.fullpinyin = fullpinyin;
    }

    public void setId(int id2) {
        this.f73498id = id2;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOpen(int open) {
        this.open = open;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setPpath(String ppath) {
        this.ppath = ppath;
    }

    public void setPrivilege(int privilege) {
        this.privilege = privilege;
    }

    public void setRootdept(int rootdept) {
        this.rootdept = rootdept;
    }

    public void setSimplepinyin(String simplepinyin) {
        this.simplepinyin = simplepinyin;
    }

    public void setSubdeptcount(int subdeptcount) {
        this.subdeptcount = subdeptcount;
    }

    public void setUsercount(int usercount) {
        this.usercount = usercount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f73498id);
        dest.writeString(this.category);
        dest.writeLong(this.createtime);
        dest.writeInt(this.creatorid);
        dest.writeInt(this.custom);
        dest.writeInt(this.fid);
        dest.writeInt(this.level);
        dest.writeString(this.name);
        dest.writeInt(this.open);
        dest.writeInt(this.pid);
        dest.writeString(this.ppath);
        dest.writeInt(this.privilege);
        dest.writeInt(this.rootdept);
        dest.writeInt(this.usercount);
        dest.writeInt(this.subdeptcount);
        dest.writeString(this.simplepinyin);
        dest.writeString(this.fullpinyin);
        dest.writeTypedList(this.children);
    }
}
