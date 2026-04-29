package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDReminderSwitch implements Parcelable {
    public static final Parcelable.Creator<LDReminderSwitch> CREATOR = new Parcelable.Creator<LDReminderSwitch>() { // from class: com.landicorp.android.band.bean.LDReminderSwitch.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDReminderSwitch createFromParcel(Parcel parcel) {
            return new LDReminderSwitch(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDReminderSwitch[] newArray(int i11) {
            return new LDReminderSwitch[i11];
        }
    };
    private boolean isEnableAlarmRemind;
    private boolean isEnableChargingRemind;
    private boolean isEnableKeyHitRemind;
    private boolean isEnableLongSitRemind;
    private boolean isEnableLowBalanceRemind;
    private boolean isEnablePhoneCallRemind;
    private boolean isEnableQQRemind;
    private boolean isEnableRaiseHandRemind;
    private boolean isEnableReachSportTargetRemind;
    private boolean isEnableShortMsgRemind;
    private boolean isEnableStoreHeartRateRemind;
    private boolean isEnableSynDataRemind;
    private boolean isEnableWechatRemind;
    private boolean isEnableWeiboRemind;

    public LDReminderSwitch() {
        this.isEnableChargingRemind = false;
        this.isEnableKeyHitRemind = false;
        this.isEnableStoreHeartRateRemind = false;
        this.isEnableAlarmRemind = true;
        this.isEnableSynDataRemind = true;
        this.isEnableLowBalanceRemind = false;
    }

    private static boolean isBitSet(byte b11, int i11) {
        return (b11 & ((byte) (1 << (i11 - 1)))) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] toBytes() {
        byte[] bArr = new byte[4];
        byte b11 = (byte) (bArr[3] | (this.isEnablePhoneCallRemind ? 1 : 0));
        bArr[3] = b11;
        byte b12 = (byte) (b11 | (this.isEnableShortMsgRemind ? (byte) 2 : (byte) 0));
        bArr[3] = b12;
        byte b13 = (byte) (b12 | (this.isEnableRaiseHandRemind ? (byte) 4 : (byte) 0));
        bArr[3] = b13;
        byte b14 = (byte) (b13 | (this.isEnableLongSitRemind ? (byte) 16 : (byte) 0));
        bArr[3] = b14;
        bArr[3] = (byte) (b14 | (this.isEnableKeyHitRemind ? (byte) 128 : (byte) 0));
        byte b15 = (byte) (bArr[2] | (this.isEnableChargingRemind ? (byte) 2 : (byte) 0));
        bArr[2] = b15;
        byte b16 = (byte) ((this.isEnableStoreHeartRateRemind ? (byte) 4 : (byte) 0) | b15);
        bArr[2] = b16;
        byte b17 = (byte) (b16 | (this.isEnableReachSportTargetRemind ? (byte) 8 : (byte) 0));
        bArr[2] = b17;
        byte b18 = (byte) (b17 | (this.isEnableAlarmRemind ? (byte) 16 : (byte) 0));
        bArr[2] = b18;
        byte b19 = (byte) (b18 | (this.isEnableSynDataRemind ? ISO7816.INS_VERIFY_20 : (byte) 0));
        bArr[2] = b19;
        byte b21 = (byte) (b19 | (this.isEnableLowBalanceRemind ? InterfaceC3877j.a.f7832g0 : (byte) 0));
        bArr[2] = b21;
        bArr[2] = (byte) (b21 | (this.isEnableWechatRemind ? (byte) 128 : (byte) 0));
        byte b22 = (byte) (bArr[1] | (this.isEnableQQRemind ? 1 : 0));
        bArr[1] = b22;
        bArr[1] = (byte) (b22 | (this.isEnableWeiboRemind ? (byte) 2 : (byte) 0));
        return bArr;
    }

    public static LDReminderSwitch fromBytes(byte[] bArr) {
        LDReminderSwitch lDReminderSwitch = new LDReminderSwitch();
        lDReminderSwitch.isEnablePhoneCallRemind = isBitSet(bArr[3], 1);
        lDReminderSwitch.isEnableShortMsgRemind = isBitSet(bArr[3], 2);
        lDReminderSwitch.isEnableRaiseHandRemind = isBitSet(bArr[3], 3);
        lDReminderSwitch.isEnableLongSitRemind = isBitSet(bArr[3], 5);
        lDReminderSwitch.isEnableKeyHitRemind = isBitSet(bArr[3], 8);
        lDReminderSwitch.isEnableChargingRemind = isBitSet(bArr[2], 2);
        lDReminderSwitch.isEnableStoreHeartRateRemind = isBitSet(bArr[2], 3);
        lDReminderSwitch.isEnableReachSportTargetRemind = isBitSet(bArr[2], 4);
        lDReminderSwitch.isEnableAlarmRemind = isBitSet(bArr[2], 5);
        lDReminderSwitch.isEnableSynDataRemind = isBitSet(bArr[2], 6);
        lDReminderSwitch.isEnableLowBalanceRemind = isBitSet(bArr[2], 7);
        lDReminderSwitch.isEnableWechatRemind = isBitSet(bArr[2], 8);
        lDReminderSwitch.isEnableQQRemind = isBitSet(bArr[1], 1);
        lDReminderSwitch.isEnableWeiboRemind = isBitSet(bArr[1], 2);
        return lDReminderSwitch;
    }

    public boolean isEnableLongSitRemind() {
        return this.isEnableLongSitRemind;
    }

    public boolean isEnablePhoneCallRemind() {
        return this.isEnablePhoneCallRemind;
    }

    public boolean isEnableQQRemind() {
        return this.isEnableQQRemind;
    }

    public boolean isEnableRaiseHandRemind() {
        return this.isEnableRaiseHandRemind;
    }

    public boolean isEnableReachSportTargetRemind() {
        return this.isEnableReachSportTargetRemind;
    }

    public boolean isEnableShortMsgRemind() {
        return this.isEnableShortMsgRemind;
    }

    public boolean isEnableWechatRemind() {
        return this.isEnableWechatRemind;
    }

    public boolean isEnableWeiboRemind() {
        return this.isEnableWeiboRemind;
    }

    public void setEnableLongSitRemind(boolean z11) {
        this.isEnableLongSitRemind = z11;
    }

    public void setEnablePhoneCallRemind(boolean z11) {
        this.isEnablePhoneCallRemind = z11;
    }

    public void setEnableQQRemind(boolean z11) {
        this.isEnableQQRemind = z11;
    }

    public void setEnableRaiseHandRemind(boolean z11) {
        this.isEnableRaiseHandRemind = z11;
    }

    public void setEnableReachSportTargetRemind(boolean z11) {
        this.isEnableReachSportTargetRemind = z11;
    }

    public void setEnableShortMsgRemind(boolean z11) {
        this.isEnableShortMsgRemind = z11;
    }

    public void setEnableWechatRemind(boolean z11) {
        this.isEnableWechatRemind = z11;
    }

    public void setEnableWeiboRemind(boolean z11) {
        this.isEnableWeiboRemind = z11;
    }

    public String toString() {
        return "Phone Call= " + this.isEnablePhoneCallRemind + "\nSMS = " + this.isEnableShortMsgRemind + "\nRaise Hand= " + this.isEnableRaiseHandRemind + "\nLong Sit= " + this.isEnableLongSitRemind + "\nKey Hit= " + this.isEnableKeyHitRemind + "\nReach Target= " + this.isEnableReachSportTargetRemind + "\nSyn Data = " + this.isEnableSynDataRemind + "\nWechat= " + this.isEnableWechatRemind + "\nQQ = " + this.isEnableQQRemind + "\nWeibo= " + this.isEnableWeiboRemind;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.isEnablePhoneCallRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableRaiseHandRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableLongSitRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableShortMsgRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableWechatRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableQQRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableWeiboRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableReachSportTargetRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableChargingRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableKeyHitRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableStoreHeartRateRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableAlarmRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableSynDataRemind ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isEnableLowBalanceRemind ? (byte) 1 : (byte) 0);
    }

    public LDReminderSwitch(Parcel parcel) {
        this.isEnableChargingRemind = false;
        this.isEnableKeyHitRemind = false;
        this.isEnableStoreHeartRateRemind = false;
        this.isEnableAlarmRemind = true;
        this.isEnableSynDataRemind = true;
        this.isEnableLowBalanceRemind = false;
        this.isEnablePhoneCallRemind = parcel.readByte() != 0;
        this.isEnableRaiseHandRemind = parcel.readByte() != 0;
        this.isEnableLongSitRemind = parcel.readByte() != 0;
        this.isEnableShortMsgRemind = parcel.readByte() != 0;
        this.isEnableWechatRemind = parcel.readByte() != 0;
        this.isEnableQQRemind = parcel.readByte() != 0;
        this.isEnableWeiboRemind = parcel.readByte() != 0;
        this.isEnableReachSportTargetRemind = parcel.readByte() != 0;
        this.isEnableChargingRemind = parcel.readByte() != 0;
        this.isEnableKeyHitRemind = parcel.readByte() != 0;
        this.isEnableStoreHeartRateRemind = parcel.readByte() != 0;
        this.isEnableAlarmRemind = parcel.readByte() != 0;
        this.isEnableSynDataRemind = parcel.readByte() != 0;
        this.isEnableLowBalanceRemind = parcel.readByte() != 0;
    }
}
