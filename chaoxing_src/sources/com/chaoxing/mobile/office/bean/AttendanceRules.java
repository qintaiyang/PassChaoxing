package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceRules implements Parcelable {
    public static final Parcelable.Creator<AttendanceRules> CREATOR = new C19932a();
    private List<BluetoothInfoBean> bluetoothList;
    private int bluetoothOpen;
    private String breakEndTime;
    private String breakStartTime;
    private int deptId;
    private int detectCheatOpen;
    private String endTime;
    private int faceMatchActionNum;
    private int faceMatchType;
    private int facePunch;
    private String flexiblePunchSet;
    private int groupId;
    private int hasNoonBreak;

    /* renamed from: id */
    private int f73494id;
    private long inserttime;
    private String name;
    private int normalPunchCanRemark;
    private int punchBeforeTime;
    private int punchCountStatus;
    private List<PunchNameBean> punchNameList;
    private List<PunchOnOffBean> punchOnOff;
    private List<PunchLimitTimeBean> punchOnOffTimeList;
    private int punchShowStatus;
    private String punchTimeStr;
    private int rangeRestriction;
    private int scheduleNum;
    private String secondEndTime;
    private String secondStartTime;
    private String startTime;
    private String thirdEndTime;
    private String thirdStartTime;
    private long updatetime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.AttendanceRules$a */
    public class C19932a implements Parcelable.Creator<AttendanceRules> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttendanceRules createFromParcel(Parcel in2) {
            return new AttendanceRules(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttendanceRules[] newArray(int size) {
            return new AttendanceRules[size];
        }
    }

    public AttendanceRules() {
        this.punchTimeStr = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<BluetoothInfoBean> getBluetoothList() {
        return this.bluetoothList;
    }

    public int getBluetoothOpen() {
        return this.bluetoothOpen;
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

    public int getDetectCheatOpen() {
        return this.detectCheatOpen;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public int getFaceMatchActionNum() {
        return this.faceMatchActionNum;
    }

    public int getFaceMatchType() {
        return this.faceMatchType;
    }

    public int getFacePunch() {
        return this.facePunch;
    }

    public String getFlexiblePunchSet() {
        return this.flexiblePunchSet;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public int getHasNoonBreak() {
        return this.hasNoonBreak;
    }

    public int getId() {
        return this.f73494id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getName() {
        return this.name;
    }

    public int getNormalPunchCanRemark() {
        return this.normalPunchCanRemark;
    }

    public int getPunchBeforeTime() {
        return this.punchBeforeTime;
    }

    public int getPunchCountStatus() {
        return this.punchCountStatus;
    }

    public List<PunchNameBean> getPunchNameList() {
        return this.punchNameList;
    }

    public List<PunchOnOffBean> getPunchOnOff() {
        return this.punchOnOff;
    }

    public List<PunchLimitTimeBean> getPunchOnOffTimeList() {
        return this.punchOnOffTimeList;
    }

    public int getPunchShowStatus() {
        return this.punchShowStatus;
    }

    public String[] getPunchTimeArray() {
        return this.punchTimeStr.split(",");
    }

    public String getPunchTimeStr() {
        return this.punchTimeStr;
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

    public void setBluetoothList(List<BluetoothInfoBean> bluetoothList) {
        this.bluetoothList = bluetoothList;
    }

    public void setBluetoothOpen(int bluetoothOpen) {
        this.bluetoothOpen = bluetoothOpen;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setDetectCheatOpen(int detectCheatOpen) {
        this.detectCheatOpen = detectCheatOpen;
    }

    public void setFaceMatchActionNum(int faceMatchActionNum) {
        this.faceMatchActionNum = faceMatchActionNum;
    }

    public void setFaceMatchType(int faceMatchType) {
        this.faceMatchType = faceMatchType;
    }

    public void setFacePunch(int facePunch) {
        this.facePunch = facePunch;
    }

    public void setFlexiblePunchSet(String flexiblePunchSet) {
        this.flexiblePunchSet = flexiblePunchSet;
    }

    public void setId(int id2) {
        this.f73494id = id2;
    }

    public void setNormalPunchCanRemark(int normalPunchCanRemark) {
        this.normalPunchCanRemark = normalPunchCanRemark;
    }

    public void setPunchNameList(List<PunchNameBean> punchNameList) {
        this.punchNameList = punchNameList;
    }

    public void setPunchOnOff(List<PunchOnOffBean> punchOnOff) {
        this.punchOnOff = punchOnOff;
    }

    public void setPunchOnOffTimeList(List<PunchLimitTimeBean> punchOnOffTimeList) {
        this.punchOnOffTimeList = punchOnOffTimeList;
    }

    public void setRangeRestriction(int rangeRestriction) {
        this.rangeRestriction = rangeRestriction;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.breakEndTime);
        dest.writeString(this.breakStartTime);
        dest.writeInt(this.deptId);
        dest.writeString(this.endTime);
        dest.writeInt(this.hasNoonBreak);
        dest.writeInt(this.f73494id);
        dest.writeLong(this.inserttime);
        dest.writeString(this.name);
        dest.writeInt(this.punchBeforeTime);
        dest.writeInt(this.punchCountStatus);
        dest.writeInt(this.punchShowStatus);
        dest.writeInt(this.scheduleNum);
        dest.writeString(this.secondEndTime);
        dest.writeString(this.secondStartTime);
        dest.writeString(this.startTime);
        dest.writeLong(this.updatetime);
        dest.writeString(this.thirdEndTime);
        dest.writeString(this.thirdStartTime);
        dest.writeInt(this.groupId);
        dest.writeInt(this.rangeRestriction);
        dest.writeString(this.punchTimeStr);
        dest.writeInt(this.facePunch);
        dest.writeString(this.flexiblePunchSet);
        dest.writeTypedList(this.punchNameList);
        dest.writeTypedList(this.punchOnOffTimeList);
        dest.writeTypedList(this.punchOnOff);
        dest.writeInt(this.bluetoothOpen);
        dest.writeTypedList(this.bluetoothList);
        dest.writeInt(this.normalPunchCanRemark);
        dest.writeInt(this.faceMatchType);
        dest.writeInt(this.faceMatchActionNum);
        dest.writeInt(this.detectCheatOpen);
    }

    public AttendanceRules(int id2, String name) {
        this.punchTimeStr = "";
        this.f73494id = id2;
        this.name = name;
    }

    public AttendanceRules(Parcel in2) {
        this.punchTimeStr = "";
        this.breakEndTime = in2.readString();
        this.breakStartTime = in2.readString();
        this.deptId = in2.readInt();
        this.endTime = in2.readString();
        this.hasNoonBreak = in2.readInt();
        this.f73494id = in2.readInt();
        this.inserttime = in2.readLong();
        this.name = in2.readString();
        this.punchBeforeTime = in2.readInt();
        this.punchCountStatus = in2.readInt();
        this.punchShowStatus = in2.readInt();
        this.scheduleNum = in2.readInt();
        this.secondEndTime = in2.readString();
        this.secondStartTime = in2.readString();
        this.startTime = in2.readString();
        this.updatetime = in2.readLong();
        this.thirdEndTime = in2.readString();
        this.thirdStartTime = in2.readString();
        this.groupId = in2.readInt();
        this.rangeRestriction = in2.readInt();
        this.punchTimeStr = in2.readString();
        this.facePunch = in2.readInt();
        this.flexiblePunchSet = in2.readString();
        this.punchNameList = in2.createTypedArrayList(PunchNameBean.CREATOR);
        this.punchOnOffTimeList = in2.createTypedArrayList(PunchLimitTimeBean.CREATOR);
        this.punchOnOff = in2.createTypedArrayList(PunchOnOffBean.CREATOR);
        this.bluetoothOpen = in2.readInt();
        this.bluetoothList = in2.createTypedArrayList(BluetoothInfoBean.CREATOR);
        this.normalPunchCanRemark = in2.readInt();
        this.faceMatchType = in2.readInt();
        this.faceMatchActionNum = in2.readInt();
        this.detectCheatOpen = in2.readInt();
    }
}
