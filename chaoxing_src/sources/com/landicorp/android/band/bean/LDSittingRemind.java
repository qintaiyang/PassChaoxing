package com.landicorp.android.band.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDSittingRemind {
    private int remindEndTime;
    private int remindRepeateCount;
    private int remindRepeatenterval;
    private int remindStartTime;

    public byte[] parseToLandiData() {
        return null;
    }

    public static LDSittingRemind createByLaKaLaData(byte[] bArr) {
        LDSittingRemind lDSittingRemind = new LDSittingRemind();
        lDSittingRemind.remindStartTime = 0;
        lDSittingRemind.remindEndTime = 0;
        lDSittingRemind.remindRepeateCount = 0;
        lDSittingRemind.remindRepeatenterval = 0;
        return lDSittingRemind;
    }

    public int getRemindEndTime() {
        return this.remindEndTime;
    }

    public int getRemindRepeateCount() {
        return this.remindRepeateCount;
    }

    public int getRemindRepeatenterval() {
        return this.remindRepeatenterval;
    }

    public int getRemindStartTime() {
        return this.remindStartTime;
    }

    public void setRemindEndTime(int i11) {
        this.remindEndTime = i11;
    }

    public void setRemindRepeateCount(int i11) {
        this.remindRepeateCount = i11;
    }

    public void setRemindRepeatenterval(int i11) {
        this.remindRepeatenterval = i11;
    }

    public void setRemindStartTime(int i11) {
        this.remindStartTime = i11;
    }
}
