package com.huawei.hms.scankit.p319p;

import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27733q extends AbstractC27661i7 {

    /* renamed from: c */
    private final short f104587c;

    /* renamed from: d */
    private final short f104588d;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27661i7
    /* renamed from: a */
    public void mo111046a(C27742r c27742r, byte[] bArr) {
        int i11 = 0;
        while (true) {
            short s11 = this.f104588d;
            if (i11 >= s11) {
                return;
            }
            if (i11 == 0 || (i11 == 31 && s11 <= 62)) {
                c27742r.m111910a(31, 5);
                short s12 = this.f104588d;
                if (s12 > 62) {
                    c27742r.m111910a(s12 - 31, 16);
                } else if (i11 == 0) {
                    c27742r.m111910a(Math.min((int) s12, 31), 5);
                } else {
                    c27742r.m111910a(s12 - 31, 5);
                }
            }
            c27742r.m111910a(bArr[this.f104587c + i11], 8);
            i11++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<");
        sb2.append((int) this.f104587c);
        sb2.append("::");
        sb2.append((this.f104587c + this.f104588d) - 1);
        sb2.append(C36700v0.f136562f);
        return sb2.toString();
    }

    public C27733q(AbstractC27661i7 abstractC27661i7, int i11, int i12) {
        super(abstractC27661i7);
        this.f104587c = (short) i11;
        this.f104588d = (short) i12;
    }
}
