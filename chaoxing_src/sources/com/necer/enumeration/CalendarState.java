package com.necer.enumeration;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public enum CalendarState implements Serializable {
    WEEK(100),
    MONTH(101),
    MONTH_STRETCH(102);

    private int value;

    public static CalendarState valueOf(int i11) {
        switch (i11) {
            case 100:
                return WEEK;
            case 101:
                return MONTH;
            case 102:
                return MONTH_STRETCH;
            default:
                return null;
        }
    }

    public int getValue() {
        return this.value;
    }

    CalendarState(int i11) {
        this.value = i11;
    }
}
