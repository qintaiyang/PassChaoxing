package com.sensetime.senseid;

import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum LabelId {
    ID_CARD_FRONT(1),
    ID_CARD_BACK(2),
    ID_CARD_BOTH_SIDES(3),
    FACE(10),
    BANK_CARD(20);

    private final int value;

    public static native LabelId valueOf(String str);

    public static native LabelId[] values();

    static {
        System.loadLibrary("nllvm1728704369104");
    }

    LabelId(int i11) {
        this.value = i11;
    }
}
