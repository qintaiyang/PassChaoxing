package com.chaoxing.camera.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AngleUtil {
    public static int getSensorAngle(float f11, float f12) {
        if (Math.abs(f11) > Math.abs(f12)) {
            if (f11 > 4.0f) {
                return 270;
            }
            if (f11 >= -4.0f) {
                return 0;
            }
            return 90;
        }
        if (f12 > 7.0f || f12 >= -7.0f) {
            return 0;
        }
        return 180;
    }
}
