package com.alibaba.sdk.android.httpdns.p103l;

import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p102k.C4353d;
import com.alibaba.sdk.android.httpdns.p102k.C4354e;
import com.alibaba.sdk.android.httpdns.p102k.C4355f;
import com.alibaba.sdk.android.httpdns.p102k.C4356g;
import com.alibaba.sdk.android.httpdns.p102k.C4360k;
import com.alibaba.sdk.android.httpdns.p102k.C4361l;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p104m.C4385d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.l.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4368f implements InterfaceC4371i {

    /* renamed from: a */
    private final C4326b f9282a;

    /* renamed from: a */
    private final InterfaceC4381s f9283a;

    /* renamed from: a */
    private final C4385d f9284a;

    @Override // com.alibaba.sdk.android.httpdns.p103l.InterfaceC4371i
    /* renamed from: a */
    public void mo11591a(C4326b c4326b, C4354e c4354e, InterfaceC4358i<C4374l> interfaceC4358i) {
        try {
            c4326b.m11432b().execute(new C4355f(new C4360k(new C4356g(new C4356g(new C4353d(c4354e, new C4377o()), new C4361l(this.f9282a.m11418a())), new C4378p(c4326b, this.f9284a, this.f9283a)), 1), interfaceC4358i));
        } catch (Throwable th2) {
            interfaceC4358i.mo11502a(th2);
        }
    }

    public C4368f(C4326b c4326b, C4385d c4385d, InterfaceC4381s interfaceC4381s) {
        this.f9284a = c4385d;
        this.f9283a = interfaceC4381s;
        this.f9282a = c4326b;
    }
}
