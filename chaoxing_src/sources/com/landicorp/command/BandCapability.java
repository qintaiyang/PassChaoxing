package com.landicorp.command;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BandCapability {
    private byte[] capability;
    public boolean isSupportRunningMode = isBitSet(4, 8);
    public boolean isSupportGsensor = isBitSet(4, 6);
    public boolean isSupportUSB = isBitSet(4, 5);
    public boolean isSupportSE = isBitSet(4, 4);
    public boolean isSupportLCD = isBitSet(4, 3);
    public boolean isSupportHeart = isBitSet(4, 2);
    public boolean isSupportBlueTooth = isBitSet(4, 1);
    public boolean isSupportLongSitRemind = true;
    public boolean isSupportCallInRemind = true;
    public boolean isSupportMsgInRemind = true;
    public boolean isSupportHandUpRemind = true;
    public boolean isSupportLostRemind = false;
    public boolean isSupportWeChatSport = true;
    public boolean isSupportDoubleNums = false;

    private boolean isBitSet(int i11, int i12) {
        return (this.capability[i11 - 1] & ((byte) (1 << (i12 - 1)))) != 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("是否支持蓝牙：");
        sb2.append(this.isSupportBlueTooth ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否支持USB：");
        sb2.append(this.isSupportUSB ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否支持心率：");
        sb2.append(this.isSupportHeart ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否带LCD：");
        sb2.append(this.isSupportLCD ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否带SE模块：");
        sb2.append(this.isSupportSE ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否有陀螺仪");
        sb2.append(this.isSupportGsensor ? "是" : "否");
        sb2.append("\n");
        sb2.append("是否支持跑步");
        sb2.append(this.isSupportRunningMode ? "是" : "否");
        sb2.append("\n");
        return sb2.toString();
    }

    public BandCapability(byte[] bArr) {
        this.capability = bArr;
    }
}
