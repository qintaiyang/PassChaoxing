package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.InterfaceC30796cl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum Gender implements InterfaceC30796cl {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);

    private final int value;

    public static Gender findByValue(int i11) {
        if (i11 == 0) {
            return MALE;
        }
        if (i11 == 1) {
            return FEMALE;
        }
        if (i11 != 2) {
            return null;
        }
        return UNKNOWN;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30796cl
    public int getValue() {
        return this.value;
    }

    Gender(int i11) {
        this.value = i11;
    }
}
