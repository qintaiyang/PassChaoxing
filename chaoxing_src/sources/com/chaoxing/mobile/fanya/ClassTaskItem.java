package com.chaoxing.mobile.fanya;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassTaskItem implements Parcelable {
    public static final Parcelable.Creator<ClassTaskItem> CREATOR = new C12232a();
    public static int ITEM_TYPE_GROUP = 8706;
    public static int ITEM_TYPE_PPT = 8709;
    public static int ITEM_TYPE_TASK = 8707;
    public static int ITEM_TYPE_TASK_GROUP = 8708;
    private ClassPPT classPPT;
    private ClassTask classTask;
    private List<TaskGroup> groups;
    private boolean isFold;
    private int itemType;
    private TaskGroup taskGroup;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ClassTaskItem$a */
    public class C12232a implements Parcelable.Creator<ClassTaskItem> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassTaskItem createFromParcel(Parcel source) {
            return new ClassTaskItem(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassTaskItem[] newArray(int size) {
            return new ClassTaskItem[size];
        }
    }

    public ClassTaskItem() {
        this.isFold = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassPPT getClassPPT() {
        return this.classPPT;
    }

    public ClassTask getClassTask() {
        return this.classTask;
    }

    public List<TaskGroup> getGroups() {
        return this.groups;
    }

    public int getItemType() {
        return this.itemType;
    }

    public TaskGroup getTaskGroup() {
        return this.taskGroup;
    }

    public boolean isFold() {
        return this.isFold;
    }

    public void setClassPPT(ClassPPT classPPT) {
        this.classPPT = classPPT;
    }

    public void setClassTask(ClassTask classTask) {
        this.classTask = classTask;
    }

    public void setFold(boolean fold) {
        this.isFold = fold;
    }

    public void setGroups(List<TaskGroup> groups) {
        this.groups = groups;
    }

    public void setItemType(int itemType) {
        this.itemType = itemType;
    }

    public void setTaskGroup(TaskGroup taskGroup) {
        this.taskGroup = taskGroup;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.classTask, i11);
        parcel.writeParcelable(this.classPPT, i11);
        parcel.writeParcelable(this.taskGroup, i11);
        parcel.writeTypedList(this.groups);
        parcel.writeInt(this.itemType);
        parcel.writeByte(this.isFold ? (byte) 1 : (byte) 0);
    }

    public ClassTaskItem(Parcel in2) {
        this.isFold = false;
        this.classTask = (ClassTask) in2.readParcelable(ClassTask.class.getClassLoader());
        this.classPPT = (ClassPPT) in2.readParcelable(ClassPPT.class.getClassLoader());
        this.taskGroup = (TaskGroup) in2.readParcelable(TaskGroup.class.getClassLoader());
        this.groups = in2.createTypedArrayList(TaskGroup.CREATOR);
        this.itemType = in2.readInt();
        this.isFold = in2.readByte() != 0;
    }
}
