package com.vivo.push.p483d;

import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31658b implements InterfaceC31753c {

    /* renamed from: a */
    public static InterfaceC31753c.a<C31658b> f121389a = new C31659c();

    /* renamed from: b */
    private String f121390b;

    public C31658b(String str) {
        this.f121390b = str;
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31753c
    /* renamed from: a */
    public final String mo127774a() {
        C31751a c31751a = new C31751a();
        c31751a.m127987a(this.f121390b);
        return c31751a.m127991d();
    }

    /* renamed from: b */
    public final String m127775b() {
        return this.f121390b;
    }

    public C31658b(C31751a c31751a) throws JSONException {
        this.f121390b = c31751a.m127990c();
    }
}
