package com.landicorp.android.band.bean;

import com.landicorp.lklB3.LakalaB3TagDef;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum LDSleepDayEnum {
    TODAY(LakalaB3TagDef.currentsleeprecord_tag),
    YESTERDAY(LakalaB3TagDef.historysleeprecord1_tag),
    DAY_2_BEFORE(LakalaB3TagDef.historysleeprecord2_tag),
    DAY_3_BEFORE(LakalaB3TagDef.historysleeprecord3_tag),
    DAY_4_BEFORE(LakalaB3TagDef.historysleeprecord4_tag),
    DAY_5_BEFORE(LakalaB3TagDef.historysleeprecord5_tag),
    DAY_6_BEFORE(LakalaB3TagDef.historysleeprecord6_tag),
    DAY_7_BEFORE(LakalaB3TagDef.historysleeprecord7_tag),
    DAY_8_BEFORE(LakalaB3TagDef.historysleeprecord8_tag),
    DAY_9_BEFORE(LakalaB3TagDef.historysleeprecord9_tag),
    DAY_10_BEFORE(LakalaB3TagDef.historysleeprecord10_tag),
    DAY_11_BEFORE(LakalaB3TagDef.historysleeprecord11_tag),
    DAY_12_BEFORE(LakalaB3TagDef.historysleeprecord12_tag),
    DAY_13_BEFORE(LakalaB3TagDef.historysleeprecord13_tag),
    DAY_14_BEFORE(LakalaB3TagDef.historysleeprecord14_tag),
    DAY_15_BEFORE(LakalaB3TagDef.historysleeprecord15_tag),
    DAY_16_BEFORE(LakalaB3TagDef.historysleeprecord16_tag),
    DAY_17_BEFORE(LakalaB3TagDef.historysleeprecord17_tag),
    DAY_18_BEFORE(LakalaB3TagDef.historysleeprecord18_tag),
    DAY_19_BEFORE(LakalaB3TagDef.historysleeprecord19_tag),
    DAY_20_BEFORE(LakalaB3TagDef.historysleeprecord20_tag),
    DAY_21_BEFORE(LakalaB3TagDef.historysleeprecord21_tag),
    DAY_22_BEFORE(LakalaB3TagDef.historysleeprecord22_tag),
    DAY_23_BEFORE(LakalaB3TagDef.historysleeprecord23_tag),
    DAY_24_BEFORE(LakalaB3TagDef.historysleeprecord24_tag),
    DAY_25_BEFORE(LakalaB3TagDef.historysleeprecord25_tag),
    DAY_26_BEFORE(LakalaB3TagDef.historysleeprecord26_tag),
    DAY_27_BEFORE(LakalaB3TagDef.historysleeprecord27_tag),
    DAY_28_BEFORE(LakalaB3TagDef.historysleeprecord28_tag),
    DAY_29_BEFORE(LakalaB3TagDef.historysleeprecord29_tag),
    DAY_30_BEFORE(LakalaB3TagDef.historysleeprecord30_tag);

    private int value;

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static LDSleepDayEnum[] valuesCustom() {
        LDSleepDayEnum[] lDSleepDayEnumArrValuesCustom = values();
        int length = lDSleepDayEnumArrValuesCustom.length;
        LDSleepDayEnum[] lDSleepDayEnumArr = new LDSleepDayEnum[length];
        System.arraycopy(lDSleepDayEnumArrValuesCustom, 0, lDSleepDayEnumArr, 0, length);
        return lDSleepDayEnumArr;
    }

    public int value() {
        return this.value;
    }

    LDSleepDayEnum(int i11) {
        this.value = i11;
    }

    public static LDSleepDayEnum fromValue(int i11) {
        for (LDSleepDayEnum lDSleepDayEnum : valuesCustom()) {
            if (i11 == lDSleepDayEnum.value) {
                return lDSleepDayEnum;
            }
        }
        throw new IllegalArgumentException();
    }
}
