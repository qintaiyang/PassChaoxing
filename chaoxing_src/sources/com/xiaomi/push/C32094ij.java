package com.xiaomi.push;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ij */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32094ij extends AbstractC32095ik {

    /* renamed from: a */
    private int f123786a;

    /* renamed from: a */
    private byte[] f123787a;

    /* renamed from: b */
    private int f123788b;

    /* renamed from: a */
    public void m130547a(byte[] bArr) {
        m130551b(bArr, 0, bArr.length);
    }

    /* renamed from: b */
    public void m130551b(byte[] bArr, int i11, int i12) {
        this.f123787a = bArr;
        this.f123786a = i11;
        this.f123788b = i11 + i12;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public int mo130543a(byte[] bArr, int i11, int i12) {
        int iMo130550b = mo130550b();
        if (i12 > iMo130550b) {
            i12 = iMo130550b;
        }
        if (i12 > 0) {
            System.arraycopy(this.f123787a, this.f123786a, bArr, i11, i12);
            mo130546a(i12);
        }
        return i12;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a_ */
    public int mo130549a_() {
        return this.f123786a;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: b */
    public int mo130550b() {
        return this.f123788b - this.f123786a;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public void mo130544a(byte[] bArr, int i11, int i12) {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public byte[] mo130548a() {
        return this.f123787a;
    }

    @Override // com.xiaomi.push.AbstractC32095ik
    /* renamed from: a */
    public void mo130546a(int i11) {
        this.f123786a += i11;
    }
}
