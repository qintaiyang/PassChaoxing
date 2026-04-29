package com.alibaba.sdk.android.httpdns.p069k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p066h.C3810c;
import com.alibaba.sdk.android.httpdns.p067i.C3811a;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;
import com.alibaba.sdk.android.httpdns.p070l.C3837a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3825b implements C3830g.a {

    /* renamed from: a */
    C3810c f7501a;

    /* renamed from: a */
    private C3811a f7502a;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8260a(C3828e c3828e) {
        this.f7502a = new C3811a();
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8261a(C3828e c3828e, Object obj) {
        C3811a c3811a = this.f7502a;
        if (c3811a == null || this.f7501a == null) {
            return;
        }
        c3811a.m8248a(c3828e.m8278a(), c3828e.m8280b(), "http://".equals(c3828e.m8284c()), c3828e.m8283b());
        this.f7502a.m8247e(c3828e.m8273a());
        this.f7502a.m8237a((int) (System.currentTimeMillis() - this.f7502a.mo8225a()));
        int i9 = 0;
        if (obj instanceof C3837a) {
            for (C3837a.a aVar : ((C3837a) obj).m8292a()) {
                if (aVar.m8294a() == RequestIpType.v4) {
                    i9 |= 1;
                } else if (aVar.m8294a() == RequestIpType.v6) {
                    i9 |= 2;
                }
            }
        }
        this.f7502a.mo8234b(i9);
        this.f7502a.m8243c(i9 == 0 ? 204 : 200);
        this.f7501a.m8217b(this.f7502a);
        this.f7502a = null;
    }

    public C3825b(C3810c c3810c) {
        this.f7501a = c3810c;
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8262a(C3828e c3828e, Throwable th) {
        C3811a c3811a = this.f7502a;
        if (c3811a == null || this.f7501a == null) {
            return;
        }
        c3811a.m8248a(c3828e.m8278a(), c3828e.m8280b(), "http://".equals(c3828e.m8284c()), c3828e.m8283b());
        this.f7502a.m8247e(c3828e.m8273a());
        this.f7502a.m8237a((int) (System.currentTimeMillis() - this.f7502a.mo8225a()));
        this.f7502a.mo8234b(0);
        if (th instanceof C3826c) {
            this.f7502a.m8243c(((C3826c) th).m8265a());
            String message = th.getMessage();
            C3811a c3811a2 = this.f7502a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c3811a2.mo8240b(message);
        } else {
            this.f7502a.m8243c(-1);
            this.f7502a.mo8240b(th.getClass().getSimpleName() + ":" + th.getMessage());
        }
        this.f7501a.m8217b(this.f7502a);
        this.f7502a = null;
    }
}
