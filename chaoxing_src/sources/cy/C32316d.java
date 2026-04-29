package cy;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cy.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C32316d {
    /* renamed from: a */
    public static float[] m131772a(RectF rectF, float f11, int i11) {
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        if (i11 != 0) {
            if (i11 != 45) {
                if (i11 == 90) {
                    f12 = rectF.left;
                    f13 = rectF.bottom;
                    f18 = rectF.top;
                } else if (i11 == 135) {
                    f12 = rectF.right;
                    f13 = rectF.bottom;
                    f15 = rectF.left * f11;
                    f17 = rectF.top;
                } else if (i11 == 180) {
                    f12 = rectF.right;
                    f13 = rectF.top;
                    f14 = rectF.left;
                } else if (i11 == 225) {
                    f12 = rectF.right;
                    f13 = rectF.top;
                    f15 = rectF.left * f11;
                    f17 = rectF.bottom;
                } else if (i11 != 270) {
                    f12 = rectF.left;
                    f13 = rectF.top;
                    f15 = rectF.right * f11;
                    f17 = rectF.bottom;
                } else {
                    f12 = rectF.left;
                    f13 = rectF.top;
                    f18 = rectF.bottom;
                }
                f16 = f11 * f18;
                f15 = f12;
                return new float[]{f12, f13, f15, f16};
            }
            f12 = rectF.left;
            f13 = rectF.bottom;
            f15 = rectF.right * f11;
            f17 = rectF.top;
            f16 = f11 * f17;
            return new float[]{f12, f13, f15, f16};
        }
        f12 = rectF.left;
        f13 = rectF.top;
        f14 = rectF.right;
        f15 = f11 * f14;
        f16 = f13;
        return new float[]{f12, f13, f15, f16};
    }

    @ColorInt
    /* renamed from: c */
    public static int m131774c(@ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12) {
        if (i12 < 0 || i12 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i11 & 16777215) | (i12 << 24);
    }

    /* renamed from: b */
    public static void m131773b(Canvas canvas, float f11, float f12, float f13, float f14, @Nullable Paint paint) {
        canvas.saveLayer(f11, f12, f13, f14, paint);
    }
}
