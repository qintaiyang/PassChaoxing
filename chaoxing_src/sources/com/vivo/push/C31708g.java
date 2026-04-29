package com.vivo.push;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31708g implements InterfaceC31753c {

    /* renamed from: a */
    public static InterfaceC31753c.a<C31708g> f121461a = new C31710h();

    /* renamed from: b */
    private int f121462b;

    /* renamed from: c */
    private String f121463c;

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c
    /* renamed from: a */
    public final String mo127774a() {
        C31751a c31751a = new C31751a();
        c31751a.m127984a(this.f121462b);
        c31751a.m127987a(this.f121463c);
        return c31751a.m127991d();
    }

    /* renamed from: b */
    public final String m127831b() {
        return this.f121463c;
    }

    public C31708g(C31751a c31751a) throws JSONException {
        this.f121462b = c31751a.m127983a();
        this.f121463c = c31751a.m127990c();
    }
}
