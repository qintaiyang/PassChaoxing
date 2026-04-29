package com.landicorp.lklB3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum SystemPowerManageType {
    POWER_DOWN,
    POWER_SAVE_MODE,
    POWER_REBOOT;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static SystemPowerManageType[] valuesCustom() {
        SystemPowerManageType[] systemPowerManageTypeArrValuesCustom = values();
        int length = systemPowerManageTypeArrValuesCustom.length;
        SystemPowerManageType[] systemPowerManageTypeArr = new SystemPowerManageType[length];
        System.arraycopy(systemPowerManageTypeArrValuesCustom, 0, systemPowerManageTypeArr, 0, length);
        return systemPowerManageTypeArr;
    }
}
