package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C26954c;
import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.datamatrix.encoder.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26972h {

    /* renamed from: a */
    public final String f101558a;

    /* renamed from: b */
    public SymbolShapeHint f101559b;

    /* renamed from: c */
    public C26954c f101560c;

    /* renamed from: d */
    public C26954c f101561d;

    /* renamed from: e */
    public final StringBuilder f101562e;

    /* renamed from: f */
    public int f101563f;

    /* renamed from: g */
    public int f101564g;

    /* renamed from: h */
    public C26975k f101565h;

    /* renamed from: i */
    public int f101566i;

    /* renamed from: k */
    public void m108546k() {
        this.f101564g = -1;
    }

    /* renamed from: l */
    public void m108547l() {
        this.f101565h = null;
    }

    /* renamed from: a */
    public int m108536a() {
        return this.f101562e.length();
    }

    /* renamed from: b */
    public StringBuilder m108537b() {
        return this.f101562e;
    }

    /* renamed from: c */
    public char m108538c() {
        return this.f101558a.charAt(this.f101563f);
    }

    /* renamed from: d */
    public char m108539d() {
        return this.f101558a.charAt(this.f101563f);
    }

    /* renamed from: e */
    public String m108540e() {
        return this.f101558a;
    }

    /* renamed from: f */
    public int m108541f() {
        return this.f101564g;
    }

    /* renamed from: h */
    public C26975k m108543h() {
        return this.f101565h;
    }

    /* renamed from: i */
    public final int m108544i() {
        return this.f101558a.length() - this.f101566i;
    }

    /* renamed from: j */
    public boolean m108545j() {
        return this.f101563f < m108544i();
    }

    /* renamed from: m */
    public void m108548m(C26954c c26954c, C26954c c26954c2) {
        this.f101560c = c26954c;
        this.f101561d = c26954c2;
    }

    /* renamed from: n */
    public void m108549n(int i11) {
        this.f101566i = i11;
    }

    /* renamed from: o */
    public void m108550o(SymbolShapeHint symbolShapeHint) {
        this.f101559b = symbolShapeHint;
    }

    /* renamed from: p */
    public void m108551p(int i11) {
        this.f101564g = i11;
    }

    /* renamed from: r */
    public void m108553r(int i11) {
        C26975k c26975k = this.f101565h;
        if (c26975k == null || i11 > c26975k.m108585b()) {
            this.f101565h = C26975k.m108580o(i11, this.f101559b, this.f101560c, this.f101561d, true);
        }
    }

    /* renamed from: s */
    public void m108554s(char c11) {
        this.f101562e.append(c11);
    }

    /* renamed from: t */
    public void m108555t(String str) {
        this.f101562e.append(str);
    }

    public C26972h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i11 = 0; i11 < length; i11++) {
            char c11 = (char) (bytes[i11] & 255);
            if (c11 == '?' && str.charAt(i11) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c11);
        }
        this.f101558a = sb2.toString();
        this.f101559b = SymbolShapeHint.FORCE_NONE;
        this.f101562e = new StringBuilder(str.length());
        this.f101564g = -1;
    }

    /* renamed from: g */
    public int m108542g() {
        return m108544i() - this.f101563f;
    }

    /* renamed from: q */
    public void m108552q() {
        m108553r(m108536a());
    }
}
