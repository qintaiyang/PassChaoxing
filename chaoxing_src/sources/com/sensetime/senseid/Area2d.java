package com.sensetime.senseid;

import androidx.annotation.Keep;

@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Area2d {
    private final int height;
    private final int left;

    /* renamed from: top, reason: collision with root package name */
    private final int f152712top;
    private final int width;

    public native boolean equals(Object obj);

    public native int getHeight();

    public native int getLeft();

    public native int getTop();

    public native int getWidth();

    public native int hashCode();

    public native String toString();

    static {
        System.loadLibrary("nllvm1728704369104");
    }

    public Area2d(int i11, int i12, int i13, int i14) {
        this.left = i11;
        this.f152712top = i12;
        this.width = i13;
        this.height = i14;
    }
}
