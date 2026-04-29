package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.jvm.internal.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35664p extends AbstractC35659m0<byte[]> {

    /* renamed from: d */
    @NotNull
    public final byte[] f133687d;

    /* renamed from: h */
    public final void m144384h(byte b11) {
        byte[] bArr = this.f133687d;
        int iM144326b = m144326b();
        m144327e(iM144326b + 1);
        bArr[iM144326b] = b11;
    }

    @Override // kotlin.jvm.internal.AbstractC35659m0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int mo144238c(@NotNull byte[] bArr) {
        C35645f0.m144276p(bArr, "<this>");
        return bArr.length;
    }

    @NotNull
    /* renamed from: j */
    public final byte[] m144386j() {
        return m144329g(this.f133687d, new byte[m144328f()]);
    }

    public C35664p(int i11) {
        super(i11);
        this.f133687d = new byte[i11];
    }
}
