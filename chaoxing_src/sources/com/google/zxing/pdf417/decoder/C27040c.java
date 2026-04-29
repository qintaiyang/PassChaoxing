package com.google.zxing.pdf417.decoder;

import com.google.zxing.C26985l;
import com.google.zxing.NotFoundException;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.pdf417.decoder.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27040c {

    /* renamed from: a */
    public final C33702b f101838a;

    /* renamed from: b */
    public final C26985l f101839b;

    /* renamed from: c */
    public final C26985l f101840c;

    /* renamed from: d */
    public final C26985l f101841d;

    /* renamed from: e */
    public final C26985l f101842e;

    /* renamed from: f */
    public final int f101843f;

    /* renamed from: g */
    public final int f101844g;

    /* renamed from: h */
    public final int f101845h;

    /* renamed from: i */
    public final int f101846i;

    public C27040c(C33702b c33702b, C26985l c26985l, C26985l c26985l2, C26985l c26985l3, C26985l c26985l4) throws NotFoundException {
        boolean z11 = c26985l == null || c26985l2 == null;
        boolean z12 = c26985l3 == null || c26985l4 == null;
        if (z11 && z12) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z11) {
            c26985l = new C26985l(0.0f, c26985l3.m108621d());
            c26985l2 = new C26985l(0.0f, c26985l4.m108621d());
        } else if (z12) {
            c26985l3 = new C26985l(c33702b.m136474o() - 1, c26985l.m108621d());
            c26985l4 = new C26985l(c33702b.m136474o() - 1, c26985l2.m108621d());
        }
        this.f101838a = c33702b;
        this.f101839b = c26985l;
        this.f101840c = c26985l2;
        this.f101841d = c26985l3;
        this.f101842e = c26985l4;
        this.f101843f = (int) Math.min(c26985l.m108620c(), c26985l2.m108620c());
        this.f101844g = (int) Math.max(c26985l3.m108620c(), c26985l4.m108620c());
        this.f101845h = (int) Math.min(c26985l.m108621d(), c26985l3.m108621d());
        this.f101846i = (int) Math.max(c26985l2.m108621d(), c26985l4.m108621d());
    }

    /* renamed from: j */
    public static C27040c m108781j(C27040c c27040c, C27040c c27040c2) throws NotFoundException {
        return c27040c == null ? c27040c2 : c27040c2 == null ? c27040c : new C27040c(c27040c.f101838a, c27040c.f101839b, c27040c.f101840c, c27040c2.f101841d, c27040c2.f101842e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27040c m108782a(int i11, int i12, boolean z11) throws NotFoundException {
        C26985l c26985l;
        C26985l c26985l2;
        C26985l c26985l3;
        C26985l c26985l4;
        C26985l c26985l5 = this.f101839b;
        C26985l c26985l6 = this.f101840c;
        C26985l c26985l7 = this.f101841d;
        C26985l c26985l8 = this.f101842e;
        if (i11 > 0) {
            C26985l c26985l9 = z11 ? c26985l5 : c26985l7;
            int iM108621d = ((int) c26985l9.m108621d()) - i11;
            if (iM108621d < 0) {
                iM108621d = 0;
            }
            C26985l c26985l10 = new C26985l(c26985l9.m108620c(), iM108621d);
            if (!z11) {
                c26985l2 = c26985l10;
                c26985l = c26985l5;
                if (i12 <= 0) {
                    C26985l c26985l11 = z11 ? this.f101840c : this.f101842e;
                    int iM108621d2 = ((int) c26985l11.m108621d()) + i12;
                    if (iM108621d2 >= this.f101838a.m136470k()) {
                        iM108621d2 = this.f101838a.m136470k() - 1;
                    }
                    C26985l c26985l12 = new C26985l(c26985l11.m108620c(), iM108621d2);
                    if (!z11) {
                        c26985l4 = c26985l12;
                        c26985l3 = c26985l6;
                        return new C27040c(this.f101838a, c26985l, c26985l3, c26985l2, c26985l4);
                    }
                    c26985l3 = c26985l12;
                } else {
                    c26985l3 = c26985l6;
                }
                c26985l4 = c26985l8;
                return new C27040c(this.f101838a, c26985l, c26985l3, c26985l2, c26985l4);
            }
            c26985l = c26985l10;
        } else {
            c26985l = c26985l5;
        }
        c26985l2 = c26985l7;
        if (i12 <= 0) {
        }
        c26985l4 = c26985l8;
        return new C27040c(this.f101838a, c26985l, c26985l3, c26985l2, c26985l4);
    }

    /* renamed from: b */
    public C26985l m108783b() {
        return this.f101840c;
    }

    /* renamed from: c */
    public C26985l m108784c() {
        return this.f101842e;
    }

    /* renamed from: d */
    public int m108785d() {
        return this.f101844g;
    }

    /* renamed from: e */
    public int m108786e() {
        return this.f101846i;
    }

    /* renamed from: f */
    public int m108787f() {
        return this.f101843f;
    }

    /* renamed from: g */
    public int m108788g() {
        return this.f101845h;
    }

    /* renamed from: h */
    public C26985l m108789h() {
        return this.f101839b;
    }

    /* renamed from: i */
    public C26985l m108790i() {
        return this.f101841d;
    }

    public C27040c(C27040c c27040c) {
        this.f101838a = c27040c.f101838a;
        this.f101839b = c27040c.f101839b;
        this.f101840c = c27040c.f101840c;
        this.f101841d = c27040c.f101841d;
        this.f101842e = c27040c.f101842e;
        this.f101843f = c27040c.f101843f;
        this.f101844g = c27040c.f101844g;
        this.f101845h = c27040c.f101845h;
        this.f101846i = c27040c.f101846i;
    }
}
