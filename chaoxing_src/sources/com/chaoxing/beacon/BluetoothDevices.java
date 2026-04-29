package com.chaoxing.beacon;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BluetoothDevices implements Parcelable {
    public static final Parcelable.Creator<BluetoothDevices> CREATOR = new C6520a();
    private String macAddress;
    private String name;
    private String uuid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.beacon.BluetoothDevices$a */
    public class C6520a implements Parcelable.Creator<BluetoothDevices> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothDevices createFromParcel(Parcel parcel) {
            return new BluetoothDevices(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothDevices[] newArray(int i11) {
            return new BluetoothDevices[i11];
        }
    }

    private BluetoothDevices() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothDevices(Parcel parcel) {
        this.macAddress = parcel.readString();
        this.name = parcel.readString();
        this.uuid = parcel.readString();
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getName() {
        return this.name;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setMacAddress(String str) {
        this.macAddress = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.macAddress);
        parcel.writeString(this.name);
        parcel.writeString(this.uuid);
    }
}
