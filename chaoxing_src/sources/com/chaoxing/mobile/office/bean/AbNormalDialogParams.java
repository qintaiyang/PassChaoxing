package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AbNormalDialogParams implements Parcelable {
    public static final Parcelable.Creator<AbNormalDialogParams> CREATOR = new C19930a();
    private boolean abnormalPunch;
    private BluetoothInfoBean bluetoothInfoBean;
    private String clockTime;
    private boolean laterPunch;
    private String location;
    private String picture;
    private String remark;
    private boolean viewRemark;
    private String wifiName;
    private boolean wifiPunch;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.AbNormalDialogParams$a */
    public class C19930a implements Parcelable.Creator<AbNormalDialogParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbNormalDialogParams createFromParcel(Parcel in2) {
            return new AbNormalDialogParams(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbNormalDialogParams[] newArray(int size) {
            return new AbNormalDialogParams[size];
        }
    }

    public AbNormalDialogParams() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AbNormalDialogParams(boolean laterPunch, boolean abnormalPunch) {
        this.laterPunch = laterPunch;
        this.abnormalPunch = abnormalPunch;
    }

    public BluetoothInfoBean getBluetoothInfoBean() {
        return this.bluetoothInfoBean;
    }

    public String getClockTime() {
        return this.clockTime;
    }

    public String getLocation() {
        return this.location;
    }

    public String getPicture() {
        return this.picture;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getWifiName() {
        return this.wifiName;
    }

    public boolean isAbnormalPunch() {
        return this.abnormalPunch;
    }

    public boolean isLaterPunch() {
        return this.laterPunch;
    }

    public boolean isViewRemark() {
        return this.viewRemark;
    }

    public boolean isWifiPunch() {
        return this.wifiPunch;
    }

    public void setAbnormalPunch(boolean abnormalPunch) {
        this.abnormalPunch = abnormalPunch;
    }

    public void setBluetoothInfoBean(BluetoothInfoBean bluetoothInfoBean) {
        this.bluetoothInfoBean = bluetoothInfoBean;
    }

    public void setClockTime(String clockTime) {
        this.clockTime = clockTime;
    }

    public void setLaterPunch(boolean laterPunch) {
        this.laterPunch = laterPunch;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setViewRemark(boolean viewRemark) {
        this.viewRemark = viewRemark;
    }

    public void setWifiName(String wifiName) {
        this.wifiName = wifiName;
    }

    public void setWifiPunch(boolean wifiPunch) {
        this.wifiPunch = wifiPunch;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.wifiName);
        parcel.writeString(this.clockTime);
        parcel.writeString(this.location);
        parcel.writeByte(this.abnormalPunch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.laterPunch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.viewRemark ? (byte) 1 : (byte) 0);
        parcel.writeString(this.remark);
        parcel.writeString(this.picture);
        parcel.writeByte(this.wifiPunch ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.bluetoothInfoBean, i11);
    }

    public AbNormalDialogParams(Parcel in2) {
        this.wifiName = in2.readString();
        this.clockTime = in2.readString();
        this.location = in2.readString();
        this.abnormalPunch = in2.readByte() != 0;
        this.laterPunch = in2.readByte() != 0;
        this.viewRemark = in2.readByte() != 0;
        this.remark = in2.readString();
        this.picture = in2.readString();
        this.wifiPunch = in2.readByte() != 0;
        this.bluetoothInfoBean = (BluetoothInfoBean) in2.readParcelable(BluetoothInfoBean.class.getClassLoader());
    }
}
