package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TaskGroup implements Parcelable {
    public static final Parcelable.Creator<TaskGroup> CREATOR = new C12256a();
    public static final int GROUP_END = 30579;
    public static final int GROUP_NOT_START = 30577;
    public static final int GROUP_START = 30578;
    private List<ClassTaskItem> childList;
    private String classId;
    private String content;
    private String courseId;
    private List<ClassTaskItem> endList;
    private String fid;

    /* renamed from: id */
    private long f42116id;
    private int isDelete;
    private String name;
    private int sort;
    private List<ClassTaskItem> startList;
    private int type;
    private String uid;
    private List<ClassTaskItem> unStartList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.TaskGroup$a */
    public class C12256a implements Parcelable.Creator<TaskGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TaskGroup createFromParcel(Parcel source) {
            return new TaskGroup(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TaskGroup[] newArray(int size) {
            return new TaskGroup[size];
        }
    }

    public TaskGroup() {
        this.childList = new ArrayList();
        this.unStartList = new ArrayList();
        this.startList = new ArrayList();
        this.endList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<ClassTaskItem> getChildList() {
        return this.childList;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getContent() {
        return this.content;
    }

    public String getCourseId() {
        return this.courseId;
    }

    public List<ClassTaskItem> getEndList() {
        return this.endList;
    }

    public String getFid() {
        return this.fid;
    }

    public long getId() {
        return this.f42116id;
    }

    public int getIsDelete() {
        return this.isDelete;
    }

    public String getName() {
        return this.name;
    }

    public int getSort() {
        return this.sort;
    }

    public List<ClassTaskItem> getStartList() {
        return this.startList;
    }

    public int getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public List<ClassTaskItem> getUnStartList() {
        return this.unStartList;
    }

    public void setChildList(List<ClassTaskItem> childList) {
        this.childList = childList;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public void setEndList(List<ClassTaskItem> endList) {
        this.endList = endList;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public void setId(long id2) {
        this.f42116id = id2;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

    public void setStartList(List<ClassTaskItem> startList) {
        this.startList = startList;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUnStartList(List<ClassTaskItem> unStartList) {
        this.unStartList = unStartList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeString(this.fid);
        dest.writeLong(this.f42116id);
        dest.writeInt(this.isDelete);
        dest.writeString(this.uid);
        dest.writeInt(this.sort);
        dest.writeString(this.classId);
        dest.writeString(this.name);
        dest.writeString(this.courseId);
        dest.writeInt(this.type);
        dest.writeTypedList(this.childList);
        dest.writeTypedList(this.unStartList);
        dest.writeTypedList(this.startList);
        dest.writeTypedList(this.endList);
    }

    public TaskGroup(Parcel in2) {
        this.childList = new ArrayList();
        this.unStartList = new ArrayList();
        this.startList = new ArrayList();
        this.endList = new ArrayList();
        this.content = in2.readString();
        this.fid = in2.readString();
        this.f42116id = in2.readLong();
        this.isDelete = in2.readInt();
        this.uid = in2.readString();
        this.sort = in2.readInt();
        this.classId = in2.readString();
        this.name = in2.readString();
        this.courseId = in2.readString();
        this.type = in2.readInt();
        Parcelable.Creator<ClassTaskItem> creator = ClassTaskItem.CREATOR;
        this.childList = in2.createTypedArrayList(creator);
        this.unStartList = in2.createTypedArrayList(creator);
        this.startList = in2.createTypedArrayList(creator);
        this.endList = in2.createTypedArrayList(creator);
    }
}
