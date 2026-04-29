package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35658m extends AbstractC35659m0<boolean[]> {

    /* renamed from: d */
    @NotNull
    public final boolean[] f133674d;

    /* renamed from: h */
    public final void m144321h(boolean z11) {
        boolean[] zArr = this.f133674d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        zArr[iM144326b] = z11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull boolean[] zArr) {
        C35645f0.m144276p(zArr, "<this>");
        return zArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final boolean[] m144323j() {
        return m144329g(this.f133674d, new boolean[m144328f()]);
    }

    public C35658m(int i11) {
        super(i11);
        this.f133674d = new boolean[i11];
    }
}
