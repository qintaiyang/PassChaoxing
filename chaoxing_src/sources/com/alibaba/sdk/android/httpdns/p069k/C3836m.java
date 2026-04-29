package com.alibaba.sdk.android.httpdns.p069k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p066h.C3810c;
import com.alibaba.sdk.android.httpdns.p067i.C3819i;
import com.alibaba.sdk.android.httpdns.p069k.C3830g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3836m implements C3830g.a {

    /* renamed from: a */
    private int f7524a;

    /* renamed from: a */
    private final C3810c f7525a;

    /* renamed from: a */
    private C3819i f7526a;

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8260a(C3828e c3828e) {
        C3819i c3819i = new C3819i();
        this.f7526a = c3819i;
        c3819i.m8250d(this.f7524a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8261a(C3828e c3828e, Object obj) {
        C3819i c3819i = this.f7526a;
        if (c3819i == null || this.f7525a == null) {
            return;
        }
        c3819i.m8237a((int) (System.currentTimeMillis() - this.f7526a.mo8225a()));
        this.f7526a.m8243c(200);
        this.f7525a.m8217b(this.f7526a);
        this.f7526a = null;
    }

    public C3836m(int i9, C3810c c3810c) {
        this.f7525a = c3810c;
        this.f7524a = i9;
    }

    @Override // com.alibaba.sdk.android.httpdns.p069k.C3830g.a
    /* renamed from: a */
    public void mo8262a(C3828e c3828e, Throwable th) {
        C3819i c3819i = this.f7526a;
        if (c3819i == null || this.f7525a == null) {
            return;
        }
        c3819i.m8237a((int) (System.currentTimeMillis() - this.f7526a.mo8225a()));
        if (th instanceof C3826c) {
            this.f7526a.m8243c(((C3826c) th).m8265a());
            String message = th.getMessage();
            C3819i c3819i2 = this.f7526a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c3819i2.mo8240b(message);
        } else {
            this.f7526a.m8243c(-1);
            this.f7526a.mo8240b(th.getClass().getSimpleName() + ":" + th.getMessage());
        }
        this.f7525a.m8217b(this.f7526a);
        this.f7526a = null;
    }
}
