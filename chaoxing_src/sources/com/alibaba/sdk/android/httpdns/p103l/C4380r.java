package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p102k.C4353d;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4355f;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p102k.C4361l;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4380r implements InterfaceC4371i {

    /* renamed from: a */
    private int f9365a = 30000;

    /* renamed from: a */
    private long f9366a = 0;

    /* renamed from: a */
    private final C4326b f9367a;

    /* renamed from: a */
    private final InterfaceC4381s f9368a;

    /* renamed from: a */
    private final C4385d f9369a;

    /* renamed from: a */
    public void m11662a() {
        this.f9366a = 0L;
    }

    @Override // com.alibaba.sdk.android.httpdns.p103l.InterfaceC4371i
    /* renamed from: a */
    public void mo11591a(C4326b c4326b, C4354e c4354e, InterfaceC4358i<C4374l> interfaceC4358i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f9366a < this.f9365a) {
            interfaceC4358i.mo11502a(C4396a.f9418a);
            return;
        }
        this.f9366a = jCurrentTimeMillis;
        try {
            c4326b.m11432b().execute(new C4355f(new C4356g(new C4356g(new C4353d(c4354e, new C4377o()), new C4361l(this.f9367a.m11418a())), new C4378p(c4326b, this.f9369a, this.f9368a)), interfaceC4358i));
        } catch (Throwable th2) {
            interfaceC4358i.mo11502a(th2);
        }
    }

    public C4380r(C4326b c4326b, C4385d c4385d, InterfaceC4381s interfaceC4381s) {
        this.f9369a = c4385d;
        this.f9368a = interfaceC4381s;
        this.f9367a = c4326b;
    }
}
