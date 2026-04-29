package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35668r extends AbstractC35659m0<char[]> {

    /* renamed from: d */
    @NotNull
    public final char[] f133699d;

    /* renamed from: h */
    public final void m144392h(char c11) {
        char[] cArr = this.f133699d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        cArr[iM144326b] = c11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull char[] cArr) {
        C35645f0.m144276p(cArr, "<this>");
        return cArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final char[] m144394j() {
        return m144329g(this.f133699d, new char[m144328f()]);
    }

    public C35668r(int i11) {
        super(i11);
        this.f133699d = new char[i11];
    }
}
