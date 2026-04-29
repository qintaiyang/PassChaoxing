package p841ow;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ow.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class InterpolatorC38844f implements Interpolator {

    /* renamed from: c */
    public static final float f141659c = 0.002f;

    /* renamed from: a */
    public final float[] f141660a;

    /* renamed from: b */
    public final float[] f141661b;

    public InterpolatorC38844f(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i11 = (int) (length / 0.002f);
        int i12 = i11 + 1;
        this.f141660a = new float[i12];
        this.f141661b = new float[i12];
        float[] fArr = new float[2];
        for (int i13 = 0; i13 < i12; i13++) {
            pathMeasure.getPosTan((i13 * length) / i11, fArr, null);
            this.f141660a[i13] = fArr[0];
            this.f141661b[i13] = fArr[1];
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float t11) {
        if (t11 <= 0.0f) {
            return 0.0f;
        }
        if (t11 >= 1.0f) {
            return 1.0f;
        }
        int length = this.f141660a.length - 1;
        int i11 = 0;
        while (length - i11 > 1) {
            int i12 = (i11 + length) / 2;
            if (t11 < this.f141660a[i12]) {
                length = i12;
            } else {
                i11 = i12;
            }
        }
        float[] fArr = this.f141660a;
        float f11 = fArr[length];
        float f12 = fArr[i11];
        float f13 = f11 - f12;
        if (f13 == 0.0f) {
            return this.f141661b[i11];
        }
        float f14 = (t11 - f12) / f13;
        float[] fArr2 = this.f141661b;
        float f15 = fArr2[i11];
        return f15 + (f14 * (fArr2[length] - f15));
    }

    /* renamed from: a */
    public static Path m158636a(float controlX1, float controlY1, float controlX2, float controlY2) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(controlX1, controlY1, controlX2, controlY2, 1.0f, 1.0f);
        return path;
    }

    /* renamed from: b */
    public static Path m158637b(float controlX, float controlY) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(controlX, controlY, 1.0f, 1.0f);
        return path;
    }

    public InterpolatorC38844f(float controlX, float controlY) {
        this(m158637b(controlX, controlY));
    }

    public InterpolatorC38844f(float controlX1, float controlY1, float controlX2, float controlY2) {
        this(m158636a(controlX1, controlY1, controlX2, controlY2));
    }
}
