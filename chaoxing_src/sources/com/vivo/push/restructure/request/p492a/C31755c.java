package com.vivo.push.restructure.request.p492a;

import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.request.p492a.p493a.C31751a;
import com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.request.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31755c implements InterfaceC31752b {

    /* renamed from: a */
    public static final InterfaceC31752b.a<C31755c> f121580a = new C31756d();

    /* renamed from: b */
    private String f121581b;

    /* renamed from: c */
    private int f121582c;

    /* renamed from: d */
    private long f121583d;

    /* renamed from: e */
    private int f121584e;

    public C31755c(int i11, int i12) {
        this.f121581b = C31723a.m127910a().m127912b().getPackageName();
        this.f121582c = i11;
        this.f121583d = 341L;
        this.f121584e = i12;
    }

    @Override // com.vivo.push.restructure.request.p492a.p493a.InterfaceC31752b
    /* renamed from: a */
    public final void mo127771a(C31751a c31751a) {
        c31751a.m127987a(this.f121581b);
        c31751a.m127984a(this.f121582c);
        c31751a.m127985a(this.f121583d);
        c31751a.m127984a(this.f121584e);
    }

    public C31755c(C31751a c31751a) {
        try {
            this.f121581b = c31751a.m127990c();
            this.f121582c = c31751a.m127983a();
            this.f121583d = c31751a.m127989b();
            this.f121584e = c31751a.m127983a();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
