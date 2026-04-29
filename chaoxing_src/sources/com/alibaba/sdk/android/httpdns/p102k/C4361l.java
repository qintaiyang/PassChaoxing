package com.alibaba.sdk.android.httpdns.p102k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p099h.C4336c;
import com.alibaba.sdk.android.httpdns.p100i.C4343g;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p103l.C4374l;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4361l implements C4356g.a {

    /* renamed from: a */
    private final C4336c f9249a;

    /* renamed from: a */
    private C4343g f9250a = null;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11542a(C4354e c4354e) {
        this.f9250a = new C4343g();
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11543a(C4354e c4354e, Object obj) {
        C4343g c4343g = this.f9250a;
        if (c4343g == null || this.f9249a == null) {
            return;
        }
        c4343g.m11530a(c4354e.m11560a(), c4354e.m11562b(), "http://".equals(c4354e.m11566c()), c4354e.m11565b());
        this.f9250a.mo11504c(c4354e.m11563b());
        this.f9250a.m11529e(c4354e.m11555a());
        this.f9250a.m11519a((int) (System.currentTimeMillis() - this.f9250a.mo11507a()));
        int i11 = 0;
        if (obj instanceof C4374l) {
            C4374l c4374l = (C4374l) obj;
            if (c4374l.m11623a() != null && c4374l.m11623a().length > 0) {
                i11 = 1;
            }
            if (c4374l.m11625b() != null && c4374l.m11625b().length > 0) {
                i11 |= 2;
            }
            this.f9250a.mo11503a(c4374l.m11623a(), c4374l.m11625b());
        }
        this.f9250a.mo11516b(i11);
        this.f9250a.m11525c(i11 == 0 ? 204 : 200);
        this.f9249a.m11499b(this.f9250a);
        this.f9250a = null;
    }

    public C4361l(C4336c c4336c) {
        this.f9249a = c4336c;
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11544a(C4354e c4354e, Throwable th2) {
        C4343g c4343g = this.f9250a;
        if (c4343g == null || this.f9249a == null) {
            return;
        }
        c4343g.m11530a(c4354e.m11560a(), c4354e.m11562b(), "http://".equals(c4354e.m11566c()), c4354e.m11565b());
        this.f9250a.mo11504c(c4354e.m11563b());
        this.f9250a.m11529e(c4354e.m11555a());
        this.f9250a.m11519a((int) (System.currentTimeMillis() - this.f9250a.mo11507a()));
        this.f9250a.mo11516b(0);
        if (th2 instanceof C4352c) {
            this.f9250a.m11525c(((C4352c) th2).m11547a());
            String message = th2.getMessage();
            C4343g c4343g2 = this.f9250a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c4343g2.mo11522b(message);
        } else {
            this.f9250a.m11525c(-1);
            this.f9250a.mo11522b(th2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + th2.getMessage());
        }
        this.f9249a.m11499b(this.f9250a);
        this.f9250a = null;
    }
}
