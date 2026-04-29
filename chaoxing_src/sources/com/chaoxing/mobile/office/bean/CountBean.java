package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CountBean implements Parcelable {
    public static final Parcelable.Creator<CountBean> CREATOR = new C19940a();
    private int attendCount;
    private int clockInCount;
    private int clockOutCount;
    private int earlyCount;
    private String endName;
    private int goOutCount;
    private int lateCount;
    private int leaveCount;
    private int noAttendCount;
    private int overtimeCount;
    private int punchCount;
    private List<CountBean> schedules;
    private String startName;
    private int totalUserCount;
    private String unPunch;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.CountBean$a */
    public class C19940a implements Parcelable.Creator<CountBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CountBean createFromParcel(Parcel in2) {
            return new CountBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CountBean[] newArray(int size) {
            return new CountBean[size];
        }
    }

    public CountBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CountBean(Parcel in2) {
        this.earlyCount = in2.readInt();
        this.leaveCount = in2.readInt();
        this.totalUserCount = in2.readInt();
        this.lateCount = in2.readInt();
        this.goOutCount = in2.readInt();
        this.overtimeCount = in2.readInt();
        this.noAttendCount = in2.readInt();
        this.clockInCount = in2.readInt();
        this.clockOutCount = in2.readInt();
        this.punchCount = in2.readInt();
        this.attendCount = in2.readInt();
        this.unPunch = in2.readString();
        this.startName = in2.readString();
        this.endName = in2.readString();
        this.schedules = in2.createTypedArrayList(CREATOR);
    }

    public int getAttendCount() {
        return this.attendCount;
    }

    public int getClockInCount() {
        return this.clockInCount;
    }

    public int getClockOutCount() {
        return this.clockOutCount;
    }

    public int getEarlyCount() {
        return this.earlyCount;
    }

    public String getEndName() {
        return this.endName;
    }

    public int getGoOutCount() {
        return this.goOutCount;
    }

    public int getLateCount() {
        return this.lateCount;
    }

    public int getLeaveCount() {
        return this.leaveCount;
    }

    public int getNoAttendCount() {
        return this.noAttendCount;
    }

    public int getOvertimeCount() {
        return this.overtimeCount;
    }

    public int getPunchCount() {
        return this.punchCount;
    }

    public List<CountBean> getSchedules() {
        return this.schedules;
    }

    public String getStartName() {
        return this.startName;
    }

    public int getTotalUserCount() {
        return this.totalUserCount;
    }

    public String getUnPunch() {
        return this.unPunch;
    }

    public void setAttendCount(int attendCount) {
        this.attendCount = attendCount;
    }

    public void setClockInCount(int clockInCount) {
        this.clockInCount = clockInCount;
    }

    public void setClockOutCount(int clockOutCount) {
        this.clockOutCount = clockOutCount;
    }

    public void setEarlyCount(int earlyCount) {
        this.earlyCount = earlyCount;
    }

    public void setEndName(String endName) {
        this.endName = endName;
    }

    public void setGoOutCount(int goOutCount) {
        this.goOutCount = goOutCount;
    }

    public void setLateCount(int lateCount) {
        this.lateCount = lateCount;
    }

    public void setLeaveCount(int leaveCount) {
        this.leaveCount = leaveCount;
    }

    public void setNoAttendCount(int noAttendCount) {
        this.noAttendCount = noAttendCount;
    }

    public void setOvertimeCount(int overtimeCount) {
        this.overtimeCount = overtimeCount;
    }

    public void setPunchCount(int punchCount) {
        this.punchCount = punchCount;
    }

    public void setSchedules(List<CountBean> schedules) {
        this.schedules = schedules;
    }

    public void setStartName(String startName) {
        this.startName = startName;
    }

    public void setTotalUserCount(int totalUserCount) {
        this.totalUserCount = totalUserCount;
    }

    public void setUnPunch(String unPunch) {
        this.unPunch = unPunch;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.earlyCount);
        dest.writeInt(this.leaveCount);
        dest.writeInt(this.totalUserCount);
        dest.writeInt(this.lateCount);
        dest.writeInt(this.goOutCount);
        dest.writeInt(this.overtimeCount);
        dest.writeInt(this.noAttendCount);
        dest.writeInt(this.clockInCount);
        dest.writeInt(this.clockOutCount);
        dest.writeInt(this.punchCount);
        dest.writeInt(this.attendCount);
        dest.writeString(this.unPunch);
        dest.writeString(this.startName);
        dest.writeString(this.endName);
        dest.writeTypedList(this.schedules);
    }
}
