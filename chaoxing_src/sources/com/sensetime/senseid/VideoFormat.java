package com.sensetime.senseid;

import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public enum VideoFormat {
    BGRA('B', 'G', 'R', 'A'),
    NV21('N', 'V', '2', '1');

    private final int value;

    public static native VideoFormat valueOf(String str);

    public static native VideoFormat[] values();

    static {
        System.loadLibrary("nllvm1728704369104");
    }

    VideoFormat(char c11, char c12, char c13, char c14) {
        this.value = (c12 << '\b') | c11 | (c13 << 16) | (c14 << 24);
    }
}
