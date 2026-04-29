package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35643e0 extends AbstractC35659m0<int[]> {

    /* renamed from: d */
    @NotNull
    public final int[] f133656d;

    /* renamed from: h */
    public final void m144239h(int i11) {
        int[] iArr = this.f133656d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        iArr[iM144326b] = i11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull int[] iArr) {
        C35645f0.m144276p(iArr, "<this>");
        return iArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final int[] m144241j() {
        return m144329g(this.f133656d, new int[m144328f()]);
    }

    public C35643e0(int i11) {
        super(i11);
        this.f133656d = new int[i11];
    }
}
