package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27017g extends AbstractC27018h {

    /* renamed from: d */
    public static final int f101753d = 4;

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27020j
    /* renamed from: d */
    public String mo108700d() throws NotFoundException, FormatException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append(m108707b().m108733f(4, 4));
        m108704g(sb2, 8, length);
        return m108707b().m108728a(sb2, 48);
    }

    public C27017g(C33701a c33701a) {
        super(c33701a);
    }
}
