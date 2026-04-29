package com.meizu.p371x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C29047j {

    /* renamed from: a */
    final byte[] f109385a;

    /* renamed from: b */
    int f109386b;

    /* renamed from: c */
    int f109387c;

    /* renamed from: d */
    boolean f109388d;

    /* renamed from: e */
    final boolean f109389e;

    /* renamed from: f */
    C29047j f109390f;

    /* renamed from: g */
    C29047j f109391g;

    public C29047j() {
        this.f109385a = new byte[2048];
        this.f109389e = true;
        this.f109388d = false;
    }

    /* renamed from: a */
    public C29047j m116474a(int i11) {
        if (i11 <= 0 || i11 > this.f109387c - this.f109386b) {
            throw new IllegalArgumentException();
        }
        C29047j c29047j = new C29047j(this);
        c29047j.f109387c = c29047j.f109386b + i11;
        this.f109386b += i11;
        this.f109391g.m116475a(c29047j);
        return c29047j;
    }

    public C29047j(C29047j c29047j) {
        this(c29047j.f109385a, c29047j.f109386b, c29047j.f109387c);
    }

    /* renamed from: a */
    public C29047j m116475a(C29047j c29047j) {
        c29047j.f109391g = this;
        c29047j.f109390f = this.f109390f;
        this.f109390f.f109391g = c29047j;
        this.f109390f = c29047j;
        return c29047j;
    }

    /* renamed from: b */
    public C29047j m116478b() {
        C29047j c29047j = this.f109390f;
        C29047j c29047j2 = c29047j != this ? c29047j : null;
        C29047j c29047j3 = this.f109391g;
        c29047j3.f109390f = c29047j;
        this.f109390f.f109391g = c29047j3;
        this.f109390f = null;
        this.f109391g = null;
        return c29047j2;
    }

    public C29047j(byte[] bArr, int i11, int i12) {
        this.f109385a = bArr;
        this.f109386b = i11;
        this.f109387c = i12;
        this.f109389e = false;
        this.f109388d = true;
    }

    /* renamed from: a */
    public void m116476a() {
        C29047j c29047j = this.f109391g;
        if (c29047j == this) {
            throw new IllegalStateException();
        }
        if (c29047j.f109389e) {
            int i11 = this.f109387c - this.f109386b;
            if (i11 > (2048 - c29047j.f109387c) + (c29047j.f109388d ? 0 : c29047j.f109386b)) {
                return;
            }
            m116477a(c29047j, i11);
            m116478b();
            C29048k.m116480a(this);
        }
    }

    /* renamed from: a */
    public void m116477a(C29047j c29047j, int i11) {
        if (!c29047j.f109389e) {
            throw new IllegalArgumentException();
        }
        int i12 = c29047j.f109387c;
        int i13 = i12 + i11;
        if (i13 > 2048) {
            if (c29047j.f109388d) {
                throw new IllegalArgumentException();
            }
            int i14 = c29047j.f109386b;
            if (i13 - i14 > 2048) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c29047j.f109385a;
            System.arraycopy(bArr, i14, bArr, 0, i12 - i14);
            c29047j.f109387c -= c29047j.f109386b;
            c29047j.f109386b = 0;
        }
        System.arraycopy(this.f109385a, this.f109386b, c29047j.f109385a, c29047j.f109387c, i11);
        c29047j.f109387c += i11;
        this.f109386b += i11;
    }
}
