package com.vivo.push.restructure.request.p492a;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import com.vivo.push.util.C31802u;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31750a implements InterfaceC31752b {

    /* renamed from: a */
    public static final InterfaceC31752b.a<C31750a> f121570a = new C31754b();

    /* renamed from: b */
    private String f121571b;

    /* renamed from: c */
    private int f121572c;

    /* renamed from: d */
    private int f121573d;

    /* renamed from: e */
    private long f121574e;

    /* renamed from: f */
    private int f121575f;

    /* renamed from: g */
    private int f121576g;

    /* renamed from: a */
    public final int m127980a() {
        return this.f121572c;
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b
    /* renamed from: a */
    public final void mo127771a(C31751a c31751a) {
        c31751a.m127987a(this.f121571b);
        c31751a.m127984a(this.f121572c);
        c31751a.m127985a(this.f121574e);
        c31751a.m127984a(this.f121575f);
        c31751a.m127984a(this.f121573d);
        c31751a.m127984a(this.f121576g);
    }

    /* renamed from: b */
    public final int m127981b() {
        return this.f121575f;
    }

    /* renamed from: c */
    public final int m127982c() {
        return this.f121576g;
    }

    public C31750a(C31751a c31751a) {
        try {
            this.f121571b = c31751a.m127990c();
            this.f121572c = c31751a.m127983a();
            this.f121574e = c31751a.m127989b();
            this.f121575f = c31751a.m127983a();
            this.f121573d = c31751a.m127983a();
            this.f121576g = c31751a.m127983a();
        } catch (JSONException e11) {
            C31802u.m128136a("CFToClientDS", e11);
        }
    }
}
