package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceScheduleGroup implements Parcelable {
    public static final Parcelable.Creator<AttendanceScheduleGroup> CREATOR = new C19933a();
    private String breakEndTime;
    private String breakStartTime;
    private int deptId;
    private String endTime;
    private int facePunch;
    private String fourthEndTime;
    private String fourthStartTime;
    private String groupName;
    private int hasNoonBreak;

    /* renamed from: id */
    private int f73495id;
    private int index;
    private long inserttime;
    private String name;
    private long punchDate;
    private int punchStatus;
    private int rangeRestriction;
    private int scheduleNum;
    private String secondEndTime;
    private String secondStartTime;
    private String startTime;
    private String thirdEndTime;
    private String thirdStartTime;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.AttendanceScheduleGroup$a */
    public class C19933a implements Parcelable.Creator<AttendanceScheduleGroup> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttendanceScheduleGroup createFromParcel(Parcel in2) {
            return new AttendanceScheduleGroup(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttendanceScheduleGroup[] newArray(int size) {
            return new AttendanceScheduleGroup[size];
        }
    }

    public AttendanceScheduleGroup() {
        this.rangeRestriction = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AttendanceScheduleGroup) {
            return equalsName(this.name, ((AttendanceScheduleGroup) obj).getName());
        }
        return false;
    }

    public String getBreakEndTime() {
        return this.breakEndTime;
    }

    public String getBreakStartTime() {
        return this.breakStartTime;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public int getFacePunch() {
        return this.facePunch;
    }

    public String getFourthEndTime() {
        return this.fourthEndTime;
    }

    public String getFourthStartTime() {
        return this.fourthStartTime;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public int getHasNoonBreak() {
        return this.hasNoonBreak;
    }

    public int getId() {
        return this.f73495id;
    }

    public int getIndex() {
        return this.index;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getName() {
        return this.name;
    }

    public long getPunchDate() {
        return this.punchDate;
    }

    public int getPunchStatus() {
        return this.punchStatus;
    }

    public int getRangeRestriction() {
        return this.rangeRestriction;
    }

    public int getScheduleNum() {
        return this.scheduleNum;
    }

    public String getSecondEndTime() {
        return this.secondEndTime;
    }

    public String getSecondStartTime() {
        return this.secondStartTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getThirdEndTime() {
        return this.thirdEndTime;
    }

    public String getThirdStartTime() {
        return this.thirdStartTime;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public void setBreakEndTime(String breakEndTime) {
        this.breakEndTime = breakEndTime;
    }

    public void setBreakStartTime(String breakStartTime) {
        this.breakStartTime = breakStartTime;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setFacePunch(int facePunch) {
        this.facePunch = facePunch;
    }

    public void setFourthEndTime(String fourthEndTime) {
        this.fourthEndTime = fourthEndTime;
    }

    public void setFourthStartTime(String fourthStartTime) {
        this.fourthStartTime = fourthStartTime;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setHasNoonBreak(int hasNoonBreak) {
        this.hasNoonBreak = hasNoonBreak;
    }

    public void setId(int id2) {
        this.f73495id = id2;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPunchDate(long punchDate) {
        this.punchDate = punchDate;
    }

    public void setPunchStatus(int punchStatus) {
        this.punchStatus = punchStatus;
    }

    public void setRangeRestriction(int rangeRestriction) {
        this.rangeRestriction = rangeRestriction;
    }

    public void setScheduleNum(int scheduleNum) {
        this.scheduleNum = scheduleNum;
    }

    public void setSecondEndTime(String secondEndTime) {
        this.secondEndTime = secondEndTime;
    }

    public void setSecondStartTime(String secondStartTime) {
        this.secondStartTime = secondStartTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setThirdEndTime(String thirdEndTime) {
        this.thirdEndTime = thirdEndTime;
    }

    public void setThirdStartTime(String thirdStartTime) {
        this.thirdStartTime = thirdStartTime;
    }

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f73495id);
        dest.writeLong(this.inserttime);
        dest.writeString(this.name);
        dest.writeInt(this.punchStatus);
        dest.writeLong(this.updatetime);
        dest.writeInt(this.index);
        dest.writeLong(this.punchDate);
        dest.writeString(this.breakEndTime);
        dest.writeString(this.breakStartTime);
        dest.writeInt(this.deptId);
        dest.writeString(this.endTime);
        dest.writeString(this.startTime);
        dest.writeString(this.groupName);
        dest.writeInt(this.hasNoonBreak);
        dest.writeInt(this.scheduleNum);
        dest.writeString(this.secondEndTime);
        dest.writeString(this.secondStartTime);
        dest.writeString(this.thirdStartTime);
        dest.writeString(this.thirdEndTime);
        dest.writeInt(this.rangeRestriction);
        dest.writeInt(this.facePunch);
        dest.writeString(this.fourthStartTime);
        dest.writeString(this.fourthEndTime);
    }

    public AttendanceScheduleGroup(Parcel in2) {
        this.rangeRestriction = 1;
        this.f73495id = in2.readInt();
        this.inserttime = in2.readLong();
        this.name = in2.readString();
        this.punchStatus = in2.readInt();
        this.updatetime = in2.readLong();
        this.index = in2.readInt();
        this.punchDate = in2.readLong();
        this.breakEndTime = in2.readString();
        this.breakStartTime = in2.readString();
        this.deptId = in2.readInt();
        this.endTime = in2.readString();
        this.startTime = in2.readString();
        this.groupName = in2.readString();
        this.hasNoonBreak = in2.readInt();
        this.scheduleNum = in2.readInt();
        this.secondEndTime = in2.readString();
        this.secondStartTime = in2.readString();
        this.thirdStartTime = in2.readString();
        this.thirdEndTime = in2.readString();
        this.rangeRestriction = in2.readInt();
        this.facePunch = in2.readInt();
        this.fourthStartTime = in2.readString();
        this.fourthEndTime = in2.readString();
    }

    private boolean equalsName(String s12, String s22) {
        if (C26117w.m106867s(s12) && C26117w.m106867s(s22)) {
            return true;
        }
        if (!C26117w.m106867s(s12) && !C26117w.m106867s(s22) && s12.equalsIgnoreCase(s22)) {
            return true;
        }
        return false;
    }
}
