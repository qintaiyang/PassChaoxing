package com.alibaba.sdk.android.httpdns.p102k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.p099h.C4336c;
import com.alibaba.sdk.android.httpdns.p100i.C4337a;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p103l.C4363a;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4351b implements C4356g.a {

    /* renamed from: a */
    C4336c f9228a;

    /* renamed from: a */
    private C4337a f9229a;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11542a(C4354e c4354e) {
        this.f9229a = new C4337a();
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11543a(C4354e c4354e, Object obj) {
        C4337a c4337a = this.f9229a;
        if (c4337a == null || this.f9228a == null) {
            return;
        }
        c4337a.m11530a(c4354e.m11560a(), c4354e.m11562b(), "http://".equals(c4354e.m11566c()), c4354e.m11565b());
        this.f9229a.m11529e(c4354e.m11555a());
        this.f9229a.m11519a((int) (System.currentTimeMillis() - this.f9229a.mo11507a()));
        int i11 = 0;
        if (obj instanceof C4363a) {
            for (C4363a.a aVar : ((C4363a) obj).m11574a()) {
                if (aVar.m11576a() == RequestIpType.v4) {
                    i11 |= 1;
                } else if (aVar.m11576a() == RequestIpType.v6) {
                    i11 |= 2;
                }
            }
        }
        this.f9229a.mo11516b(i11);
        this.f9229a.m11525c(i11 == 0 ? 204 : 200);
        this.f9228a.m11499b(this.f9229a);
        this.f9229a = null;
    }

    public C4351b(C4336c c4336c) {
        this.f9228a = c4336c;
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11544a(C4354e c4354e, Throwable th2) {
        C4337a c4337a = this.f9229a;
        if (c4337a == null || this.f9228a == null) {
            return;
        }
        c4337a.m11530a(c4354e.m11560a(), c4354e.m11562b(), "http://".equals(c4354e.m11566c()), c4354e.m11565b());
        this.f9229a.m11529e(c4354e.m11555a());
        this.f9229a.m11519a((int) (System.currentTimeMillis() - this.f9229a.mo11507a()));
        this.f9229a.mo11516b(0);
        if (th2 instanceof C4352c) {
            this.f9229a.m11525c(((C4352c) th2).m11547a());
            String message = th2.getMessage();
            C4337a c4337a2 = this.f9229a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c4337a2.mo11522b(message);
        } else {
            this.f9229a.m11525c(-1);
            this.f9229a.mo11522b(th2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + th2.getMessage());
        }
        this.f9228a.m11499b(this.f9229a);
        this.f9229a = null;
    }
}
