package p841ow;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ow.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C38842d {
    @TargetApi(21)
    /* renamed from: a */
    public static Interpolator m158630a(float controlX, float controlY) {
        return new PathInterpolator(controlX, controlY);
    }

    @TargetApi(21)
    /* renamed from: b */
    public static Interpolator m158631b(float controlX1, float controlY1, float controlX2, float controlY2) {
        return new PathInterpolator(controlX1, controlY1, controlX2, controlY2);
    }

    @TargetApi(21)
    /* renamed from: c */
    public static Interpolator m158632c(Path path) {
        return new PathInterpolator(path);
    }
}
