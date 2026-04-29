package androidx.constraintlayout.core.motion.utils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Schlick extends Easing {
    private static final boolean DEBUG = false;
    double eps;

    /* renamed from: mS */
    double f1476mS;

    /* renamed from: mT */
    double f1477mT;

    private double dfunc(double d11) {
        double d12 = this.f1477mT;
        if (d11 < d12) {
            double d13 = this.f1476mS;
            return ((d13 * d12) * d12) / ((((d12 - d11) * d13) + d11) * ((d13 * (d12 - d11)) + d11));
        }
        double d14 = this.f1476mS;
        return (((d12 - 1.0d) * d14) * (d12 - 1.0d)) / (((((-d14) * (d12 - d11)) - d11) + 1.0d) * ((((-d14) * (d12 - d11)) - d11) + 1.0d));
    }

    private double func(double d11) {
        double d12 = this.f1477mT;
        return d11 < d12 ? (d12 * d11) / (d11 + (this.f1476mS * (d12 - d11))) : ((1.0d - d12) * (d11 - 1.0d)) / ((1.0d - d11) - (this.f1476mS * (d12 - d11)));
    }

    public Schlick(String str) {
        this.str = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f1476mS = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i11 = iIndexOf2 + 1;
        this.f1477mT = Double.parseDouble(str.substring(i11, str.indexOf(44, i11)).trim());
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double get(double d11) {
        return func(d11);
    }

    @Override // androidx.constraintlayout.core.motion.utils.Easing
    public double getDiff(double d11) {
        return dfunc(d11);
    }
}
