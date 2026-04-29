package com.efs.sdk.memleaksdk.monitor.internal;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25672r {

    /* renamed from: a */
    final byte[] f98177a;

    /* renamed from: b */
    int f98178b;

    /* renamed from: c */
    int f98179c;

    /* renamed from: d */
    boolean f98180d;

    /* renamed from: e */
    boolean f98181e;

    /* renamed from: f */
    C25672r f98182f;

    /* renamed from: g */
    C25672r f98183g;

    public C25672r() {
        this.f98177a = new byte[8192];
        this.f98181e = true;
        this.f98180d = false;
    }

    /* renamed from: a */
    public C25672r m105029a() {
        this.f98180d = true;
        return new C25672r(this.f98177a, this.f98178b, this.f98179c, true, false);
    }

    /* renamed from: b */
    public C25672r m105033b() {
        C25672r c25672r = this.f98182f;
        C25672r c25672r2 = c25672r != this ? c25672r : null;
        C25672r c25672r3 = this.f98183g;
        c25672r3.f98182f = c25672r;
        this.f98182f.f98183g = c25672r3;
        this.f98182f = null;
        this.f98183g = null;
        return c25672r2;
    }

    /* renamed from: c */
    public void m105034c() {
        C25672r c25672r = this.f98183g;
        if (c25672r == this) {
            throw new IllegalStateException();
        }
        if (c25672r.f98181e) {
            int i11 = this.f98179c - this.f98178b;
            if (i11 > (8192 - c25672r.f98179c) + (c25672r.f98180d ? 0 : c25672r.f98178b)) {
                return;
            }
            m105032a(c25672r, i11);
            m105033b();
            C25673s.m105036a(this);
        }
    }

    /* renamed from: a */
    public C25672r m105031a(C25672r c25672r) {
        c25672r.f98183g = this;
        c25672r.f98182f = this.f98182f;
        this.f98182f.f98183g = c25672r;
        this.f98182f = c25672r;
        return c25672r;
    }

    public C25672r(byte[] bArr, int i11, int i12, boolean z11, boolean z12) {
        this.f98177a = bArr;
        this.f98178b = i11;
        this.f98179c = i12;
        this.f98180d = z11;
        this.f98181e = z12;
    }

    /* renamed from: a */
    public C25672r m105030a(int i11) {
        C25672r c25672rM105035a;
        if (i11 > 0 && i11 <= this.f98179c - this.f98178b) {
            if (i11 >= 1024) {
                c25672rM105035a = m105029a();
            } else {
                c25672rM105035a = C25673s.m105035a();
                System.arraycopy(this.f98177a, this.f98178b, c25672rM105035a.f98177a, 0, i11);
            }
            c25672rM105035a.f98179c = c25672rM105035a.f98178b + i11;
            this.f98178b += i11;
            this.f98183g.m105031a(c25672rM105035a);
            return c25672rM105035a;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m105032a(C25672r c25672r, int i11) {
        if (c25672r.f98181e) {
            int i12 = c25672r.f98179c;
            if (i12 + i11 > 8192) {
                if (!c25672r.f98180d) {
                    int i13 = c25672r.f98178b;
                    if ((i12 + i11) - i13 <= 8192) {
                        byte[] bArr = c25672r.f98177a;
                        System.arraycopy(bArr, i13, bArr, 0, i12 - i13);
                        c25672r.f98179c -= c25672r.f98178b;
                        c25672r.f98178b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f98177a, this.f98178b, c25672r.f98177a, c25672r.f98179c, i11);
            c25672r.f98179c += i11;
            this.f98178b += i11;
            return;
        }
        throw new IllegalArgumentException();
    }
}
