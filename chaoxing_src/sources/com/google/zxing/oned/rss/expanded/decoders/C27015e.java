package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27015e extends AbstractC27019i {

    /* renamed from: f */
    public static final int f101746f = 8;

    /* renamed from: g */
    public static final int f101747g = 20;

    /* renamed from: h */
    public static final int f101748h = 16;

    /* renamed from: d */
    public final String f101749d;

    /* renamed from: e */
    public final String f101750e;

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27019i
    /* renamed from: h */
    public void mo108698h(StringBuilder sb2, int i11) {
        sb2.append('(');
        sb2.append(this.f101750e);
        sb2.append(i11 / 100000);
        sb2.append(')');
    }

    public C27015e(C33701a c33701a, String str, String str2) {
        super(c33701a);
        this.f101749d = str2;
        this.f101750e = str;
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27020j
    /* renamed from: d */
    public String mo108700d() throws NotFoundException {
        if (m108708c().m136450n() == 84) {
            StringBuilder sb2 = new StringBuilder();
            m108703f(sb2, 8);
            m108705j(sb2, 48, 20);
            m108701k(sb2, 68);
            return sb2.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractC27019i
    /* renamed from: i */
    public int mo108699i(int i11) {
        return i11 % 100000;
    }

    /* renamed from: k */
    public final void m108701k(StringBuilder sb2, int i11) {
        int iM108733f = m108707b().m108733f(i11, 16);
        if (iM108733f == 38400) {
            return;
        }
        sb2.append('(');
        sb2.append(this.f101749d);
        sb2.append(')');
        int i12 = iM108733f % 32;
        int i13 = iM108733f / 32;
        int i14 = (i13 % 12) + 1;
        int i15 = i13 / 12;
        if (i15 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i15);
        if (i14 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i14);
        if (i12 / 10 == 0) {
            sb2.append('0');
        }
        sb2.append(i12);
    }
}
