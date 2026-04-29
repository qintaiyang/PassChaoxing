package com.google.zxing;

import p637hx.C33701a;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26953b {

    /* renamed from: a */
    public final AbstractC26950a f101509a;

    /* renamed from: b */
    public C33702b f101510b;

    /* renamed from: a */
    public C26953b m108401a(int i11, int i12, int i13, int i14) {
        return new C26953b(this.f101509a.mo108382a(this.f101509a.m108386e().mo108412a(i11, i12, i13, i14)));
    }

    /* renamed from: b */
    public C33702b m108402b() throws NotFoundException {
        if (this.f101510b == null) {
            this.f101510b = this.f101509a.mo108383b();
        }
        return this.f101510b;
    }

    /* renamed from: c */
    public C33701a m108403c(int i11, C33701a c33701a) throws NotFoundException {
        return this.f101509a.mo108384c(i11, c33701a);
    }

    /* renamed from: d */
    public int m108404d() {
        return this.f101509a.m108385d();
    }

    /* renamed from: e */
    public int m108405e() {
        return this.f101509a.m108387f();
    }

    /* renamed from: f */
    public boolean m108406f() {
        return this.f101509a.m108386e().mo108416g();
    }

    /* renamed from: g */
    public boolean m108407g() {
        return this.f101509a.m108386e().mo108417h();
    }

    /* renamed from: h */
    public C26953b m108408h() {
        return new C26953b(this.f101509a.mo108382a(this.f101509a.m108386e().mo108418i()));
    }

    /* renamed from: i */
    public C26953b m108409i() {
        return new C26953b(this.f101509a.mo108382a(this.f101509a.m108386e().mo108419j()));
    }

    public C26953b(AbstractC26950a abstractC26950a) {
        if (abstractC26950a != null) {
            this.f101509a = abstractC26950a;
            return;
        }
        throw new IllegalArgumentException("Binarizer must be non-null.");
    }

    public String toString() {
        try {
            return m108402b().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
