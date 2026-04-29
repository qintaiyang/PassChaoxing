package com.unicom.online.account.kernel;

/* renamed from: com.unicom.online.account.kernel.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31541c {

    /* renamed from: a */
    public int f121050a;

    /* renamed from: b */
    public long f121051b;

    /* renamed from: c */
    public long f121052c;

    /* renamed from: d */
    public int f121053d;

    /* renamed from: e */
    public C31545g f121054e;

    /* renamed from: f */
    public C31545g f121055f;

    /* renamed from: g */
    public C31545g f121056g;

    /* renamed from: h */
    public C31545g f121057h;

    /* renamed from: a */
    public final void m127428a(C31545g c31545g) {
        int i11 = this.f121053d + 1;
        this.f121053d = i11;
        if (i11 == 1) {
            this.f121054e = c31545g;
            return;
        }
        if (i11 == 2) {
            this.f121055f = c31545g;
        } else if (i11 == 3) {
            this.f121056g = c31545g;
        } else {
            if (i11 != 4) {
                return;
            }
            this.f121057h = c31545g;
        }
    }

    public final String toString() {
        return "{ifProtal:" + this.f121050a + ", step1:" + this.f121054e + ", step2:" + this.f121055f + ", step3:" + this.f121056g + ", step4:" + this.f121057h + '}';
    }
}
