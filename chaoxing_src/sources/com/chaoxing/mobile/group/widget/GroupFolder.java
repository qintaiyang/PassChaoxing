package com.chaoxing.mobile.group.widget;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.group.Group;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupFolder implements Parcelable {
    public static final Parcelable.Creator<GroupFolder> CREATOR = new C15976a();
    private int count;
    private String createTime;

    /* renamed from: id */
    private long f56974id;
    private int isFolder;
    private List<Group> list;
    private String name;
    private int pid;
    private int sort;
    private int uid;
    private int unReadMsgCount;
    private String updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.widget.GroupFolder$a */
    public class C15976a implements Parcelable.Creator<GroupFolder> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GroupFolder createFromParcel(Parcel source) {
            return new GroupFolder(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GroupFolder[] newArray(int size) {
            return new GroupFolder[size];
        }
    }

    public GroupFolder(long id2, int isFolder, String name, int sort, List<Group> list) {
        this.f56974id = id2;
        this.isFolder = isFolder;
        this.name = name;
        this.sort = sort;
        this.list = list;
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

    public long getId() {
        return this.f56974id;
    }

    public int getIsFolder() {
        return this.isFolder;
    }

    public List<Group> getList() {
        return this.list;
    }

    public String getName() {
        return this.name;
    }

    public int getPid() {
        return this.pid;
    }

    public int getSort() {
        return this.sort;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnReadMsgCount() {
        return this.unReadMsgCount;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setId(long id2) {
        this.f56974id = id2;
    }

    public void setIsFolder(int isFolder) {
        this.isFolder = isFolder;
    }

    public void setList(List<Group> list) {
        this.list = list;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnReadMsgCount(int unReadMsgCount) {
        if (unReadMsgCount < 0) {
            unReadMsgCount = 0;
        }
        this.unReadMsgCount = unReadMsgCount;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.count);
        dest.writeString(this.createTime);
        dest.writeLong(this.f56974id);
        dest.writeString(this.name);
        dest.writeInt(this.pid);
        dest.writeInt(this.uid);
        dest.writeString(this.updateTime);
        dest.writeInt(this.unReadMsgCount);
        dest.writeInt(this.sort);
        dest.writeInt(this.isFolder);
        dest.writeTypedList(this.list);
    }

    public GroupFolder() {
    }

    public GroupFolder(Parcel in2) {
        this.count = in2.readInt();
        this.createTime = in2.readString();
        this.f56974id = in2.readLong();
        this.name = in2.readString();
        this.pid = in2.readInt();
        this.uid = in2.readInt();
        this.updateTime = in2.readString();
        this.unReadMsgCount = in2.readInt();
        this.sort = in2.readInt();
        this.isFolder = in2.readInt();
        this.list = in2.createTypedArrayList(Group.CREATOR);
    }
}
