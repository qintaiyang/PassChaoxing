package com.alibaba.sdk.android.httpdns.p102k;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.p099h.C4336c;
import com.alibaba.sdk.android.httpdns.p100i.C4345i;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.k.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4362m implements C4356g.a {

    /* renamed from: a */
    private int f9251a;

    /* renamed from: a */
    private final C4336c f9252a;

    /* renamed from: a */
    private C4345i f9253a;

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11542a(C4354e c4354e) {
        C4345i c4345i = new C4345i();
        this.f9253a = c4345i;
        c4345i.m11532d(this.f9251a);
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11543a(C4354e c4354e, Object obj) {
        C4345i c4345i = this.f9253a;
        if (c4345i == null || this.f9252a == null) {
            return;
        }
        c4345i.m11519a((int) (System.currentTimeMillis() - this.f9253a.mo11507a()));
        this.f9253a.m11525c(200);
        this.f9252a.m11499b(this.f9253a);
        this.f9253a = null;
    }

    public C4362m(int i11, C4336c c4336c) {
        this.f9252a = c4336c;
        this.f9251a = i11;
    }

    @Override // com.alibaba.sdk.android.httpdns.p102k.C4356g.a
    /* renamed from: a */
    public void mo11544a(C4354e c4354e, Throwable th2) {
        C4345i c4345i = this.f9253a;
        if (c4345i == null || this.f9252a == null) {
            return;
        }
        c4345i.m11519a((int) (System.currentTimeMillis() - this.f9253a.mo11507a()));
        if (th2 instanceof C4352c) {
            this.f9253a.m11525c(((C4352c) th2).m11547a());
            String message = th2.getMessage();
            C4345i c4345i2 = this.f9253a;
            if (TextUtils.isEmpty(message)) {
                message = "Unknown";
            }
            c4345i2.mo11522b(message);
        } else {
            this.f9253a.m11525c(-1);
            this.f9253a.mo11522b(th2.getClass().getSimpleName() + Constants.COLON_SEPARATOR + th2.getMessage());
        }
        this.f9252a.m11499b(this.f9253a);
        this.f9253a = null;
    }
}
