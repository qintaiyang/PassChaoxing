package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27683l {

    /* renamed from: a */
    private final byte[] f104395a;

    /* renamed from: b */
    private int f104396b = 0;

    /* renamed from: a */
    private void m111612a(int i11, boolean z11) {
        if (!C27795w7.m112303a(this.f104395a, i11)) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f104395a[i11] = z11 ? (byte) 1 : (byte) 0;
    }

    public C27683l(int i11) {
        this.f104395a = new byte[i11];
    }

    /* renamed from: a */
    public void m111613a(boolean z11, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = this.f104396b;
            this.f104396b = i13 + 1;
            m111612a(i13, z11);
        }
    }

    /* renamed from: a */
    public byte[] m111614a(int i11) {
        int length = this.f104395a.length * i11;
        byte[] bArr = new byte[length];
        for (int i12 = 0; i12 < length; i12++) {
            bArr[i12] = this.f104395a[i12 / i11];
        }
        return bArr;
    }
}
