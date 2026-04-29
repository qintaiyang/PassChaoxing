package com.panoramagl.computation;

import com.panoramagl.ios.structs.CGPoint;
import com.panoramagl.structs.PLPosition;
import com.panoramagl.structs.PLRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLMath {
    public static void convertFromSphericalToCartesian(float f11, float f12, float f13, PLPosition pLPosition) {
        convertFromSphericalToCartesian(f11, f12, f13, 90.0f, 180.0f, pLPosition);
    }

    public static float distanceBetweenPoints(CGPoint cGPoint, CGPoint cGPoint2) {
        float f11 = cGPoint2.f113209x;
        float f12 = cGPoint.f113209x;
        float f13 = cGPoint2.f113210y;
        float f14 = cGPoint.f113210y;
        return (float) Math.sqrt(((f11 - f12) * (f11 - f12)) + ((f13 - f14) * (f13 - f14)));
    }

    public static float normalizeAngle(float f11, PLRange pLRange) {
        return normalizeAngle(f11, pLRange.min, pLRange.max);
    }

    public static float normalizeFov(float f11, PLRange pLRange) {
        return valueInRange(f11, pLRange);
    }

    public static float valueInRange(float f11, PLRange pLRange) {
        return valueInRange(f11, pLRange.min, pLRange.max);
    }

    public static void convertFromSphericalToCartesian(float f11, float f12, float f13, float f14, float f15, PLPosition pLPosition) {
        if (pLPosition != null) {
            double d11 = (f12 + f14) * 0.017453292f;
            double d12 = (f13 + f15) * 0.017453292f;
            pLPosition.setValues(((float) Math.sin(d11)) * f11 * ((float) Math.cos(d12)), ((float) Math.sin(d11)) * f11 * ((float) Math.sin(d12)), f11 * ((float) Math.cos(d11)));
        }
    }

    public static float distanceBetweenPoints(float f11, float f12, float f13, float f14) {
        float f15 = f13 - f11;
        float f16 = f14 - f12;
        return (float) Math.sqrt((f15 * f15) + (f16 * f16));
    }

    public static boolean isPowerOfTwo(int i11) {
        while ((i11 & 1) == 0) {
            i11 >>= 1;
        }
        return i11 == 1;
    }

    public static float normalizeAngle(float f11, float f12, float f13) {
        if (f12 < 0.0f) {
            while (f11 <= -180.0f) {
                f11 += 360.0f;
            }
            while (f11 > 180.0f) {
                f11 -= 360.0f;
            }
        } else {
            while (f11 < 0.0f) {
                f11 += 360.0f;
            }
            while (f11 >= 360.0f) {
                f11 -= 360.0f;
            }
        }
        return valueInRange(f11, f12, f13);
    }

    public static float normalizeFov(float f11, float f12, float f13) {
        return valueInRange(f11, f12, f13);
    }

    public static float valueInRange(float f11, float f12, float f13) {
        return Math.max(f12, Math.min(f11, f13));
    }
}
