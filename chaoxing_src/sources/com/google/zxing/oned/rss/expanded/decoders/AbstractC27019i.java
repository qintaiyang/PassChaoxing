package com.google.zxing.oned.rss.expanded.decoders;

import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27019i extends AbstractC27018h {
    /* renamed from: h */
    public abstract void mo108698h(StringBuilder sb2, int i11);

    /* renamed from: i */
    public abstract int mo108699i(int i11);

    public AbstractC27019i(C33701a c33701a) {
        super(c33701a);
    }

    /* renamed from: j */
    public final void m108705j(StringBuilder sb2, int i11, int i12) {
        int iM108733f = m108707b().m108733f(i11, i12);
        mo108698h(sb2, iM108733f);
        int iMo108699i = mo108699i(iM108733f);
        int i13 = 100000;
        for (int i14 = 0; i14 < 5; i14++) {
            if (iMo108699i / i13 == 0) {
                sb2.append('0');
            }
            i13 /= 10;
        }
        sb2.append(iMo108699i);
    }
}
