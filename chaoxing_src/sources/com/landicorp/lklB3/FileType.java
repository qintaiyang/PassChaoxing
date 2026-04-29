package com.landicorp.lklB3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum FileType {
    CARD_SCIRPT,
    TRADE_RECORD,
    HEART_RECORD,
    POWERUP_LOGO,
    RUNNING_RECORD;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static FileType[] valuesCustom() {
        FileType[] fileTypeArrValuesCustom = values();
        int length = fileTypeArrValuesCustom.length;
        FileType[] fileTypeArr = new FileType[length];
        System.arraycopy(fileTypeArrValuesCustom, 0, fileTypeArr, 0, length);
        return fileTypeArr;
    }
}
