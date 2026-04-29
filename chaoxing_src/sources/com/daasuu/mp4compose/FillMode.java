package com.daasuu.mp4compose;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public enum FillMode {
    PRESERVE_ASPECT_FIT,
    PRESERVE_ASPECT_CROP,
    CUSTOM;

    public static float[] getScaleAspectCrop(int i11, int i12, int i13, int i14, int i15) {
        float[] fArr = {1.0f, 1.0f};
        fArr[1] = 1.0f;
        fArr[0] = 1.0f;
        if (i11 == 90 || i11 == 270) {
            i13 = i12;
            i12 = i13;
        }
        float f11 = i12 / i13;
        float f12 = i14;
        float f13 = i15;
        if (f11 > f12 / f13) {
            fArr[0] = (f13 * f11) / f12;
            return fArr;
        }
        fArr[1] = (f12 / f11) / f13;
        return fArr;
    }

    public static float[] getScaleAspectFit(int i11, int i12, int i13, int i14, int i15) {
        float[] fArr = {1.0f, 1.0f};
        fArr[1] = 1.0f;
        fArr[0] = 1.0f;
        if (i11 == 90 || i11 == 270) {
            i13 = i12;
            i12 = i13;
        }
        float f11 = i12 / i13;
        float f12 = i14;
        float f13 = f12 / f11;
        float f14 = i15;
        if (f13 < f14) {
            fArr[1] = f13 / f14;
            return fArr;
        }
        fArr[0] = (f14 * f11) / f12;
        return fArr;
    }
}
