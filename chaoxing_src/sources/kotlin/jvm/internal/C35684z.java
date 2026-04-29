package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35684z extends AbstractC35659m0<float[]> {

    /* renamed from: d */
    @NotNull
    public final float[] f133739d;

    /* renamed from: h */
    public final void m144513h(float f11) {
        float[] fArr = this.f133739d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        fArr[iM144326b] = f11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull float[] fArr) {
        C35645f0.m144276p(fArr, "<this>");
        return fArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final float[] m144515j() {
        return m144329g(this.f133739d, new float[m144328f()]);
    }

    public C35684z(int i11) {
        super(i11);
        this.f133739d = new float[i11];
    }
}
