package com.landicorp.android.band.bean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum LDRemindType {
    PHONE_REMIND(0, 0, "手机来电提醒"),
    SMS_REMIND(1, 1, "短信"),
    HAND_LIGHT(2, 2, "抬手亮屏"),
    BAND_REMIND(3, 3, "手环来电"),
    LONG_SIT_REMIND(4, 4, "久坐提醒"),
    LOST_REMIND(5, 5, "手机防丢"),
    CHANGE_BLUETOOTH_SPEED(6, 6, "蓝牙速率切换"),
    WECHAT_SPORT(7, -1, "微信运动"),
    HEART_REMIND(8, -1, "心率"),
    WECHAT_REMIND(9, 15, "微信提醒"),
    WEIBO_REMIND(10, 17, "微博提醒"),
    QQ_REMIND(11, 16, "QQ提醒");

    private int ldTag;
    private int lklTag;
    private String name;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static LDRemindType[] valuesCustom() {
        LDRemindType[] lDRemindTypeArrValuesCustom = values();
        int length = lDRemindTypeArrValuesCustom.length;
        LDRemindType[] lDRemindTypeArr = new LDRemindType[length];
        System.arraycopy(lDRemindTypeArrValuesCustom, 0, lDRemindTypeArr, 0, length);
        return lDRemindTypeArr;
    }

    public int getLDTag() {
        return this.ldTag;
    }

    public int getLklTag() {
        return this.lklTag;
    }

    public String getName() {
        return this.name;
    }

    LDRemindType(int i11, int i12, String str) {
        this.lklTag = i11;
        this.ldTag = i12;
        this.name = str;
    }
}
