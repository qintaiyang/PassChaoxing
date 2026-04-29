package com.xiaomi.push;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31935cm implements InterfaceC32009ff, InterfaceC32014fk {

    /* renamed from: a */
    private Context f122169a;

    @Override // com.xiaomi.push.InterfaceC32014fk
    /* renamed from: a */
    public boolean mo128999a(AbstractC32018fo abstractC32018fo) {
        return true;
    }

    @Override // com.xiaomi.push.InterfaceC32009ff
    /* renamed from: a */
    public void mo128998a(AbstractC32018fo abstractC32018fo) {
        C31942ct.m129065a(this.f122169a);
    }

    public C31935cm(Context context) {
        this.f122169a = context;
    }

    @Override // com.xiaomi.push.InterfaceC32009ff
    /* renamed from: a */
    public void mo128997a(C31994er c31994er) {
        if (c31994er != null && c31994er.m129564a() == 0 && "PING".equals(c31994er.m129566a())) {
            C31942ct.m129072c(this.f122169a);
        } else {
            C31942ct.m129065a(this.f122169a);
        }
    }
}
