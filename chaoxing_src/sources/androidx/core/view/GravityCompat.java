package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class GravityCompat {
    public static final int END = 8388613;
    public static final int RELATIVE_HORIZONTAL_GRAVITY_MASK = 8388615;
    public static final int RELATIVE_LAYOUT_DIRECTION = 8388608;
    public static final int START = 8388611;

    public static void apply(int i11, int i12, int i13, @NonNull Rect rect, @NonNull Rect rect2, int i14) {
        Gravity.apply(i11, i12, i13, rect, rect2, i14);
    }

    public static void apply(int i11, int i12, int i13, @NonNull Rect rect, int i14, int i15, @NonNull Rect rect2, int i16) {
        Gravity.apply(i11, i12, i13, rect, i14, i15, rect2, i16);
    }

    private GravityCompat() {
    }

    public static void applyDisplay(int i11, @NonNull Rect rect, @NonNull Rect rect2, int i12) {
        Gravity.applyDisplay(i11, rect, rect2, i12);
    }

    public static int getAbsoluteGravity(int i11, int i12) {
        return Gravity.getAbsoluteGravity(i11, i12);
    }
}
