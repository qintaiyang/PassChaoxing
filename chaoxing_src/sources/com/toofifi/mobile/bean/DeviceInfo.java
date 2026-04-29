package com.toofifi.mobile.bean;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DeviceInfo implements Serializable {
    public int INI_PINCODE;
    public int PINCODE;
    public byte androidDeviceConnectTimeOut;
    public byte compatibleId;
    public String devname;

    /* renamed from: ip */
    public String f116086ip;
    public int isSupportAuth;
    public byte isUsePinCode;
    public byte[] pincodeBytes;
    public int protocolConfig;
    public byte receiverConfig;
    public byte receiverType;
    public long responseTime;
    public int sortFlag;

    public DeviceInfo() {
    }

    public DeviceInfo(String str, long j11) {
        this.f116086ip = str;
        this.responseTime = j11;
        this.devname = null;
        this.isUsePinCode = (byte) 0;
        this.receiverConfig = (byte) 0;
        this.INI_PINCODE = 1;
        this.PINCODE = 1;
        this.receiverType = (byte) 0;
        this.compatibleId = (byte) 0;
        this.androidDeviceConnectTimeOut = (byte) 0;
        this.protocolConfig = 0;
    }

    public String toString() {
        return "DeviceInfo{ip='" + this.f116086ip + "', responseTime=" + this.responseTime + ", devname='" + this.devname + "', isUsePinCode=" + ((int) this.isUsePinCode) + ", receiverConfig=" + ((int) this.receiverConfig) + ", INI_PINCODE=" + this.INI_PINCODE + ", PINCODE=" + this.PINCODE + ", receiverType=" + ((int) this.receiverType) + ", compatibleId=" + ((int) this.compatibleId) + ", protocolConfig=" + this.protocolConfig + ", androidDeviceConnectTimeOut=" + ((int) this.androidDeviceConnectTimeOut) + '}';
    }
}
