package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35653j0 extends AbstractC35659m0<long[]> {

    /* renamed from: d */
    @NotNull
    public final long[] f133668d;

    /* renamed from: h */
    public final void m144302h(long j11) {
        long[] jArr = this.f133668d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        jArr[iM144326b] = j11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull long[] jArr) {
        C35645f0.m144276p(jArr, "<this>");
        return jArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final long[] m144304j() {
        return m144329g(this.f133668d, new long[m144328f()]);
    }

    public C35653j0(int i11) {
        super(i11);
        this.f133668d = new long[i11];
    }
}
