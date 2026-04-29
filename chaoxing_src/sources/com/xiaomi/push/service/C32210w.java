package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.AbstractC32004fa;
import com.xiaomi.push.AbstractC32018fo;
import com.xiaomi.push.C31882an;
import com.xiaomi.push.C31941cs;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32051gu;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32078hu;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.InterfaceC32074hq;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32171ay;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C32210w {
    /* renamed from: a */
    public static void m131173a(XMPushService xMPushService) {
        C32202p c32202pM131097a = C32203q.m131097a(xMPushService.getApplicationContext());
        if (c32202pM131097a != null) {
            C32159am.b bVarM131094a = C32203q.m131097a(xMPushService.getApplicationContext()).m131094a(xMPushService);
            AbstractC31818b.m128227a("prepare account. " + bVarM131094a.f123976a);
            m131175a(xMPushService, bVarM131094a);
            C32159am.m130833a().m130844a(bVarM131094a);
            m131176a(xMPushService, c32202pM131097a, 172800);
        }
    }

    /* renamed from: b */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m131179b(String str, String str2, T t11, EnumC32036gf enumC32036gf) {
        return m131170a(str, str2, t11, enumC32036gf, false);
    }

    /* renamed from: b */
    public static C32059hb m131178b(String str, String str2) {
        C32062he c32062he = new C32062he();
        c32062he.m130195b(str2);
        c32062he.m130199c(EnumC32046gp.AppDataCleared.f123192a);
        c32062he.m130182a(C32156aj.m130823a());
        c32062he.m130185a(false);
        return m131169a(str, str2, c32062he, EnumC32036gf.Notification);
    }

    /* renamed from: a */
    private static void m131176a(final XMPushService xMPushService, final C32202p c32202p, int i11) {
        C32171ay.m130914a(xMPushService).m130918a(new C32171ay.a("MSAID", i11) { // from class: com.xiaomi.push.service.w.1
            @Override // com.xiaomi.push.service.C32171ay.a
            /* renamed from: a */
            public void mo130920a(C32171ay c32171ay) {
                C31882an c31882anM128636a = C31882an.m128636a(xMPushService);
                String strM130917a = c32171ay.m130917a("MSAID", "msaid");
                String strMo128617a = c31882anM128636a.mo128617a();
                if (TextUtils.isEmpty(strMo128617a) || TextUtils.equals(strM130917a, strMo128617a)) {
                    return;
                }
                c32171ay.m130919a("MSAID", "msaid", strMo128617a);
                C32062he c32062he = new C32062he();
                c32062he.m130195b(c32202p.f124180d);
                c32062he.m130199c(EnumC32046gp.ClientInfoUpdate.f123192a);
                c32062he.m130182a(C32156aj.m130823a());
                c32062he.m130184a(new HashMap());
                c31882anM128636a.m128639a(c32062he.m130188a());
                byte[] bArrM130448a = C32073hp.m130448a(C32210w.m131169a(xMPushService.getPackageName(), c32202p.f124180d, c32062he, EnumC32036gf.Notification));
                XMPushService xMPushService2 = xMPushService;
                xMPushService2.m130683a(xMPushService2.getPackageName(), bArrM130448a, true);
            }
        });
    }

    /* renamed from: a */
    private static String m131171a(C32059hb c32059hb) {
        Map<String, String> map;
        C32049gs c32049gs = c32059hb.f123422a;
        if (c32049gs != null && (map = c32049gs.f123269b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return c32059hb.f123428b;
    }

    /* renamed from: a */
    public static C31994er m131167a(C32202p c32202p, Context context, C32059hb c32059hb) throws NumberFormatException {
        try {
            C31994er c31994er = new C31994er();
            c31994er.m129569a(5);
            c31994er.m129589c(c32202p.f124177a);
            c31994er.m129583b(m131171a(c32059hb));
            c31994er.m129573a("SECMSG", "message");
            String str = c32202p.f124177a;
            c32059hb.f123423a.f123288a = str.substring(0, str.indexOf("@"));
            c32059hb.f123423a.f123292c = str.substring(str.indexOf("/") + 1);
            c31994er.m129575a(C32073hp.m130448a(c32059hb), c32202p.f124179c);
            c31994er.m129574a((short) 1);
            AbstractC31818b.m128227a("try send mi push message. packagename:" + c32059hb.f123428b + " action:" + c32059hb.f123421a);
            return c31994er;
        } catch (NullPointerException e11) {
            AbstractC31818b.m128231a(e11);
            return null;
        }
    }

    /* renamed from: a */
    public static C31994er m131166a(XMPushService xMPushService, byte[] bArr) {
        C32059hb c32059hb = new C32059hb();
        try {
            C32073hp.m130447a(c32059hb, bArr);
            return m131167a(C32203q.m131097a((Context) xMPushService), xMPushService, c32059hb);
        } catch (C32078hu e11) {
            AbstractC31818b.m128231a(e11);
            return null;
        }
    }

    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> C32059hb m131169a(String str, String str2, T t11, EnumC32036gf enumC32036gf) {
        return m131170a(str, str2, t11, enumC32036gf, true);
    }

    /* renamed from: a */
    private static <T extends InterfaceC32074hq<T, ?>> C32059hb m131170a(String str, String str2, T t11, EnumC32036gf enumC32036gf, boolean z11) {
        byte[] bArrM130448a = C32073hp.m130448a(t11);
        C32059hb c32059hb = new C32059hb();
        C32051gu c32051gu = new C32051gu();
        c32051gu.f123287a = 5L;
        c32051gu.f123288a = "fakeid";
        c32059hb.m130148a(c32051gu);
        c32059hb.m130150a(ByteBuffer.wrap(bArrM130448a));
        c32059hb.m130146a(enumC32036gf);
        c32059hb.m130159b(z11);
        c32059hb.m130158b(str);
        c32059hb.m130151a(false);
        c32059hb.m130149a(str2);
        return c32059hb;
    }

    /* renamed from: a */
    public static C32059hb m131168a(String str, String str2) {
        C32062he c32062he = new C32062he();
        c32062he.m130195b(str2);
        c32062he.m130199c("package uninstalled");
        c32062he.m130182a(AbstractC32018fo.m129735i());
        c32062he.m130185a(false);
        return m131169a(str, str2, c32062he, EnumC32036gf.Notification);
    }

    /* renamed from: a */
    public static void m131175a(final XMPushService xMPushService, C32159am.b bVar) {
        bVar.m130859a((Messenger) null);
        bVar.m130860a(new C32159am.b.a() { // from class: com.xiaomi.push.service.w.2
            @Override // com.xiaomi.push.service.C32159am.b.a
            /* renamed from: a */
            public void mo129523a(C32159am.c cVar, C32159am.c cVar2, int i11) throws InterruptedException {
                if (cVar2 == C32159am.c.binded) {
                    C32207t.m131123a(xMPushService, true);
                    C32207t.m131122a(xMPushService);
                } else if (cVar2 == C32159am.c.unbind) {
                    AbstractC31818b.m128227a("onChange unbind");
                    C32207t.m131120a(xMPushService, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
                }
            }
        });
    }

    /* renamed from: a */
    public static void m131177a(XMPushService xMPushService, String str, byte[] bArr) {
        C31941cs.m129064a(str, xMPushService.getApplicationContext(), bArr);
        AbstractC32004fa abstractC32004faM130672a = xMPushService.m130672a();
        if (abstractC32004faM130672a != null) {
            if (abstractC32004faM130672a.mo129627a()) {
                C31994er c31994erM131166a = m131166a(xMPushService, bArr);
                if (c31994erM131166a != null) {
                    abstractC32004faM130672a.mo129629b(c31994erM131166a);
                    return;
                } else {
                    C32207t.m131121a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
                    return;
                }
            }
            throw new C32012fi("Don't support XMPP connection.");
        }
        throw new C32012fi("try send msg while connection is null.");
    }

    /* renamed from: a */
    public static void m131174a(XMPushService xMPushService, C32059hb c32059hb) {
        C31941cs.m129062a(c32059hb.m130160b(), xMPushService.getApplicationContext(), c32059hb, -1);
        AbstractC32004fa abstractC32004faM130672a = xMPushService.m130672a();
        if (abstractC32004faM130672a != null) {
            if (abstractC32004faM130672a.mo129627a()) {
                C31994er c31994erM131167a = m131167a(C32203q.m131097a((Context) xMPushService), xMPushService, c32059hb);
                if (c31994erM131167a != null) {
                    abstractC32004faM130672a.mo129629b(c31994erM131167a);
                    return;
                }
                return;
            }
            throw new C32012fi("Don't support XMPP connection.");
        }
        throw new C32012fi("try send msg while connection is null.");
    }

    /* renamed from: a */
    public static String m131172a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }
}
