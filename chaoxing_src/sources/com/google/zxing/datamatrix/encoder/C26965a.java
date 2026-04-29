package com.google.zxing.datamatrix.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26965a implements InterfaceC26971g {
    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: a */
    public int mo108509a() {
        return 0;
    }

    /* renamed from: c */
    public static char m108508c(char c11, char c12) {
        if (C26974j.m108565h(c11) && C26974j.m108565h(c12)) {
            return (char) (((c11 - '0') * 10) + (c12 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c11 + c12);
    }

    @Override // com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: b */
    public void mo108510b(C26972h c26972h) {
        if (C26974j.m108558a(c26972h.m108540e(), c26972h.f101563f) >= 2) {
            c26972h.m108554s(m108508c(c26972h.m108540e().charAt(c26972h.f101563f), c26972h.m108540e().charAt(c26972h.f101563f + 1)));
            c26972h.f101563f += 2;
            return;
        }
        char cM108539d = c26972h.m108539d();
        int iM108573p = C26974j.m108573p(c26972h.m108540e(), c26972h.f101563f, mo108509a());
        if (iM108573p != mo108509a()) {
            if (iM108573p != 1) {
                if (iM108573p != 2) {
                    if (iM108573p != 3) {
                        if (iM108573p != 4) {
                            if (iM108573p == 5) {
                                c26972h.m108554s(C26974j.f101574c);
                                c26972h.m108551p(5);
                                return;
                            } else {
                                throw new IllegalStateException("Illegal mode: " + iM108573p);
                            }
                        }
                        c26972h.m108554s(C26974j.f101580i);
                        c26972h.m108551p(4);
                        return;
                    }
                    c26972h.m108554s(C26974j.f101578g);
                    c26972h.m108551p(3);
                    return;
                }
                c26972h.m108554s(C26974j.f101579h);
                c26972h.m108551p(2);
                return;
            }
            c26972h.m108554s(C26974j.f101573b);
            c26972h.m108551p(1);
            return;
        }
        if (C26974j.m108566i(cM108539d)) {
            c26972h.m108554s(C26974j.f101575d);
            c26972h.m108554s((char) (cM108539d - 127));
            c26972h.f101563f++;
        } else {
            c26972h.m108554s((char) (cM108539d + 1));
            c26972h.f101563f++;
        }
    }
}
