package com.google.zxing.oned.rss.expanded.decoders;

import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27018h extends AbstractC27020j {

    /* renamed from: c */
    public static final int f101754c = 40;

    /* renamed from: e */
    public static void m108702e(StringBuilder sb2, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < 13; i13++) {
            int iCharAt = sb2.charAt(i13 + i11) - '0';
            if ((i13 & 1) == 0) {
                iCharAt *= 3;
            }
            i12 += iCharAt;
        }
        int i14 = 10 - (i12 % 10);
        sb2.append(i14 != 10 ? i14 : 0);
    }

    /* renamed from: g */
    public final void m108704g(StringBuilder sb2, int i11, int i12) {
        for (int i13 = 0; i13 < 4; i13++) {
            int iM108733f = m108707b().m108733f((i13 * 10) + i11, 10);
            if (iM108733f / 100 == 0) {
                sb2.append('0');
            }
            if (iM108733f / 10 == 0) {
                sb2.append('0');
            }
            sb2.append(iM108733f);
        }
        m108702e(sb2, i12);
    }

    /* renamed from: f */
    public final void m108703f(StringBuilder sb2, int i11) {
        sb2.append("(01)");
        int length = sb2.length();
        sb2.append('9');
        m108704g(sb2, i11, length);
    }

    public AbstractC27018h(C33701a c33701a) {
        super(c33701a);
    }
}
