package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonGroup implements Parcelable {
    public static final Parcelable.Creator<LessonGroup> CREATOR = new C11251a();
    public static final long TYPE_MOOC_GROUP_UNGROUPED = -1;
    public static final long TYPE_MOOC_GROUP_UNGROUPED_STUDENT = -101;
    public static final long TYPE_MOOC_GROUP_UNGROUPED_TEACHER = -100;
    private long groupId;
    private String groupName;
    private long moocGroupId;
    public ArrayList<String> puids;
    private int stuNum;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.LessonGroup$a */
    public class C11251a implements Parcelable.Creator<LessonGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonGroup createFromParcel(Parcel in2) {
            return new LessonGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonGroup[] newArray(int size) {
            return new LessonGroup[size];
        }
    }

    public LessonGroup(long groupId, String groupName, int stuNum) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.stuNum = stuNum;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public long getMoocGroupId() {
        return this.moocGroupId;
    }

    public int getStuNum() {
        return this.stuNum;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setMoocGroupId(long moocGroupId) {
        this.moocGroupId = moocGroupId;
    }

    public void setStuNum(int stuNum) {
        this.stuNum = stuNum;
    }

    public String toString() {
        return "LessonGroup{groupName='" + this.groupName + "', stuNum=" + this.stuNum + ", groupId='" + this.groupId + "', moocGroupId='" + this.moocGroupId + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.groupName);
        dest.writeInt(this.stuNum);
        dest.writeLong(this.groupId);
        dest.writeLong(this.moocGroupId);
    }

    public LessonGroup(Parcel in2) {
        this.groupName = in2.readString();
        this.stuNum = in2.readInt();
        this.groupId = in2.readLong();
        this.moocGroupId = in2.readLong();
    }
}
