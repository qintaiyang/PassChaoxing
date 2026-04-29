package com.chaoxing.mobile.office.apiresponse;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.mobile.office.bean.AttendanceRules;
import com.chaoxing.mobile.office.bean.AttendanceScheduleGroup;
import com.chaoxing.mobile.office.bean.BluetoothInfoBean;
import com.chaoxing.mobile.office.bean.PunchLimitTimeBean;
import com.chaoxing.mobile.office.bean.PunchNameBean;
import com.chaoxing.mobile.office.bean.PunchOnOffBean;
import com.chaoxing.mobile.office.bean.UserGroupConfigEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttendanceRulesBean implements Parcelable {
    public static final Parcelable.Creator<AttendanceRulesBean> CREATOR = new C19834a();
    private final AttendanceRules attendSchedule;
    private final List<AttendanceScheduleGroup> attendScheduleGroup;
    private List<BluetoothInfoBean> bluetoothList;
    private int bluetoothOpen;
    private long currentTime;
    private int isAdminManager;
    private List<PunchNameBean> punchNameList;
    private List<PunchOnOffBean> punchOnOff;
    private List<PunchLimitTimeBean> punchOnOffTimeList;
    private final UserGroupConfigEntity userGroupConfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.apiresponse.AttendanceRulesBean$a */
    public class C19834a implements Parcelable.Creator<AttendanceRulesBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AttendanceRulesBean createFromParcel(Parcel in2) {
            return new AttendanceRulesBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AttendanceRulesBean[] newArray(int size) {
            return new AttendanceRulesBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AttendanceRules getAttendSchedule() {
        return this.attendSchedule;
    }

    public List<AttendanceScheduleGroup> getAttendScheduleGroup() {
        return this.attendScheduleGroup;
    }

    public List<BluetoothInfoBean> getBluetoothList() {
        return this.bluetoothList;
    }

    public Integer getBluetoothOpen() {
        return Integer.valueOf(this.bluetoothOpen);
    }

    public long getCurrentTime() {
        return this.currentTime;
    }

    public Integer getIsAdminManager() {
        return Integer.valueOf(this.isAdminManager);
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

    public UserGroupConfigEntity getUserGroupConfig() {
        return this.userGroupConfig;
    }

    public void setBluetoothList(List<BluetoothInfoBean> bluetoothList) {
        this.bluetoothList = bluetoothList;
    }

    public void setCurrentTime(long currentTime) {
        this.currentTime = currentTime;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.attendSchedule, flags);
        dest.writeTypedList(this.attendScheduleGroup);
        dest.writeLong(this.currentTime);
        dest.writeTypedList(this.punchNameList);
        dest.writeTypedList(this.punchOnOffTimeList);
        dest.writeTypedList(this.punchOnOff);
        dest.writeInt(this.bluetoothOpen);
        dest.writeInt(this.isAdminManager);
        dest.writeTypedList(this.bluetoothList);
        dest.writeParcelable(this.userGroupConfig, flags);
    }

    public AttendanceRulesBean(Parcel in2) {
        this.attendSchedule = (AttendanceRules) in2.readParcelable(AttendanceRules.class.getClassLoader());
        this.attendScheduleGroup = in2.createTypedArrayList(AttendanceScheduleGroup.CREATOR);
        this.currentTime = in2.readLong();
        this.punchNameList = in2.createTypedArrayList(PunchNameBean.CREATOR);
        this.punchOnOffTimeList = in2.createTypedArrayList(PunchLimitTimeBean.CREATOR);
        this.punchOnOff = in2.createTypedArrayList(PunchOnOffBean.CREATOR);
        this.bluetoothOpen = in2.readInt();
        this.isAdminManager = in2.readInt();
        this.bluetoothList = in2.createTypedArrayList(BluetoothInfoBean.CREATOR);
        this.userGroupConfig = (UserGroupConfigEntity) in2.readParcelable(UserGroupConfigEntity.class.getClassLoader());
    }

    public void setBluetoothOpen(Integer bluetoothOpen) {
        this.bluetoothOpen = bluetoothOpen.intValue();
    }

    public void setIsAdminManager(Integer isAdminManager) {
        this.isAdminManager = isAdminManager.intValue();
    }
}
