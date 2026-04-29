package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.InterfaceC31955df;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31851i implements InterfaceC31955df {

    /* renamed from: a */
    private Context f121837a;

    @Override // com.xiaomi.push.InterfaceC31955df
    /* renamed from: a */
    public String mo128444a() {
        return C31844b.m128356a(this.f121837a).m128377d();
    }

    @Override // com.xiaomi.push.InterfaceC31955df
    /* renamed from: a */
    public void mo128445a(C32062he c32062he, EnumC32036gf enumC32036gf, C32049gs c32049gs) {
        C31863u.m128507a(this.f121837a).m128539a((C31863u) c32062he, enumC32036gf, c32049gs);
    }

    public C31851i(Context context) {
        this.f121837a = context;
    }
}
