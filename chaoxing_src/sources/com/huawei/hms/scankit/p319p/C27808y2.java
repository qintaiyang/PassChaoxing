package com.huawei.hms.scankit.p319p;

import java.nio.charset.StandardCharsets;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27808y2 {

    /* renamed from: a */
    private final String f104933a;

    /* renamed from: b */
    private EnumC27621e7 f104934b;

    /* renamed from: c */
    private C27686l2 f104935c;

    /* renamed from: d */
    private C27686l2 f104936d;

    /* renamed from: e */
    private final StringBuilder f104937e;

    /* renamed from: f */
    int f104938f;

    /* renamed from: g */
    private int f104939g;

    /* renamed from: h */
    private C27611d7 f104940h;

    /* renamed from: i */
    private int f104941i;

    /* renamed from: a */
    public void m112401a(EnumC27621e7 enumC27621e7) {
        this.f104934b = enumC27621e7;
    }

    /* renamed from: b */
    public StringBuilder m112404b() {
        return this.f104937e;
    }

    /* renamed from: c */
    public char m112406c() {
        return this.f104933a.charAt(this.f104938f);
    }

    /* renamed from: j */
    public void m112413j() {
        this.f104939g = -1;
    }

    /* renamed from: k */
    public void m112414k() {
        this.f104940h = null;
    }

    /* renamed from: h */
    private int m112397h() {
        return this.f104933a.length() - this.f104941i;
    }

    /* renamed from: a */
    public void m112402a(C27686l2 c27686l2, C27686l2 c27686l22) {
        this.f104935c = c27686l2;
        this.f104936d = c27686l22;
    }

    /* renamed from: b */
    public void m112405b(int i11) {
        this.f104939g = i11;
    }

    /* renamed from: c */
    public void m112407c(int i11) {
        C27611d7 c27611d7 = this.f104940h;
        if (c27611d7 == null || i11 > c27611d7.m111245a()) {
            this.f104940h = C27611d7.m111242a(i11, this.f104934b, this.f104935c, this.f104936d, true);
        }
    }

    /* renamed from: d */
    public String m112408d() {
        return this.f104933a;
    }

    /* renamed from: e */
    public int m112409e() {
        return this.f104939g;
    }

    /* renamed from: g */
    public C27611d7 m112411g() {
        return this.f104940h;
    }

    /* renamed from: i */
    public boolean m112412i() {
        return this.f104938f < m112397h();
    }

    public C27808y2(String str) {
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
        this.f104933a = sb2.toString();
        this.f104934b = EnumC27621e7.FORCE_NONE;
        this.f104937e = new StringBuilder(str.length());
        this.f104939g = -1;
    }

    /* renamed from: f */
    public int m112410f() {
        return m112397h() - this.f104938f;
    }

    /* renamed from: l */
    public void m112415l() {
        m112407c(m112398a());
    }

    /* renamed from: a */
    public void m112400a(int i11) {
        this.f104941i = i11;
    }

    /* renamed from: a */
    public void m112403a(String str) {
        this.f104937e.append(str);
    }

    /* renamed from: a */
    public void m112399a(char c11) {
        this.f104937e.append(c11);
    }

    /* renamed from: a */
    public int m112398a() {
        return this.f104937e.length();
    }
}
