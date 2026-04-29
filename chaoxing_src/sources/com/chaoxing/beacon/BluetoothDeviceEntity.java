package com.chaoxing.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BluetoothDeviceEntity implements Parcelable {
    public static final Parcelable.Creator<BluetoothDeviceEntity> CREATOR = new C6519a();
    private long addTime;
    private int battery;
    private boolean connectable;
    private String deviceId;
    private float distance;
    private boolean inRange;
    private String macAddress;
    private String major;
    private String minor;
    private String name;
    private String rssi;
    private String serviceData;
    private String txpower;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.beacon.BluetoothDeviceEntity$a */
    public class C6519a implements Parcelable.Creator<BluetoothDeviceEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothDeviceEntity createFromParcel(Parcel parcel) {
            return new BluetoothDeviceEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothDeviceEntity[] newArray(int i11) {
            return new BluetoothDeviceEntity[i11];
        }
    }

    public BluetoothDeviceEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothDeviceEntity(Parcel parcel) {
        this.uuid = parcel.readString();
        this.major = parcel.readString();
        this.minor = parcel.readString();
        this.name = parcel.readString();
        this.txpower = parcel.readString();
        this.deviceId = parcel.readString();
        this.rssi = parcel.readString();
        this.distance = parcel.readFloat();
        this.battery = parcel.readInt();
        this.inRange = parcel.readByte() != 0;
        this.connectable = parcel.readByte() != 0;
        this.macAddress = parcel.readString();
        this.serviceData = parcel.readString();
        this.addTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.macAddress, ((BluetoothDeviceEntity) obj).macAddress);
    }

    public long getAddTime() {
        return this.addTime;
    }

    public int getBattery() {
        return this.battery;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public float getDistance() {
        return this.distance;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getMajor() {
        return this.major;
    }

    public String getMinor() {
        return this.minor;
    }

    public String getName() {
        return this.name;
    }

    public String getRssi() {
        return this.rssi;
    }

    public String getServiceData() {
        return this.serviceData;
    }

    public String getTxpower() {
        return this.txpower;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return Objects.hash(this.macAddress);
    }

    public boolean isConnectable() {
        return this.connectable;
    }

    public boolean isInRange() {
        return this.inRange;
    }

    public void setAddTime(long j11) {
        this.addTime = j11;
    }

    public void setBattery(int i11) {
        this.battery = i11;
    }

    public void setConnectable(boolean z11) {
        this.connectable = z11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDistance(float f11) {
        this.distance = f11;
    }

    public void setInRange(boolean z11) {
        this.inRange = z11;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setMajor(String str) {
        this.major = str;
    }

    public void setMinor(String str) {
        this.minor = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRssi(String str) {
        this.rssi = str;
    }

    public void setServiceData(String str) {
        this.serviceData = str;
    }

    public void setTxpower(String str) {
        this.txpower = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.uuid);
        parcel.writeString(this.major);
        parcel.writeString(this.minor);
        parcel.writeString(this.name);
        parcel.writeString(this.txpower);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.rssi);
        parcel.writeFloat(this.distance);
        parcel.writeInt(this.battery);
        parcel.writeByte(this.inRange ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.connectable ? (byte) 1 : (byte) 0);
        parcel.writeString(this.macAddress);
        parcel.writeString(this.serviceData);
        parcel.writeLong(this.addTime);
    }
}
