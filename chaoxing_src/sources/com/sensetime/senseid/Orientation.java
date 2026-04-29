package com.sensetime.senseid;

import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum Orientation {
    CLOCKWISE_0,
    CLOCKWISE_90,
    CLOCKWISE_180,
    CLOCKWISE_270;

    public static native Orientation valueOf(String str);

    public static native Orientation[] values();

    static {
        System.loadLibrary("nllvm1728704369104");
    }
}
