package com.chaoxing.mobile.conferencesw.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonGroupMember implements Parcelable {
    public static final Parcelable.Creator<LessonGroupMember> CREATOR = new C11253a();
    private long groupId;
    private int isLeader;
    private String name;
    private int stuNum;
    private String taskGroupName;
    private String uid;
    private String userAttendId;
    private String userName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.bean.LessonGroupMember$a */
    public class C11253a implements Parcelable.Creator<LessonGroupMember> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LessonGroupMember createFromParcel(Parcel in2) {
            return new LessonGroupMember(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LessonGroupMember[] newArray(int size) {
            return new LessonGroupMember[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getGroupId() {
        return this.groupId;
    }

    public int getIsLeader() {
        return this.isLeader;
    }

    public String getName() {
        return this.name;
    }

    public int getStuNum() {
        return this.stuNum;
    }

    public String getTaskGroupName() {
        return this.taskGroupName;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUserAttendId() {
        return this.userAttendId;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setGroupId(long groupId) {
        this.groupId = groupId;
    }

    public void setIsLeader(int isLeader) {
        this.isLeader = isLeader;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStuNum(int stuNum) {
        this.stuNum = stuNum;
    }

    public void setTaskGroupName(String taskGroupName) {
        this.taskGroupName = taskGroupName;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserAttendId(String userAttendId) {
        this.userAttendId = userAttendId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String toString() {
        return "LessonGroupMember{uid='" + this.uid + "', taskGroupName='" + this.taskGroupName + "', userAttendId='" + this.userAttendId + "', stuNum=" + this.stuNum + ", isLeader=" + this.isLeader + ", groupId='" + this.groupId + "', name='" + this.name + "', userName='" + this.userName + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.uid);
        dest.writeString(this.taskGroupName);
        dest.writeString(this.userAttendId);
        dest.writeInt(this.stuNum);
        dest.writeInt(this.isLeader);
        dest.writeLong(this.groupId);
        dest.writeString(this.name);
        dest.writeString(this.userName);
    }

    public LessonGroupMember(Parcel in2) {
        this.uid = in2.readString();
        this.taskGroupName = in2.readString();
        this.userAttendId = in2.readString();
        this.stuNum = in2.readInt();
        this.isLeader = in2.readInt();
        this.groupId = in2.readLong();
        this.name = in2.readString();
        this.userName = in2.readString();
    }
}
