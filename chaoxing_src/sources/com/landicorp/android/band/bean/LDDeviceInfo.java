package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDDeviceInfo implements Parcelable {
    public static final Parcelable.Creator<LDDeviceInfo> CREATOR = new Parcelable.Creator<LDDeviceInfo>() { // from class: com.landicorp.android.band.bean.LDDeviceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDDeviceInfo createFromParcel(Parcel parcel) {
            return new LDDeviceInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDDeviceInfo[] newArray(int i11) {
            return new LDDeviceInfo[i11];
        }
    };
    private String appVersion;
    private String bandAllocation;
    private String bandType;
    private String cardScriptVersion;
    private String csn;
    private LDDeviceCapability deviceCapability;
    private String firmwareVersion;
    private String ksn;
    private String prodAllocation;

    /* renamed from: sn */
    private String f108332sn;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LDDeviceCapability implements Parcelable {
        public static final Parcelable.Creator<LDDeviceCapability> CREATOR = new Parcelable.Creator<LDDeviceCapability>() { // from class: com.landicorp.android.band.bean.LDDeviceInfo.LDDeviceCapability.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDDeviceCapability createFromParcel(Parcel parcel) {
                return new LDDeviceCapability(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LDDeviceCapability[] newArray(int i11) {
                return new LDDeviceCapability[i11];
            }
        };
        private boolean isSupportBlueTooth;
        private boolean isSupportCallInRemind;
        private boolean isSupportDoubleNums;
        private boolean isSupportGsensor;
        private boolean isSupportHandUpRemind;
        private boolean isSupportHeart;
        private boolean isSupportLCD;
        private boolean isSupportLongSitRemind;
        private boolean isSupportLostRemind;
        private boolean isSupportMsgInRemind;
        private boolean isSupportRunningMode;
        private boolean isSupportSE;
        private boolean isSupportUSB;
        private boolean isSupportWeChatSport;

        public LDDeviceCapability() {
            this.isSupportBlueTooth = false;
            this.isSupportUSB = false;
            this.isSupportSE = false;
            this.isSupportLCD = false;
            this.isSupportHeart = false;
            this.isSupportGsensor = false;
            this.isSupportLongSitRemind = false;
            this.isSupportCallInRemind = false;
            this.isSupportMsgInRemind = false;
            this.isSupportHandUpRemind = false;
            this.isSupportLostRemind = false;
            this.isSupportWeChatSport = false;
            this.isSupportDoubleNums = false;
            this.isSupportRunningMode = false;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean isSupportBlueTooth() {
            return this.isSupportBlueTooth;
        }

        public boolean isSupportCallInRemind() {
            return this.isSupportCallInRemind;
        }

        public boolean isSupportDoubleNums() {
            return this.isSupportDoubleNums;
        }

        public boolean isSupportGsensor() {
            return this.isSupportGsensor;
        }

        public boolean isSupportHandUpRemind() {
            return this.isSupportHandUpRemind;
        }

        public boolean isSupportHeart() {
            return this.isSupportHeart;
        }

        public boolean isSupportLCD() {
            return this.isSupportLCD;
        }

        public boolean isSupportLongSitRemind() {
            return this.isSupportLongSitRemind;
        }

        public boolean isSupportLostRemind() {
            return this.isSupportLostRemind;
        }

        public boolean isSupportMsgInRemind() {
            return this.isSupportMsgInRemind;
        }

        public boolean isSupportRunningMode() {
            return this.isSupportRunningMode;
        }

        public boolean isSupportSE() {
            return this.isSupportSE;
        }

        public boolean isSupportUSB() {
            return this.isSupportUSB;
        }

        public boolean isSupportWeChatSport() {
            return this.isSupportWeChatSport;
        }

        public void setSupportBlueTooth(boolean z11) {
            this.isSupportBlueTooth = z11;
        }

        public void setSupportCallInRemind(boolean z11) {
            this.isSupportCallInRemind = z11;
        }

        public void setSupportDoubleNums(boolean z11) {
            this.isSupportDoubleNums = z11;
        }

        public void setSupportGsensor(boolean z11) {
            this.isSupportGsensor = z11;
        }

        public void setSupportHandUpRemind(boolean z11) {
            this.isSupportHandUpRemind = z11;
        }

        public void setSupportHeart(boolean z11) {
            this.isSupportHeart = z11;
        }

        public void setSupportLCD(boolean z11) {
            this.isSupportLCD = z11;
        }

        public void setSupportLongSitRemind(boolean z11) {
            this.isSupportLongSitRemind = z11;
        }

        public void setSupportLostRemind(boolean z11) {
            this.isSupportLostRemind = z11;
        }

        public void setSupportMsgInRemind(boolean z11) {
            this.isSupportMsgInRemind = z11;
        }

        public void setSupportRunningMode(boolean z11) {
            this.isSupportRunningMode = z11;
        }

        public void setSupportSE(boolean z11) {
            this.isSupportSE = z11;
        }

        public void setSupportUSB(boolean z11) {
            this.isSupportUSB = z11;
        }

        public void setSupportWeChatSport(boolean z11) {
            this.isSupportWeChatSport = z11;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeByte(this.isSupportBlueTooth ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportUSB ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportSE ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportLCD ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportHeart ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportGsensor ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportLongSitRemind ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportCallInRemind ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportMsgInRemind ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportHandUpRemind ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportLostRemind ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportWeChatSport ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportDoubleNums ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.isSupportRunningMode ? (byte) 1 : (byte) 0);
        }

        public LDDeviceCapability(Parcel parcel) {
            this.isSupportBlueTooth = parcel.readByte() != 0;
            this.isSupportUSB = parcel.readByte() != 0;
            this.isSupportSE = parcel.readByte() != 0;
            this.isSupportLCD = parcel.readByte() != 0;
            this.isSupportHeart = parcel.readByte() != 0;
            this.isSupportGsensor = parcel.readByte() != 0;
            this.isSupportLongSitRemind = parcel.readByte() != 0;
            this.isSupportCallInRemind = parcel.readByte() != 0;
            this.isSupportMsgInRemind = parcel.readByte() != 0;
            this.isSupportHandUpRemind = parcel.readByte() != 0;
            this.isSupportLostRemind = parcel.readByte() != 0;
            this.isSupportWeChatSport = parcel.readByte() != 0;
            this.isSupportDoubleNums = parcel.readByte() != 0;
            this.isSupportRunningMode = parcel.readByte() != 0;
        }
    }

    public LDDeviceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDDeviceInfo(Parcel parcel) {
        this.f108332sn = parcel.readString();
        this.appVersion = parcel.readString();
        this.prodAllocation = parcel.readString();
        this.firmwareVersion = parcel.readString();
        this.ksn = parcel.readString();
        this.csn = parcel.readString();
        this.cardScriptVersion = parcel.readString();
        this.bandAllocation = parcel.readString();
        this.bandType = parcel.readString();
        this.deviceCapability = (LDDeviceCapability) parcel.readParcelable(LDDeviceCapability.class.getClassLoader());
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getBandAllocation() {
        return this.bandAllocation;
    }

    public String getBandType() {
        return this.bandType;
    }

    public String getCardScriptVersion() {
        return this.cardScriptVersion;
    }

    public String getCsn() {
        return this.csn;
    }

    public LDDeviceCapability getDeviceCapability() {
        return this.deviceCapability;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getKsn() {
        return this.ksn;
    }

    public String getProdAllocation() {
        return this.prodAllocation;
    }

    public String getSn() {
        return this.f108332sn;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setBandAllocation(String str) {
        this.bandAllocation = str;
    }

    public void setBandType(String str) {
        this.bandType = str;
    }

    public void setCardScriptVersion(String str) {
        this.cardScriptVersion = str;
    }

    public void setCsn(String str) {
        this.csn = str;
    }

    public void setDeviceCapability(LDDeviceCapability lDDeviceCapability) {
        this.deviceCapability = lDDeviceCapability;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setKsn(String str) {
        this.ksn = str;
    }

    public void setProdAllocation(String str) {
        this.prodAllocation = str;
    }

    public void setSn(String str) {
        this.f108332sn = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f108332sn);
        parcel.writeString(this.appVersion);
        parcel.writeString(this.prodAllocation);
        parcel.writeString(this.firmwareVersion);
        parcel.writeString(this.ksn);
        parcel.writeString(this.csn);
        parcel.writeString(this.cardScriptVersion);
        parcel.writeString(this.bandAllocation);
        parcel.writeString(this.bandType);
        parcel.writeParcelable(this.deviceCapability, i11);
    }
}
