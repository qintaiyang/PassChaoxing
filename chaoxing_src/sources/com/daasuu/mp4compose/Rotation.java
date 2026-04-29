package com.daasuu.mp4compose;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum Rotation {
    NORMAL(0),
    ROTATION_90(90),
    ROTATION_180(180),
    ROTATION_270(270);

    private final int rotation;

    public static Rotation fromInt(int i11) {
        if (i11 > 360) {
            i11 -= 360;
        }
        for (Rotation rotation : values()) {
            if (i11 == rotation.getRotation()) {
                return rotation;
            }
        }
        return NORMAL;
    }

    public int getRotation() {
        return this.rotation;
    }

    Rotation(int i11) {
        this.rotation = i11;
    }
}
