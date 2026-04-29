package p841ow;

import android.animation.TimeInterpolator;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ow.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class InterpolatorC38840b implements Interpolator {

    /* renamed from: a */
    public TimeInterpolator f141657a;

    /* renamed from: b */
    public float[] f141658b;

    @Override // android.animation.TimeInterpolator
    public synchronized float getInterpolation(float input) {
        if (this.f141658b.length > 1) {
            int i11 = 0;
            while (true) {
                float[] fArr = this.f141658b;
                if (i11 >= fArr.length - 1) {
                    break;
                }
                float f11 = fArr[i11];
                i11++;
                float f12 = fArr[i11];
                float f13 = f12 - f11;
                if (input >= f11 && input <= f12) {
                    return f11 + (this.f141657a.getInterpolation((input - f11) / f13) * f13);
                }
            }
        }
        return this.f141657a.getInterpolation(input);
    }

    /* renamed from: a */
    public static InterpolatorC38840b m158624a(float... fractions) {
        InterpolatorC38840b interpolatorC38840b = new InterpolatorC38840b(C38839a.m158623a(), new float[0]);
        interpolatorC38840b.m158626c(fractions);
        return interpolatorC38840b;
    }

    /* renamed from: b */
    public static InterpolatorC38840b m158625b(float controlX1, float controlY1, float controlX2, float controlY2, float... fractions) {
        InterpolatorC38840b interpolatorC38840b = new InterpolatorC38840b(C38841c.m158628b(controlX1, controlY1, controlX2, controlY2), new float[0]);
        interpolatorC38840b.m158626c(fractions);
        return interpolatorC38840b;
    }

    /* renamed from: c */
    public void m158626c(float... fractions) {
        this.f141658b = fractions;
    }

    public InterpolatorC38840b(TimeInterpolator interpolator, float... fractions) {
        this.f141657a = interpolator;
        this.f141658b = fractions;
    }
}
