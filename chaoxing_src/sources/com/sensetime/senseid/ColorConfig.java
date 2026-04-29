package com.sensetime.senseid;

import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ColorConfig {
    private final int color;
    private final int duration;

    public native boolean equals(Object obj);

    public native int getColor();

    public native int getDuration();

    public native int hashCode();

    public native String toString();

    static {
        System.loadLibrary("nllvm1728704369104");
    }

    private ColorConfig(int i11, int i12) {
        this.color = i11;
        this.duration = i12;
    }
}
