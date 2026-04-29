package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27016f extends AbstractC27019i {

    /* renamed from: d */
    public static final int f101751d = 5;

    /* renamed from: e */
    public static final int f101752e = 15;

    public AbstractC27016f(C33701a c33701a) {
        super(c33701a);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27020j
    /* renamed from: d */
    public String mo108700d() throws NotFoundException {
        if (m108708c().m136450n() == 60) {
            StringBuilder sb2 = new StringBuilder();
            m108703f(sb2, 5);
            m108705j(sb2, 45, 15);
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
