package com.google.zxing.datamatrix.encoder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26977m extends C26967c {
    @Override // com.google.zxing.datamatrix.encoder.C26967c, com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: a */
    public int mo108509a() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C26967c, com.google.zxing.datamatrix.encoder.InterfaceC26971g
    /* renamed from: b */
    public void mo108510b(C26972h c26972h) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c26972h.m108545j()) {
                break;
            }
            char cM108539d = c26972h.m108539d();
            c26972h.f101563f++;
            mo108515d(cM108539d, sb2);
            if (sb2.length() % 3 == 0) {
                C26967c.m108513h(c26972h, sb2);
                if (C26974j.m108573p(c26972h.m108540e(), c26972h.f101563f, mo108509a()) != mo108509a()) {
                    c26972h.m108551p(0);
                    break;
                }
            }
        }
        mo108517g(c26972h, sb2);
    }

    @Override // com.google.zxing.datamatrix.encoder.C26967c
    /* renamed from: d */
    public int mo108515d(char c11, StringBuilder sb2) {
        if (c11 == '\r') {
            sb2.append((char) 0);
        } else if (c11 == ' ') {
            sb2.append((char) 3);
        } else if (c11 == '*') {
            sb2.append((char) 1);
        } else if (c11 == '>') {
            sb2.append((char) 2);
        } else if (c11 >= '0' && c11 <= '9') {
            sb2.append((char) (c11 - ','));
        } else if (c11 < 'A' || c11 > 'Z') {
            C26974j.m108564g(c11);
        } else {
            sb2.append((char) (c11 - '3'));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C26967c
    /* renamed from: g */
    public void mo108517g(C26972h c26972h, StringBuilder sb2) {
        c26972h.m108552q();
        int iM108585b = c26972h.m108543h().m108585b() - c26972h.m108536a();
        c26972h.f101563f -= sb2.length();
        if (c26972h.m108542g() > 1 || iM108585b > 1 || c26972h.m108542g() != iM108585b) {
            c26972h.m108554s((char) 254);
        }
        if (c26972h.m108541f() < 0) {
            c26972h.m108551p(0);
        }
    }
}
