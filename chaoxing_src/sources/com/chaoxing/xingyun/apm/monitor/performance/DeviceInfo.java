package com.chaoxing.xingyun.apm.monitor.performance;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new C25189a();
    private String deviceId;
    private boolean isRoot;
    private String model;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.monitor.performance.DeviceInfo$a */
    public class C25189a implements Parcelable.Creator<DeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfo createFromParcel(Parcel in2) {
            return new DeviceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    }

    public DeviceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeviceInfo(Parcel in2) {
        this.deviceId = in2.readString();
        this.model = in2.readString();
        this.isRoot = in2.readByte() != 0;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getModel() {
        return this.model;
    }

    public boolean isRoot() {
        return this.isRoot;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRoot(boolean root) {
        this.isRoot = root;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.deviceId);
        parcel.writeString(this.model);
        parcel.writeByte(this.isRoot ? (byte) 1 : (byte) 0);
    }
}
