package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.C1345e;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PunchRecord implements Parcelable {
    public static final Parcelable.Creator<PunchRecord> CREATOR = new C19969a();
    private int abnormalPunchTime;
    private int automatic;
    private String bluetoothMac;
    private String bluetoothName;
    private String breakEndTime;
    private String breakStartTime;
    private String clockinAddress;
    private long clockinDate;
    private String clockinLngLat;
    private int code;
    private String datetime;
    private String deptId;
    private String device;
    private int duty;
    private String enc;
    private String endTime;
    private String facePicture;
    private int hasNoonBreak;
    private boolean hideNode;

    /* renamed from: id */
    private int f73502id;
    private long inserttime;
    private String msign;
    private boolean needToPunch;
    private String objectId;
    private String picture;
    private int punchBeforeTime;
    private int punchGroupId;
    private PunchLimitTimeBean punchLimitTimeBean;
    private String punchName;
    private List<PunchNameBean> punchNameList;
    private int punchResult;
    private String punchSchedule;
    private String punchTimeStr;
    private int punchValidType;
    private int rate;
    private String remark;
    private String secondEndTime;
    private String secondStartTime;
    private int seq;
    private String settingTime;
    private String sign;
    private String startTime;
    private int status;
    private String thirdEndTime;
    private String thirdStartTime;
    private String uid;
    private String uname;
    private long updatetime;
    private int valid;
    private String wifiMac;
    private String wifiName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.PunchRecord$a */
    public class C19969a implements Parcelable.Creator<PunchRecord> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PunchRecord createFromParcel(Parcel in2) {
            return new PunchRecord(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PunchRecord[] newArray(int size) {
            return new PunchRecord[size];
        }
    }

    public PunchRecord() {
        this.sign = "officeApp";
        this.status = -1;
        this.punchTimeStr = "";
        this.needToPunch = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAbnormalPunchTime() {
        return this.abnormalPunchTime;
    }

    public int getAutomatic() {
        return this.automatic;
    }

    public String getBluetoothMac() {
        return this.bluetoothMac;
    }

    public String getBluetoothName() {
        return this.bluetoothName;
    }

    public String getBreakEndTime() {
        return this.breakEndTime;
    }

    public String getBreakStartTime() {
        return this.breakStartTime;
    }

    public String getClockinAddress() {
        return this.clockinAddress;
    }

    public long getClockinDate() {
        return this.clockinDate;
    }

    public String getClockinLngLat() {
        return this.clockinLngLat;
    }

    public int getCode() {
        return this.code;
    }

    public String getDatetime() {
        return this.datetime;
    }

    public String getDeptId() {
        return this.deptId;
    }

    public String getDevice() {
        return this.device;
    }

    public int getDuty() {
        return this.duty;
    }

    public String getEnc() {
        return this.enc;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getFacePicture() {
        return this.facePicture;
    }

    public int getHasNoonBreak() {
        return this.hasNoonBreak;
    }

    public int getId() {
        return this.f73502id;
    }

    public long getInserttime() {
        return this.inserttime;
    }

    public String getMsign() {
        return this.msign;
    }

    public String getObjectId() {
        return this.objectId;
    }

    public String getPicture() {
        return this.picture;
    }

    public int getPunchBeforeTime() {
        return this.punchBeforeTime;
    }

    public int getPunchGroupId() {
        return this.punchGroupId;
    }

    public PunchLimitTimeBean getPunchLimitTimeBean() {
        if (C1345e.m1797a(this.punchLimitTimeBean)) {
            this.punchLimitTimeBean = new PunchLimitTimeBean();
        }
        return this.punchLimitTimeBean;
    }

    public String getPunchName() {
        return this.punchName;
    }

    public List<PunchNameBean> getPunchNameList() {
        return this.punchNameList;
    }

    public int getPunchResult() {
        return this.punchResult;
    }

    public String getPunchSchedule() {
        return this.punchSchedule;
    }

    public String[] getPunchTimeArray() {
        return this.punchTimeStr.split(",");
    }

    public String getPunchTimeStr() {
        return this.punchTimeStr;
    }

    public int getPunchValidType() {
        return this.punchValidType;
    }

    public int getRate() {
        return this.rate;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getSecondEndTime() {
        return this.secondEndTime;
    }

    public String getSecondStartTime() {
        return this.secondStartTime;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getSettingTime() {
        return this.settingTime;
    }

    public String getSign() {
        return this.sign;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public int getStatus() {
        return this.status;
    }

    public String getThirdEndTime() {
        return this.thirdEndTime;
    }

    public String getThirdStartTime() {
        return this.thirdStartTime;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public long getUpdatetime() {
        return this.updatetime;
    }

    public int getValid() {
        return this.valid;
    }

    public String getWifiMac() {
        return this.wifiMac;
    }

    public String getWifiName() {
        return this.wifiName;
    }

    public boolean isHideNode() {
        return this.hideNode;
    }

    public boolean isNeedToPunch() {
        return this.needToPunch;
    }

    public void setAbnormalPunchTime(int abnormalPunchTime) {
        this.abnormalPunchTime = abnormalPunchTime;
    }

    public void setAutomatic(int automatic) {
        this.automatic = automatic;
    }

    public void setBluetoothMac(String bluetoothMac) {
        this.bluetoothMac = bluetoothMac;
    }

    public void setBluetoothName(String bluetoothName) {
        this.bluetoothName = bluetoothName;
    }

    public void setBreakEndTime(String breakEndTime) {
        this.breakEndTime = breakEndTime;
    }

    public void setBreakStartTime(String breakStartTime) {
        this.breakStartTime = breakStartTime;
    }

    public void setClockinAddress(String clockinAddress) {
        this.clockinAddress = clockinAddress;
    }

    public void setClockinDate(long clockinDate) {
        this.clockinDate = clockinDate;
    }

    public void setClockinLngLat(String clockinLngLat) {
        this.clockinLngLat = clockinLngLat;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setDatetime(String datetime) {
        this.datetime = datetime;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setDuty(int duty) {
        this.duty = duty;
    }

    public void setEnc(String enc) {
        this.enc = enc;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setFacePicture(String facePicture) {
        this.facePicture = facePicture;
    }

    public void setHasNoonBreak(int hasNoonBreak) {
        this.hasNoonBreak = hasNoonBreak;
    }

    public void setHideNode(boolean hideNode) {
        this.hideNode = hideNode;
    }

    public void setId(int id2) {
        this.f73502id = id2;
    }

    public void setInserttime(long inserttime) {
        this.inserttime = inserttime;
    }

    public void setMsign(String msign) {
        this.msign = msign;
    }

    public void setNeedToPunch(boolean needToPunch) {
        this.needToPunch = needToPunch;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public void setPunchBeforeTime(int punchBeforeTime) {
        this.punchBeforeTime = punchBeforeTime;
    }

    public void setPunchGroupId(int punchGroupId) {
        this.punchGroupId = punchGroupId;
    }

    public void setPunchLimitTimeBean(PunchLimitTimeBean punchLimitTimeBean) {
        this.punchLimitTimeBean = punchLimitTimeBean;
    }

    public void setPunchName(String punchName) {
        this.punchName = punchName;
    }

    public void setPunchNameList(List<PunchNameBean> punchNameList) {
        this.punchNameList = punchNameList;
    }

    public void setPunchResult(int punchResult) {
        this.punchResult = punchResult;
    }

    public void setPunchSchedule(String punchSchedule) {
        this.punchSchedule = punchSchedule;
    }

    public void setPunchTimeStr(String punchTimeStr) {
        this.punchTimeStr = punchTimeStr;
    }

    public void setPunchValidType(int punchValidType) {
        this.punchValidType = punchValidType;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setSecondEndTime(String secondEndTime) {
        this.secondEndTime = secondEndTime;
    }

    public void setSecondStartTime(String secondStartTime) {
        this.secondStartTime = secondStartTime;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setSettingTime(String settingTime) {
        this.settingTime = settingTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setThirdEndTime(String thirdEndTime) {
        this.thirdEndTime = thirdEndTime;
    }

    public void setThirdStartTime(String thirdStartTime) {
        this.thirdStartTime = thirdStartTime;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public void setUpdatetime(long updatetime) {
        this.updatetime = updatetime;
    }

    public void setValid(int valid) {
        this.valid = valid;
    }

    public void setWifiMac(String wifiMac) {
        this.wifiMac = wifiMac;
    }

    public void setWifiName(String wifiName) {
        this.wifiName = wifiName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uname);
        parcel.writeString(this.remark);
        parcel.writeString(this.clockinAddress);
        parcel.writeLong(this.clockinDate);
        parcel.writeString(this.clockinLngLat);
        parcel.writeInt(this.f73502id);
        parcel.writeLong(this.inserttime);
        parcel.writeLong(this.updatetime);
        parcel.writeString(this.deptId);
        parcel.writeString(this.wifiMac);
        parcel.writeString(this.wifiName);
        parcel.writeString(this.uid);
        parcel.writeString(this.datetime);
        parcel.writeInt(this.rate);
        parcel.writeInt(this.duty);
        parcel.writeString(this.device);
        parcel.writeString(this.msign);
        parcel.writeInt(this.automatic);
        parcel.writeString(this.objectId);
        parcel.writeString(this.enc);
        parcel.writeString(this.sign);
        parcel.writeInt(this.code);
        parcel.writeString(this.settingTime);
        parcel.writeInt(this.status);
        parcel.writeInt(this.punchBeforeTime);
        parcel.writeInt(this.seq);
        parcel.writeInt(this.valid);
        parcel.writeString(this.picture);
        parcel.writeInt(this.punchResult);
        parcel.writeInt(this.abnormalPunchTime);
        parcel.writeString(this.punchSchedule);
        parcel.writeInt(this.punchGroupId);
        parcel.writeString(this.startTime);
        parcel.writeString(this.endTime);
        parcel.writeString(this.secondEndTime);
        parcel.writeString(this.secondStartTime);
        parcel.writeString(this.thirdEndTime);
        parcel.writeString(this.thirdStartTime);
        parcel.writeString(this.breakEndTime);
        parcel.writeString(this.breakStartTime);
        parcel.writeInt(this.hasNoonBreak);
        parcel.writeString(this.punchTimeStr);
        parcel.writeString(this.facePicture);
        parcel.writeString(this.punchName);
        parcel.writeTypedList(this.punchNameList);
        parcel.writeParcelable(this.punchLimitTimeBean, i11);
        parcel.writeByte(this.needToPunch ? (byte) 1 : (byte) 0);
        parcel.writeString(this.bluetoothMac);
        parcel.writeString(this.bluetoothName);
        parcel.writeInt(this.punchValidType);
        parcel.writeByte(this.hideNode ? (byte) 1 : (byte) 0);
    }

    public PunchRecord(Parcel in2) {
        this.sign = "officeApp";
        this.status = -1;
        this.punchTimeStr = "";
        this.needToPunch = true;
        this.uname = in2.readString();
        this.remark = in2.readString();
        this.clockinAddress = in2.readString();
        this.clockinDate = in2.readLong();
        this.clockinLngLat = in2.readString();
        this.f73502id = in2.readInt();
        this.inserttime = in2.readLong();
        this.updatetime = in2.readLong();
        this.deptId = in2.readString();
        this.wifiMac = in2.readString();
        this.wifiName = in2.readString();
        this.uid = in2.readString();
        this.datetime = in2.readString();
        this.rate = in2.readInt();
        this.duty = in2.readInt();
        this.device = in2.readString();
        this.msign = in2.readString();
        this.automatic = in2.readInt();
        this.objectId = in2.readString();
        this.enc = in2.readString();
        this.sign = in2.readString();
        this.code = in2.readInt();
        this.settingTime = in2.readString();
        this.status = in2.readInt();
        this.punchBeforeTime = in2.readInt();
        this.seq = in2.readInt();
        this.valid = in2.readInt();
        this.picture = in2.readString();
        this.punchResult = in2.readInt();
        this.abnormalPunchTime = in2.readInt();
        this.punchSchedule = in2.readString();
        this.punchGroupId = in2.readInt();
        this.startTime = in2.readString();
        this.endTime = in2.readString();
        this.secondEndTime = in2.readString();
        this.secondStartTime = in2.readString();
        this.thirdEndTime = in2.readString();
        this.thirdStartTime = in2.readString();
        this.breakEndTime = in2.readString();
        this.breakStartTime = in2.readString();
        this.hasNoonBreak = in2.readInt();
        this.punchTimeStr = in2.readString();
        this.facePicture = in2.readString();
        this.punchName = in2.readString();
        this.punchNameList = in2.createTypedArrayList(PunchNameBean.CREATOR);
        this.punchLimitTimeBean = (PunchLimitTimeBean) in2.readParcelable(PunchLimitTimeBean.class.getClassLoader());
        this.needToPunch = in2.readByte() != 0;
        this.bluetoothMac = in2.readString();
        this.bluetoothName = in2.readString();
        this.punchValidType = in2.readInt();
        this.hideNode = in2.readByte() != 0;
    }
}
