package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35671s0 extends AbstractC35659m0<short[]> {

    /* renamed from: d */
    @NotNull
    public final short[] f133705d;

    /* renamed from: h */
    public final void m144397h(short s11) {
        short[] sArr = this.f133705d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        sArr[iM144326b] = s11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull short[] sArr) {
        C35645f0.m144276p(sArr, "<this>");
        return sArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final short[] m144399j() {
        return m144329g(this.f133705d, new short[m144328f()]);
    }

    public C35671s0(int i11) {
        super(i11);
        this.f133705d = new short[i11];
    }
}
