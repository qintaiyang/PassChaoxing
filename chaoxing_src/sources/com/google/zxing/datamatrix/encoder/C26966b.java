package com.google.zxing.datamatrix.encoder;

import p501d1.InterfaceC32369r;
import p732l3.C37313d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26966b implements InterfaceC26971g {
    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: a */
    public int mo108509a() {
        return 5;
    }

    /* renamed from: c */
    public static char m108511c(char c11, int i11) {
        int i12 = c11 + ((i11 * InterfaceC32369r.f125137C0) % 255) + 1;
        return i12 <= 255 ? (char) i12 : (char) (i12 - 256);
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: b */
    public void mo108510b(C26972h c26972h) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!c26972h.m108545j()) {
                break;
            }
            sb2.append(c26972h.m108539d());
            c26972h.f101563f++;
            if (C26974j.m108573p(c26972h.m108540e(), c26972h.f101563f, mo108509a()) != mo108509a()) {
                c26972h.m108551p(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iM108536a = c26972h.m108536a() + length + 1;
        c26972h.m108553r(iM108536a);
        boolean z11 = c26972h.m108543h().m108585b() - iM108536a > 0;
        if (c26972h.m108545j() || z11) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb2.setCharAt(0, (char) ((length / 250) + C37313d.f137844j));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            c26972h.m108554s(m108511c(sb2.charAt(i11), c26972h.m108536a() + 1));
        }
    }
}
