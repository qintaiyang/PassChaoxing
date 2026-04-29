package com.google.zxing.oned.rss.expanded.decoders;

import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27012b extends AbstractC27016f {
    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27019i
    /* renamed from: h */
    public void mo108698h(StringBuilder sb2, int i11) {
        if (i11 < 10000) {
            sb2.append("(3202)");
        } else {
            sb2.append("(3203)");
        }
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27019i
    /* renamed from: i */
    public int mo108699i(int i11) {
        return i11 < 10000 ? i11 : i11 - 10000;
    }

    public C27012b(C33701a c33701a) {
        super(c33701a);
    }
}
