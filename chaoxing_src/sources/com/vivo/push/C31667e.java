package com.vivo.push;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31667e implements InterfaceC31753c {

    /* renamed from: a */
    public static InterfaceC31753c.a<C31667e> f121405a = new C31671f();

    /* renamed from: b */
    private int f121406b;

    /* renamed from: c */
    private String f121407c;

    /* renamed from: d */
    private String f121408d;

    /* renamed from: e */
    private String f121409e;

    /* renamed from: f */
    private String f121410f;

    public C31667e(int i11, String str, String str2, String str3, String str4) {
        this.f121406b = i11;
        this.f121407c = str;
        this.f121408d = str2;
        this.f121409e = str3;
        this.f121410f = str4;
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c
    /* renamed from: a */
    public final String mo127774a() {
        C31751a c31751a = new C31751a();
        c31751a.m127984a(this.f121406b);
        c31751a.m127987a(this.f121407c);
        c31751a.m127987a(this.f121408d);
        c31751a.m127987a(this.f121409e);
        c31751a.m127987a(this.f121410f);
        return c31751a.m127991d();
    }

    public C31667e(C31751a c31751a) throws JSONException {
        this.f121406b = c31751a.m127983a();
        this.f121407c = c31751a.m127990c();
        this.f121408d = c31751a.m127990c();
        this.f121409e = c31751a.m127990c();
        this.f121410f = c31751a.m127990c();
    }
}
