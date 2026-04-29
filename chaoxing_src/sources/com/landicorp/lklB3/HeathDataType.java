package com.landicorp.lklB3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum HeathDataType {
    HEART_RATE_RECORD_DATA(0),
    SLEEP_RECORD_DATA(1),
    SPORT_RECORD_DATA(2),
    TRADE_RECORD_DATA(3),
    RUNNING_RECORD_DATA(4);

    private int value;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static HeathDataType[] valuesCustom() {
        HeathDataType[] heathDataTypeArrValuesCustom = values();
        int length = heathDataTypeArrValuesCustom.length;
        HeathDataType[] heathDataTypeArr = new HeathDataType[length];
        System.arraycopy(heathDataTypeArrValuesCustom, 0, heathDataTypeArr, 0, length);
        return heathDataTypeArr;
    }

    public int value() {
        return this.value;
    }

    HeathDataType(int i11) {
        this.value = i11;
    }

    public static HeathDataType fromValue(int i11) {
        for (HeathDataType heathDataType : valuesCustom()) {
            if (i11 == heathDataType.value) {
                return heathDataType;
            }
        }
        throw new IllegalArgumentException();
    }
}
