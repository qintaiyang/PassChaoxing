package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32054gx;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32042gl;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32155ai;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.mipush.sdk.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31857o extends C31873ae.a {

    /* renamed from: a */
    private Context f121847a;

    /* renamed from: a */
    private boolean f121848a = false;

    @Override // com.xiaomi.push.C31873ae.a
    /* renamed from: a */
    public String mo128271a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        C32154ah c32154ahM130805a = C32154ah.m130805a(this.f121847a);
        C32054gx c32054gx = new C32054gx();
        if (this.f121848a) {
            c32054gx.m130085a(0);
            c32054gx.m130090b(0);
        } else {
            c32054gx.m130085a(C32155ai.m130819a(c32154ahM130805a, EnumC32042gl.MISC_CONFIG));
            c32054gx.m130090b(C32155ai.m130819a(c32154ahM130805a, EnumC32042gl.PLUGIN_CONFIG));
        }
        C32062he c32062he = new C32062he("-1", false);
        c32062he.m130199c(EnumC32046gp.DailyCheckClientConfig.f123192a);
        c32062he.m130186a(C32073hp.m130448a(c32054gx));
        AbstractC31818b.m128238b("OcVersionCheckJob", "-->check version: checkMessage=", c32054gx);
        C31863u.m128507a(this.f121847a).m128539a((C31863u) c32062he, EnumC32036gf.Notification, (C32049gs) null);
    }

    public C31857o(Context context) {
        this.f121847a = context;
    }
}
