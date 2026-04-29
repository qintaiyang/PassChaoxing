package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ClassManageGroup implements Parcelable {
    public static final Parcelable.Creator<ClassManageGroup> CREATOR = new C12280a();
    private long groupId;
    private String groupName;
    private int groupStudentCount;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.ClassManageGroup$a */
    public class C12280a implements Parcelable.Creator<ClassManageGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassManageGroup createFromParcel(Parcel in2) {
            return new ClassManageGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClassManageGroup[] newArray(int size) {
            return new ClassManageGroup[size];
        }
    }

    public ClassManageGroup() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ClassManageGroup(Parcel in2) {
        this.groupName = in2.readString();
        this.groupStudentCount = in2.readInt();
        this.groupId = in2.readLong();
        this.type = in2.readInt();
    }

    public long getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public int getGroupStudentCount() {
        return this.groupStudentCount;
    }

    public int getType() {
        return this.type;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setGroupStudentCount(int groupStudentCount) {
        this.groupStudentCount = groupStudentCount;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.groupName);
        dest.writeInt(this.groupStudentCount);
        dest.writeLong(this.groupId);
        dest.writeInt(this.type);
    }
}
