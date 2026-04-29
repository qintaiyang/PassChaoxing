package com.google.zxing.datamatrix.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26970f implements InterfaceC26971g {
    /* renamed from: e */
    public static void m108535e(C26972h c26972h, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z11 = true;
            if (length == 1) {
                c26972h.m108552q();
                int iM108585b = c26972h.m108543h().m108585b() - c26972h.m108536a();
                int iM108542g = c26972h.m108542g();
                if (iM108542g > iM108585b) {
                    c26972h.m108553r(c26972h.m108536a() + 1);
                    iM108585b = c26972h.m108543h().m108585b() - c26972h.m108536a();
                }
                if (iM108542g <= iM108585b && iM108585b <= 2) {
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i11 = length - 1;
            String strM108534d = m108534d(charSequence);
            if (c26972h.m108545j() || i11 > 2) {
                z11 = false;
            }
            if (i11 <= 2) {
                c26972h.m108553r(c26972h.m108536a() + i11);
                if (c26972h.m108543h().m108585b() - c26972h.m108536a() >= 3) {
                    c26972h.m108553r(c26972h.m108536a() + strM108534d.length());
                    z11 = false;
                }
            }
            if (z11) {
                c26972h.m108547l();
                c26972h.f101563f -= i11;
            } else {
                c26972h.m108555t(strM108534d);
            }
        } finally {
            c26972h.m108551p(0);
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: a */
    public int mo108509a() {
        return 4;
    }

    /* renamed from: c */
    public static void m108533c(char c11, StringBuilder sb2) {
        if (c11 >= ' ' && c11 <= '?') {
            sb2.append(c11);
        } else if (c11 < '@' || c11 > '^') {
            C26974j.m108564g(c11);
        } else {
            sb2.append((char) (c11 - '@'));
        }
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: b */
    public void mo108510b(C26972h c26972h) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c26972h.m108545j()) {
                break;
            }
            m108533c(c26972h.m108539d(), sb2);
            c26972h.f101563f++;
            if (sb2.length() >= 4) {
                c26972h.m108555t(m108534d(sb2));
                sb2.delete(0, 4);
                if (C26974j.m108573p(c26972h.m108540e(), c26972h.f101563f, mo108509a()) != mo108509a()) {
                    c26972h.m108551p(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        m108535e(c26972h, sb2);
    }

    /* renamed from: d */
    private static String m108534d(CharSequence charSequence) {
        char cCharAt;
        char cCharAt2;
        int length = charSequence.length();
        if (length != 0) {
            char cCharAt3 = 0;
            char cCharAt4 = charSequence.charAt(0);
            if (length >= 2) {
                cCharAt = charSequence.charAt(1);
            } else {
                cCharAt = 0;
            }
            if (length >= 3) {
                cCharAt2 = charSequence.charAt(2);
            } else {
                cCharAt2 = 0;
            }
            if (length >= 4) {
                cCharAt3 = charSequence.charAt(3);
            }
            int i11 = (cCharAt4 << 18) + (cCharAt << '\f') + (cCharAt2 << 6) + cCharAt3;
            char c11 = (char) ((i11 >> 16) & 255);
            char c12 = (char) ((i11 >> 8) & 255);
            char c13 = (char) (i11 & 255);
            StringBuilder sb2 = new StringBuilder(3);
            sb2.append(c11);
            if (length >= 2) {
                sb2.append(c12);
            }
            if (length >= 3) {
                sb2.append(c13);
            }
            return sb2.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
