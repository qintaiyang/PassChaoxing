package androidx.core.graphics;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.DoNotInline;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class PathUtils {
    @NonNull
    @RequiresApi(26)
    public static Collection<PathSegment> flatten(@NonNull Path path) {
        return flatten(path, 0.5f);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(26)
    public static class Api26Impl {
        private Api26Impl() {
        }

        @DoNotInline
        public static float[] approximate(Path path, float f11) {
            return path.approximate(f11);
        }
    }

    @NonNull
    @RequiresApi(26)
    public static Collection<PathSegment> flatten(@NonNull Path path, @FloatRange(from = 0.0d) float f11) {
        float[] fArrApproximate = Api26Impl.approximate(path, f11);
        int length = fArrApproximate.length / 3;
        ArrayList arrayList = new ArrayList(length);
        for (int i11 = 1; i11 < length; i11++) {
            int i12 = i11 * 3;
            int i13 = (i11 - 1) * 3;
            float f12 = fArrApproximate[i12];
            float f13 = fArrApproximate[i12 + 1];
            float f14 = fArrApproximate[i12 + 2];
            float f15 = fArrApproximate[i13];
            float f16 = fArrApproximate[i13 + 1];
            float f17 = fArrApproximate[i13 + 2];
            if (f12 != f15 && (f13 != f16 || f14 != f17)) {
                arrayList.add(new PathSegment(new PointF(f16, f17), f15, new PointF(f13, f14), f12));
            }
        }
        return arrayList;
    }

    private PathUtils() {
    }
}
