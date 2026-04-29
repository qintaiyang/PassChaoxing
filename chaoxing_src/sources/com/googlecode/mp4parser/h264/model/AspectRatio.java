package com.googlecode.mp4parser.h264.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AspectRatio {
    public static final AspectRatio Extended_SAR = new AspectRatio(255);
    private int value;

    public static AspectRatio fromValue(int i11) {
        AspectRatio aspectRatio = Extended_SAR;
        return i11 == aspectRatio.value ? aspectRatio : new AspectRatio(i11);
    }

    public int getValue() {
        return this.value;
    }

    public String toString() {
        return "AspectRatio{value=" + this.value + '}';
    }

    private AspectRatio(int i11) {
        this.value = i11;
    }
}
