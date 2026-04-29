package j40;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j40.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC35040a {
    @ColorInt
    /* renamed from: b */
    public static int m139071b(@ColorInt int i11, @ColorInt int i12, @FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        float f12 = 1.0f - f11;
        return Color.rgb((int) ((Color.red(i11) * f12) + (Color.red(i12) * f11)), (int) ((Color.green(i11) * f12) + (Color.green(i12) * f11)), (int) ((f12 * Color.blue(i11)) + (f11 * Color.blue(i12))));
    }

    @ColorInt
    /* renamed from: a */
    public static int m139070a(@ColorInt int i11, @IntRange(from = 0, m970to = 255) int i12) {
        return (i11 & 16777215) | (i12 << 24);
    }
}
