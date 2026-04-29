package com.alibaba.sdk.android.httpdns.p069k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p066h.C3810c;
import com.alibaba.sdk.android.httpdns.p067i.C3817g;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p070l.C3848l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3835l implements C3830g.a {

    /* renamed from: a */
    private final C3810c f7522a;

    /* renamed from: a */
    private C3817g f7523a = null;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8260a(C3828e c3828e) {
        this.f7523a = new C3817g();
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8261a(C3828e c3828e, Object obj) {
        C3817g c3817g = this.f7523a;
        if (c3817g == null || this.f7522a == null) {
            return;
        }
        c3817g.m8248a(c3828e.m8278a(), c3828e.m8280b(), "http://".equals(c3828e.m8284c()), c3828e.m8283b());
        this.f7523a.mo8222c(c3828e.m8281b());
        this.f7523a.m8247e(c3828e.m8273a());
        this.f7523a.m8237a((int) (System.currentTimeMillis() - this.f7523a.mo8225a()));
        int i9 = 0;
        if (obj instanceof C3848l) {
            C3848l c3848l = (C3848l) obj;
            if (c3848l.m8341a() != null && c3848l.m8341a().length > 0) {
                i9 = 1;
            }
            if (c3848l.m8343b() != null && c3848l.m8343b().length > 0) {
                i9 |= 2;
            }
            this.f7523a.mo8221a(c3848l.m8341a(), c3848l.m8343b());
        }
        this.f7523a.mo8234b(i9);
        this.f7523a.m8243c(i9 == 0 ? 204 : 200);
        this.f7522a.m8217b(this.f7523a);
        this.f7523a = null;
    }

    public C3835l(C3810c c3810c) {
        this.f7522a = c3810c;
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8262a(C3828e c3828e, Throwable th) {
        C3817g c3817g = this.f7523a;
        if (c3817g == null || this.f7522a == null) {
            return;
        }
        c3817g.m8248a(c3828e.m8278a(), c3828e.m8280b(), "http://".equals(c3828e.m8284c()), c3828e.m8283b());
        this.f7523a.mo8222c(c3828e.m8281b());
        this.f7523a.m8247e(c3828e.m8273a());
        this.f7523a.m8237a((int) (System.currentTimeMillis() - this.f7523a.mo8225a()));
        this.f7523a.mo8234b(0);
        if (th instanceof C3826c) {
            this.f7523a.m8243c(((C3826c) th).m8265a());
            String message = th.getMessage();
            C3817g c3817g2 = this.f7523a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c3817g2.mo8240b(message);
        } else {
            this.f7523a.m8243c(-1);
            this.f7523a.mo8240b(th.getClass().getSimpleName() + ":" + th.getMessage());
        }
        this.f7522a.m8217b(this.f7523a);
        this.f7523a = null;
    }
}
