package p841ow;

import android.graphics.Path;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ow.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C38843e {
    /* renamed from: a */
    public static Interpolator m158633a(float controlX, float controlY) {
        return new InterpolatorC38844f(controlX, controlY);
    }

    /* renamed from: b */
    public static Interpolator m158634b(float controlX1, float controlY1, float controlX2, float controlY2) {
        return new InterpolatorC38844f(controlX1, controlY1, controlX2, controlY2);
    }

    /* renamed from: c */
    public static Interpolator m158635c(Path path) {
        return new InterpolatorC38844f(path);
    }
}
