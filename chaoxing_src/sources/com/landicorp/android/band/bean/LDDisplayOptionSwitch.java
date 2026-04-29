package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDDisplayOptionSwitch implements Parcelable {
    public static final Parcelable.Creator<LDDisplayOptionSwitch> CREATOR = new Parcelable.Creator<LDDisplayOptionSwitch>() { // from class: com.landicorp.android.band.bean.LDDisplayOptionSwitch.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDDisplayOptionSwitch createFromParcel(Parcel parcel) {
            return new LDDisplayOptionSwitch(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDDisplayOptionSwitch[] newArray(int i11) {
            return new LDDisplayOptionSwitch[i11];
        }
    };
    public boolean isEnableBatteryScreen;
    public boolean isEnableCalorieScreen;
    public boolean isEnableDistanceScreen;
    public boolean isEnableHeartRateScreen;
    public boolean isEnableRunningDistanceScreen;
    public boolean isEnableRunningHeartRateScreen;
    public boolean isEnableRunningScreen;
    public boolean isEnableRunningSpeedScreen;
    public boolean isEnableRunningStepScreen;
    public boolean isEnableSleepScreen;
    public boolean isEnableStepScreen;

    public LDDisplayOptionSwitch() {
    }

    private static boolean isBitSet(byte b11, int i11) {
        return (b11 & ((byte) (1 << (i11 - 1)))) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDDisplayOptionSwitch(Parcel parcel) {
        this.isEnableStepScreen = parcel.readByte() != 0;
        this.isEnableDistanceScreen = parcel.readByte() != 0;
        this.isEnableCalorieScreen = parcel.readByte() != 0;
        this.isEnableSleepScreen = parcel.readByte() != 0;
        this.isEnableBatteryScreen = parcel.readByte() != 0;
        this.isEnableRunningScreen = parcel.readByte() != 0;
        this.isEnableHeartRateScreen = parcel.readByte() != 0;
        this.isEnableRunningStepScreen = parcel.readByte() != 0;
        this.isEnableRunningSpeedScreen = parcel.readByte() != 0;
        this.isEnableRunningHeartRateScreen = parcel.readByte() != 0;
        this.isEnableRunningDistanceScreen = parcel.readByte() != 0;
    }

    public static LDDisplayOptionSwitch fromByte(byte b11, byte b12) {
        LDDisplayOptionSwitch lDDisplayOptionSwitch = new LDDisplayOptionSwitch();
        lDDisplayOptionSwitch.isEnableRunningScreen = isBitSet(b11, 1);
        lDDisplayOptionSwitch.isEnableBatteryScreen = isBitSet(b11, 2);
        lDDisplayOptionSwitch.isEnableSleepScreen = isBitSet(b11, 3);
        lDDisplayOptionSwitch.isEnableHeartRateScreen = isBitSet(b11, 4);
        lDDisplayOptionSwitch.isEnableCalorieScreen = isBitSet(b11, 5);
        lDDisplayOptionSwitch.isEnableDistanceScreen = isBitSet(b11, 6);
        lDDisplayOptionSwitch.isEnableStepScreen = isBitSet(b11, 7);
        lDDisplayOptionSwitch.isEnableRunningSpeedScreen = isBitSet(b12, 8);
        lDDisplayOptionSwitch.isEnableRunningHeartRateScreen = isBitSet(b12, 7);
        lDDisplayOptionSwitch.isEnableRunningStepScreen = isBitSet(b12, 6);
        lDDisplayOptionSwitch.isEnableRunningDistanceScreen = isBitSet(b12, 5);
        return lDDisplayOptionSwitch;
    }

    public byte normalScreen2Byte() {
        return (byte) (((byte) (((byte) (((byte) (((byte) (((byte) ((this.isEnableRunningScreen ? (byte) 1 : (byte) 0) | (this.isEnableBatteryScreen ? (byte) 2 : (byte) 0))) | (this.isEnableSleepScreen ? (byte) 4 : (byte) 0))) | (this.isEnableHeartRateScreen ? (byte) 8 : (byte) 0))) | (this.isEnableCalorieScreen ? (byte) 16 : (byte) 0))) | (this.isEnableDistanceScreen ? ISO7816.INS_VERIFY_20 : (byte) 0))) | (this.isEnableStepScreen ? InterfaceC3877j.a.f7832g0 : (byte) 0));
    }

    public byte runScreen2Byte() {
        byte b11 = (byte) (this.isEnableRunningSpeedScreen ? 128 : 0);
        boolean z11 = this.isEnableRunningHeartRateScreen;
        return (byte) (((byte) (((byte) (b11 | (z11 ? InterfaceC3877j.a.f7832g0 : (byte) 0))) | (z11 ? ISO7816.INS_VERIFY_20 : (byte) 0))) | (this.isEnableRunningDistanceScreen ? (byte) 16 : (byte) 0));
    }

    public String toString() {
        return "Step = " + this.isEnableStepScreen + "\nDistance = " + this.isEnableDistanceScreen + "\nCalorie= " + this.isEnableCalorieScreen + "\nSleep= " + this.isEnableSleepScreen + "\nBattery= " + this.isEnableBatteryScreen + "\nRunning= " + this.isEnableRunningScreen + "\nHeartRate= " + this.isEnableHeartRateScreen;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isEnableStepScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableDistanceScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableCalorieScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableSleepScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableBatteryScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRunningScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableHeartRateScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRunningStepScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRunningSpeedScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRunningHeartRateScreen ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRunningDistanceScreen ? (byte) 1 : (byte) 0);
    }
}
