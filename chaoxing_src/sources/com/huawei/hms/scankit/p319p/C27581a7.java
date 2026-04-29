package com.huawei.hms.scankit.p319p;

import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27581a7 extends AbstractC27661i7 {

    /* renamed from: c */
    private final short f103885c;

    /* renamed from: d */
    private final short f103886d;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27661i7
    /* renamed from: a */
    public void mo111046a(C27742r c27742r, byte[] bArr) {
        c27742r.m111910a(this.f103885c, this.f103886d);
    }

    public String toString() {
        short s11 = this.f103885c;
        int i11 = 1 << this.f103886d;
        return C36700v0.f136561e + Integer.toBinaryString((s11 & (i11 - 1)) | i11 | (1 << this.f103886d)).substring(1) + C36700v0.f136562f;
    }

    public C27581a7(AbstractC27661i7 abstractC27661i7, int i11, int i12) {
        super(abstractC27661i7);
        this.f103885c = (short) i11;
        this.f103886d = (short) i12;
    }
}
