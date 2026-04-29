package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27014d extends AbstractC27018h {

    /* renamed from: d */
    public static final int f101743d = 8;

    /* renamed from: e */
    public static final int f101744e = 2;

    /* renamed from: f */
    public static final int f101745f = 10;

    public C27014d(C33701a c33701a) {
        super(c33701a);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27020j
    /* renamed from: d */
    public String mo108700d() throws NotFoundException, FormatException {
        if (m108708c().m136450n() >= 48) {
            StringBuilder sb2 = new StringBuilder();
            m108703f(sb2, 8);
            int iM108733f = m108707b().m108733f(48, 2);
            sb2.append("(393");
            sb2.append(iM108733f);
            sb2.append(')');
            int iM108733f2 = m108707b().m108733f(50, 10);
            if (iM108733f2 / 100 == 0) {
                sb2.append('0');
            }
            if (iM108733f2 / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iM108733f2);
            sb2.append(m108707b().m108730c(60, null).m108713b());
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
