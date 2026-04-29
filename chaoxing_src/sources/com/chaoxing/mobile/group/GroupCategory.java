package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupCategory implements Parcelable {
    public static final Parcelable.Creator<GroupCategory> CREATOR = new C13519a();
    private int count;
    private String createTime;

    /* renamed from: id */
    private int f46480id;
    private String logo;
    private String name;
    private int pid;
    private int tag;
    private String xpath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.GroupCategory$a */
    public class C13519a implements Parcelable.Creator<GroupCategory> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupCategory createFromParcel(Parcel in2) {
            return new GroupCategory(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupCategory[] newArray(int size) {
            return new GroupCategory[size];
        }
    }

    public GroupCategory(Parcel in2) {
        this.tag = 1;
        this.count = in2.readInt();
        this.f46480id = in2.readInt();
        this.createTime = in2.readString();
        this.logo = in2.readString();
        this.name = in2.readString();
        this.pid = in2.readInt();
        this.xpath = in2.readString();
        this.tag = in2.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCount() {
        return this.count;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public int getId() {
        return this.f46480id;
    }

    public String getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public int getTag() {
        return this.tag;
    }

    public String getXpath() {
        return this.xpath;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setId(int id2) {
        this.f46480id = id2;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setTag(int tag) {
        this.tag = tag;
    }

    public void setXpath(String xpath) {
        this.xpath = xpath;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count);
        dest.writeInt(this.f46480id);
        dest.writeString(this.createTime);
        dest.writeString(this.logo);
        dest.writeString(this.name);
        dest.writeInt(this.pid);
        dest.writeString(this.xpath);
        dest.writeInt(this.tag);
    }

    public GroupCategory() {
        this.tag = 1;
    }
}
