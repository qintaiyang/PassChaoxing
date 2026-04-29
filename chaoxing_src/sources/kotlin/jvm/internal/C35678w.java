package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35678w extends AbstractC35659m0<double[]> {

    /* renamed from: d */
    @NotNull
    public final double[] f133721d;

    /* renamed from: h */
    public final void m144453h(double d11) {
        double[] dArr = this.f133721d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        dArr[iM144326b] = d11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull double[] dArr) {
        C35645f0.m144276p(dArr, "<this>");
        return dArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final double[] m144455j() {
        return m144329g(this.f133721d, new double[m144328f()]);
    }

    public C35678w(int i11) {
        super(i11);
        this.f133721d = new double[i11];
    }
}
