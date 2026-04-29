package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiBean implements Parcelable {
    public static final Parcelable.Creator<WiFiBean> CREATOR = new C19980a();
    private int deptId;

    /* renamed from: id */
    private int f73504id;
    private long insertTime;
    private String mac;
    private boolean select;
    private String uid;
    private long updateTime;
    private String wifi;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.WiFiBean$a */
    public class C19980a implements Parcelable.Creator<WiFiBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WiFiBean createFromParcel(Parcel in2) {
            return new WiFiBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiBean[] newArray(int size) {
            return new WiFiBean[size];
        }
    }

    public WiFiBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WiFiBean(Parcel in2) {
        this.wifi = in2.readString();
        this.mac = in2.readString();
        this.f73504id = in2.readInt();
        this.uid = in2.readString();
        this.insertTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.deptId = in2.readInt();
        this.select = in2.readByte() != 0;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public int getId() {
        return this.f73504id;
    }

    public long getInsertTime() {
        return this.insertTime;
    }

    public boolean getSelect() {
        return this.select;
    }

    public String getUid() {
        return this.uid;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public String getWifiMacAddress() {
        return (C26117w.m106865q(this.mac) || !this.mac.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) ? this.mac : this.mac.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, Constants.COLON_SEPARATOR);
    }

    public String getWifiMacAddressString() {
        return (C26117w.m106865q(this.mac) || !this.mac.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) ? (C26117w.m106865q(this.mac) || !this.mac.contains(Constants.COLON_SEPARATOR)) ? this.mac : this.mac.replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase() : this.mac.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
    }

    public String getWifiName() {
        return this.wifi;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setId(int id2) {
        this.f73504id = id2;
    }

    public void setInsertTime(long insertTime) {
        this.insertTime = insertTime;
    }

    public void setSelect(boolean select) {
        this.select = select;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setWifiMacAddress(String wifiMacAddress) {
        this.mac = wifiMacAddress;
    }

    public void setWifiName(String wifiName) {
        this.wifi = wifiName;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.wifi);
        parcel.writeString(this.mac);
        parcel.writeInt(this.f73504id);
        parcel.writeString(this.uid);
        parcel.writeLong(this.insertTime);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.deptId);
        parcel.writeByte(this.select ? (byte) 1 : (byte) 0);
    }
}
