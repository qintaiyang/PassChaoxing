package com.landicorp.robert.comm.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.robert.comm.api.CommunicationManagerBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new Parcelable.Creator<DeviceInfo>() { // from class: com.landicorp.robert.comm.api.DeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo createFromParcel(Parcel parcel) {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setDevChannel((CommunicationManagerBase.DeviceCommunicationChannel) parcel.readSerializable());
            deviceInfo.setName(parcel.readString());
            deviceInfo.setIdentifier(parcel.readString());
            return deviceInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceInfo[] newArray(int i11) {
            return new DeviceInfo[i11];
        }
    };
    private CommunicationManagerBase.DeviceCommunicationChannel mDevChannel = null;
    private String mName = null;
    private String mIdentifier = null;
    private boolean mBtPairedStatus = false;
    private int mRSSI = 0;
    private byte[] mScanRecord = null;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean getBtPairedStatus() {
        return this.mBtPairedStatus;
    }

    public CommunicationManagerBase.DeviceCommunicationChannel getDevChannel() {
        return this.mDevChannel;
    }

    public String getIdentifier() {
        return this.mIdentifier;
    }

    public String getName() {
        return this.mName;
    }

    public int getRSSI() {
        return this.mRSSI;
    }

    public byte[] getScanRecord() {
        return this.mScanRecord;
    }

    public void setBtPairedStatus(boolean z11) {
        this.mBtPairedStatus = z11;
    }

    public void setDevChannel(CommunicationManagerBase.DeviceCommunicationChannel deviceCommunicationChannel) {
        this.mDevChannel = deviceCommunicationChannel;
    }

    public void setIdentifier(String str) {
        this.mIdentifier = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setRSSI(int i11) {
        this.mRSSI = i11;
    }

    public void setScanRecord(byte[] bArr) {
        this.mScanRecord = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeSerializable(this.mDevChannel);
        parcel.writeString(this.mName);
        parcel.writeString(this.mIdentifier);
    }
}
