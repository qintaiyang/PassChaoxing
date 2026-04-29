package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.NodeType;
import com.chaoxing.mobile.chat.C8560b;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32018fo;
import com.xiaomi.push.C31941cs;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.C32015fl;
import com.xiaomi.push.C32017fn;
import com.xiaomi.push.C32029fz;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32052gv;
import com.xiaomi.push.C32053gw;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32064hg;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32078hu;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.InterfaceC32074hq;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32211x;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32208u {
    /* renamed from: b */
    private static void m131143b(Context context, C32059hb c32059hb, byte[] bArr) {
        if (C32211x.m131215a(c32059hb)) {
            return;
        }
        String strM131199a = C32211x.m131199a(c32059hb);
        if (TextUtils.isEmpty(strM131199a) || m131140a(context, strM131199a, bArr)) {
            return;
        }
        C31969dt.m129410a(context).m129418b(strM131199a, C32211x.m131222b(c32059hb), c32059hb.m130145a().m129977a(), "1");
    }

    /* renamed from: c */
    private static boolean m131147c(C32059hb c32059hb) {
        if (c32059hb.m130145a() == null || c32059hb.m130145a().m129978a() == null) {
            return false;
        }
        return "1".equals(c32059hb.m130145a().m129978a().get("obslete_ads_message"));
    }

    /* renamed from: a */
    public void m131149a(Context context, C32159am.b bVar, boolean z11, int i11, String str) {
        C32202p c32202pM131097a;
        if (z11 || (c32202pM131097a = C32203q.m131097a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        C32203q.m131098a(context, c32202pM131097a.f124182f, c32202pM131097a.f124180d, c32202pM131097a.f124181e);
    }

    /* renamed from: d */
    private static void m131148d(final XMPushService xMPushService, final C32059hb c32059hb) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.4
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32059hb c32059hbM131127a = C32208u.m131127a((Context) xMPushService, c32059hb);
                    c32059hbM131127a.m130145a().m129980a("miui_message_unrecognized", "1");
                    C32210w.m131174a(xMPushService, c32059hbM131127a);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send ack message for unrecognized new miui message.";
            }
        });
    }

    /* renamed from: c */
    private static void m131146c(final XMPushService xMPushService, final C32059hb c32059hb) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.3
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32059hb c32059hbM131127a = C32208u.m131127a((Context) xMPushService, c32059hb);
                    c32059hbM131127a.m130145a().m129980a("message_obsleted", "1");
                    C32210w.m131174a(xMPushService, c32059hbM131127a);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send ack message for obsleted message.";
            }
        });
    }

    /* renamed from: a */
    public void m131151a(XMPushService xMPushService, AbstractC32018fo abstractC32018fo, C32159am.b bVar) {
        if (abstractC32018fo instanceof C32017fn) {
            C32017fn c32017fn = (C32017fn) abstractC32018fo;
            C32015fl c32015flM129737a = c32017fn.m129737a("s");
            if (c32015flM129737a != null) {
                try {
                    m131136a(xMPushService, C32164ar.m130877a(C32164ar.m130876a(bVar.f123987h, c32017fn.m129745j()), c32015flM129737a.m129706c()), C32029fz.m129790a(abstractC32018fo.mo129710a()));
                    return;
                } catch (IllegalArgumentException e11) {
                    AbstractC31818b.m128231a(e11);
                    return;
                }
            }
            return;
        }
        AbstractC31818b.m128227a("not a mipush message");
    }

    /* renamed from: b */
    private static boolean m131145b(C32059hb c32059hb) {
        Map<String, String> mapM129978a = c32059hb.m130145a().m129978a();
        return mapM129978a != null && mapM129978a.containsKey("notify_effect");
    }

    /* renamed from: b */
    private static void m131144b(final XMPushService xMPushService, final C32059hb c32059hb) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.2
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                Map<String, String> mapM131152a;
                try {
                    if (C32097j.m130562a((Context) xMPushService)) {
                        try {
                            mapM131152a = C32209v.m131152a((Context) xMPushService, c32059hb);
                        } catch (Throwable th2) {
                            AbstractC31818b.m128241d("error creating params for ack message :" + th2);
                        }
                    } else {
                        mapM131152a = null;
                    }
                    C32210w.m131174a(xMPushService, C32208u.m131128a(xMPushService, c32059hb, mapM131152a));
                } catch (C32012fi e11) {
                    AbstractC31818b.m128241d("error sending ack message :" + e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send ack message for message.";
            }
        });
    }

    /* renamed from: a */
    public void m131150a(XMPushService xMPushService, C31994er c31994er, C32159am.b bVar) {
        HashMap map;
        try {
            byte[] bArrM129578a = c31994er.m129578a(bVar.f123987h);
            if (AbstractC32183e.m130963b(c31994er)) {
                map = new HashMap();
                map.put("t_im", String.valueOf(c31994er.m129580b()));
                map.put("t_rt", String.valueOf(c31994er.m129565a()));
            } else {
                map = null;
            }
            m131137a(xMPushService, bArrM129578a, c31994er.mo129585c(), map);
        } catch (IllegalArgumentException e11) {
            AbstractC31818b.m128231a(e11);
        }
    }

    /* renamed from: a */
    private static void m131136a(XMPushService xMPushService, byte[] bArr, long j11) throws NumberFormatException {
        m131137a(xMPushService, bArr, j11, (Map<String, String>) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m131137a(XMPushService xMPushService, byte[] bArr, long j11, Map<String, String> map) throws NumberFormatException {
        byte[] bArr2;
        Map<String, String> mapM129978a;
        Map<String, String> mapM129978a2;
        byte[] bArrM130448a;
        C32059hb c32059hbM131129a = m131129a(bArr);
        if (c32059hbM131129a == null) {
            return;
        }
        if (TextUtils.isEmpty(c32059hbM131129a.f123428b)) {
            AbstractC31818b.m128227a("receive a mipush message without package name");
            return;
        }
        C32049gs c32049gsM130145a = c32059hbM131129a.m130145a();
        if (c32049gsM130145a == null || map == null || map.isEmpty() || (mapM129978a2 = c32049gsM130145a.m129978a()) == null || mapM129978a2.isEmpty()) {
            bArr2 = bArr;
        } else {
            boolean z11 = false;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (mapM129978a2.containsKey(entry.getKey())) {
                    mapM129978a2.put(entry.getKey(), entry.getValue());
                    z11 = true;
                }
            }
            if (z11 && (bArrM130448a = C32073hp.m130448a(c32059hbM131129a)) != null && bArrM130448a.length > 0) {
                bArr2 = bArrM130448a;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intent intentM131126a = m131126a(bArr2, jCurrentTimeMillis);
        String strM131199a = C32211x.m131199a(c32059hbM131129a);
        C32029fz.m129798a(xMPushService, strM131199a, j11, true, true, System.currentTimeMillis());
        if (c32049gsM130145a != null && c32049gsM130145a.m129977a() != null) {
            AbstractC31818b.m128243e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", c32059hbM131129a.m130152a(), C32156aj.m130824a(c32049gsM130145a.m129977a()), c32059hbM131129a.m130144a()));
        }
        if (c32049gsM130145a != null) {
            c32049gsM130145a.m129980a("mrt", Long.toString(jCurrentTimeMillis));
        }
        EnumC32036gf enumC32036gf = EnumC32036gf.SendMessage;
        String strM129977a = "";
        if (enumC32036gf == c32059hbM131129a.m130144a() && C32204r.m131107a(xMPushService).m131109a(c32059hbM131129a.f123428b) && !C32211x.m131215a(c32059hbM131129a)) {
            if (c32049gsM130145a != null) {
                strM129977a = c32049gsM130145a.m129977a();
                if (C32211x.m131233e(c32059hbM131129a)) {
                    C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), strM129977a, "1");
                }
            }
            AbstractC31818b.m128227a("Drop a message for unregistered, msgid=" + strM129977a);
            m131133a(xMPushService, c32059hbM131129a, c32059hbM131129a.f123428b);
            return;
        }
        if (enumC32036gf == c32059hbM131129a.m130144a() && C32204r.m131107a(xMPushService).m131113c(c32059hbM131129a.f123428b) && !C32211x.m131215a(c32059hbM131129a)) {
            if (c32049gsM130145a != null) {
                strM129977a = c32049gsM130145a.m129977a();
                if (C32211x.m131233e(c32059hbM131129a)) {
                    C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), strM129977a, "2");
                }
            }
            AbstractC31818b.m128227a("Drop a message for push closed, msgid=" + strM129977a);
            m131133a(xMPushService, c32059hbM131129a, c32059hbM131129a.f123428b);
            return;
        }
        if (enumC32036gf == c32059hbM131129a.m130144a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), c32059hbM131129a.f123428b)) {
            AbstractC31818b.m128227a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + c32059hbM131129a.f123428b);
            m131134a(xMPushService, c32059hbM131129a, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + c32059hbM131129a.f123428b);
            if (c32049gsM130145a == null || !C32211x.m131233e(c32059hbM131129a)) {
                return;
            }
            C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "3");
            return;
        }
        if (enumC32036gf == c32059hbM131129a.m130144a() && C32084i.m130511a() == 999 && C32084i.m130520a((Context) xMPushService, strM131199a)) {
            AbstractC31818b.m128227a("Receive the uninstalled dual app message");
            try {
                C32210w.m131174a(xMPushService, C32210w.m131168a(strM131199a, c32059hbM131129a.m130152a()));
                AbstractC31818b.m128227a("uninstall " + strM131199a + " msg sent");
            } catch (C32012fi e11) {
                AbstractC31818b.m128241d("Fail to send Message: " + e11.getMessage());
                xMPushService.m130676a(10, e11);
            }
            C32211x.m131203a((Context) xMPushService, strM131199a);
            return;
        }
        if (c32049gsM130145a != null && (mapM129978a = c32049gsM130145a.m129978a()) != null && mapM129978a.containsKey("hide") && C40111a.f146200j.equalsIgnoreCase(mapM129978a.get("hide"))) {
            m131144b(xMPushService, c32059hbM131129a);
        } else {
            m131135a(xMPushService, strM131199a, bArr2, intentM131126a);
        }
    }

    /* renamed from: a */
    public static Intent m131126a(byte[] bArr, long j11) {
        C32059hb c32059hbM131129a = m131129a(bArr);
        if (c32059hbM131129a == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j11));
        intent.setPackage(c32059hbM131129a.f123428b);
        return intent;
    }

    /* renamed from: a */
    public static C32059hb m131129a(byte[] bArr) {
        C32059hb c32059hb = new C32059hb();
        try {
            C32073hp.m130447a(c32059hb, bArr);
            return c32059hb;
        } catch (Throwable th2) {
            AbstractC31818b.m128231a(th2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0457  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m131135a(XMPushService xMPushService, String str, byte[] bArr, Intent intent) throws NumberFormatException {
        C32059hb c32059hbM131129a = m131129a(bArr);
        C32049gs c32049gsM130145a = c32059hbM131129a.m130145a();
        InterfaceC32074hq interfaceC32074hqM130951a = null;
        if (bArr != null) {
            C31941cs.m129063a(c32059hbM131129a.m130160b(), xMPushService.getApplicationContext(), null, c32059hbM131129a.m130144a(), bArr.length);
        }
        if (m131147c(c32059hbM131129a) && m131139a(xMPushService, str)) {
            if (C32211x.m131233e(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "5");
            }
            m131146c(xMPushService, c32059hbM131129a);
            return;
        }
        if (m131141a(c32059hbM131129a) && !m131139a(xMPushService, str) && !m131145b(c32059hbM131129a)) {
            if (C32211x.m131233e(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "6");
            }
            m131148d(xMPushService, c32059hbM131129a);
            return;
        }
        if ((C32211x.m131215a(c32059hbM131129a) && C32030g.m129820c(xMPushService, c32059hbM131129a.f123428b)) || m131138a(xMPushService, intent)) {
            boolean z11 = false;
            if (EnumC32036gf.Registration == c32059hbM131129a.m130144a()) {
                String strM130160b = c32059hbM131129a.m130160b();
                SharedPreferences.Editor editorEdit = xMPushService.getSharedPreferences("pref_registered_pkg_names", 0).edit();
                editorEdit.putString(strM130160b, c32059hbM131129a.f123424a);
                editorEdit.commit();
                C32064hg c32064hgM131007a = C32197l.m131007a(c32059hbM131129a);
                if (c32064hgM131007a.m130274a() == 0 && !TextUtils.isEmpty(c32064hgM131007a.m130281b())) {
                    C32197l.m131009a(xMPushService, strM130160b, c32064hgM131007a.m130281b());
                } else {
                    AbstractC31818b.m128241d("read regSecret failed");
                }
                C32204r.m131107a(xMPushService).m131115e(strM130160b);
                C32204r.m131107a(xMPushService).m131116f(strM130160b);
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129416a(strM130160b, "E100003", c32049gsM130145a.m129977a(), AuthCode.StatusCode.CERT_FINGERPRINT_ERROR, null);
                if (!TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                    intent.putExtra("messageId", c32049gsM130145a.m129977a());
                    intent.putExtra("eventMessageType", NodeType.E_OP_POI);
                }
            }
            if (C32211x.m131231c(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129415a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), 1001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                    intent.putExtra("messageId", c32049gsM130145a.m129977a());
                    intent.putExtra("eventMessageType", 1000);
                }
            }
            if (C32211x.m131227b(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129415a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), 2001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                    intent.putExtra("messageId", c32049gsM130145a.m129977a());
                    intent.putExtra("eventMessageType", 2000);
                }
            }
            if (C32211x.m131215a(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129415a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), 3001, System.currentTimeMillis(), null);
                if (!TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                    intent.putExtra("messageId", c32049gsM130145a.m129977a());
                    intent.putExtra("eventMessageType", 3000);
                }
            }
            if (c32049gsM130145a == null || TextUtils.isEmpty(c32049gsM130145a.m129995c()) || TextUtils.isEmpty(c32049gsM130145a.m129999d()) || c32049gsM130145a.f123267b == 1 || C32211x.m131213a((Context) xMPushService, c32059hbM131129a.f123428b, C32211x.m131217a(c32049gsM130145a.m129978a()))) {
                if ("com.xiaomi.xmsf".contains(c32059hbM131129a.f123428b) && !c32059hbM131129a.m130162b() && c32049gsM130145a != null && c32049gsM130145a.m129978a() != null && c32049gsM130145a.m129978a().containsKey("ab")) {
                    m131144b(xMPushService, c32059hbM131129a);
                    AbstractC31818b.m128239c("receive abtest message. ack it." + c32049gsM130145a.m129977a());
                } else if (m131142a(xMPushService, str, c32059hbM131129a, c32049gsM130145a)) {
                    if (c32049gsM130145a != null && !TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                        if (C32211x.m131227b(c32059hbM131129a)) {
                            C31969dt.m129410a(xMPushService.getApplicationContext()).m129416a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), 2002, null);
                        } else if (C32211x.m131215a(c32059hbM131129a)) {
                            C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "7");
                        } else if (C32211x.m131231c(c32059hbM131129a)) {
                            C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "8");
                        } else if (C32211x.m131232d(c32059hbM131129a)) {
                            C31969dt.m129410a(xMPushService.getApplicationContext()).m129416a(c32059hbM131129a.m130160b(), "E100003", c32049gsM130145a.m129977a(), AuthCode.StatusCode.PERMISSION_NOT_EXIST, null);
                        }
                    }
                    if (EnumC32036gf.Notification == c32059hbM131129a.f123421a) {
                        try {
                            interfaceC32074hqM130951a = C32177bc.m130951a(xMPushService, c32059hbM131129a);
                            if (interfaceC32074hqM130951a == null) {
                                AbstractC31818b.m128241d("receiving an un-recognized notification message. " + c32059hbM131129a.f123421a);
                            } else {
                                z11 = true;
                            }
                        } catch (C32078hu e11) {
                            AbstractC31818b.m128241d("receive a message which action string is not valid. " + e11);
                        }
                        if (z11 && (interfaceC32074hqM130951a instanceof C32062he)) {
                            C32062he c32062he = (C32062he) interfaceC32074hqM130951a;
                            if (EnumC32046gp.CancelPushMessage.f123192a.equals(c32062he.f123462d) && c32062he.m130188a() != null) {
                                String str2 = c32062he.m130188a().get(AbstractC32160an.f124020Q);
                                int i11 = -2;
                                if (!TextUtils.isEmpty(str2)) {
                                    try {
                                        i11 = Integer.parseInt(str2);
                                    } catch (NumberFormatException e12) {
                                        AbstractC31818b.m128227a("parse notifyId from STRING to INT failed: " + e12);
                                    }
                                }
                                if (i11 >= -1) {
                                    AbstractC31818b.m128227a("try to retract a message by notifyId=" + i11);
                                    C32211x.m131204a(xMPushService, c32059hbM131129a.f123428b, i11);
                                } else {
                                    String str3 = c32062he.m130188a().get(AbstractC32160an.f124018O);
                                    String str4 = c32062he.m130188a().get(AbstractC32160an.f124019P);
                                    AbstractC31818b.m128227a("try to retract a message by title&description.");
                                    C32211x.m131207a(xMPushService, c32059hbM131129a.f123428b, str3, str4);
                                }
                                if (c32049gsM130145a != null && c32049gsM130145a.m129978a() != null && C32097j.m130562a((Context) xMPushService) && "pulldown".equals(C32153ag.m130789a((Object) c32049gsM130145a.m129978a()))) {
                                    C32209v.m131155a(c32059hbM131129a);
                                }
                                m131132a(xMPushService, c32059hbM131129a, c32062he);
                            } else if (EnumC32046gp.SettingAppNotificationPermission.f123192a.equals(c32062he.m130200c())) {
                                if (C32097j.m130562a((Context) xMPushService)) {
                                    C32209v.m131154a(xMPushService, c32059hbM131129a, c32062he);
                                }
                            }
                        } else {
                            AbstractC31818b.m128227a("broadcast passthrough message.");
                            xMPushService.sendBroadcast(intent, C32210w.m131172a(c32059hbM131129a.f123428b));
                        }
                    }
                } else {
                    C31969dt.m129410a(xMPushService.getApplicationContext()).m129417a(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "9");
                }
            } else {
                Map<String, String> map = c32049gsM130145a.f123265a;
                String strM129977a = map != null ? map.get("jobkey") : null;
                if (TextUtils.isEmpty(strM129977a)) {
                    strM129977a = c32049gsM130145a.m129977a();
                }
                if (C32212y.m131235a(xMPushService, c32059hbM131129a.f123428b, strM129977a)) {
                    C31969dt.m129410a(xMPushService.getApplicationContext()).m129419c(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "1:" + strM129977a);
                    AbstractC31818b.m128227a("drop a duplicate message, key=" + strM129977a);
                } else if (C32097j.m130562a((Context) xMPushService) && C32209v.m131158a(c32059hbM131129a)) {
                    AbstractC31818b.m128227a("receive pull down message");
                } else {
                    m131130a(xMPushService, c32059hbM131129a, bArr);
                }
                m131144b(xMPushService, c32059hbM131129a);
            }
            if (c32059hbM131129a.m130144a() != EnumC32036gf.UnRegistration || "com.xiaomi.xmsf".equals(xMPushService.getPackageName())) {
                return;
            }
            xMPushService.stopSelf();
            return;
        }
        if (!C32030g.m129820c(xMPushService, c32059hbM131129a.f123428b)) {
            if (C32211x.m131233e(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129418b(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "2");
            }
            m131131a(xMPushService, c32059hbM131129a);
        } else {
            AbstractC31818b.m128227a("receive a mipush message, we can see the app, but we can't see the receiver.");
            if (C32211x.m131233e(c32059hbM131129a)) {
                C31969dt.m129410a(xMPushService.getApplicationContext()).m129418b(c32059hbM131129a.m130160b(), C32211x.m131222b(c32059hbM131129a), c32049gsM130145a.m129977a(), "3");
            }
        }
    }

    /* renamed from: a */
    public static void m131130a(Context context, C32059hb c32059hb, byte[] bArr) {
        Context context2;
        try {
            C32211x.c cVarM131197a = C32211x.m131197a(context, c32059hb, bArr);
            if (cVarM131197a.f124236a <= 0 || TextUtils.isEmpty(cVarM131197a.f124237a)) {
                context2 = context;
            } else {
                context2 = context;
                C32029fz.m129798a(context2, cVarM131197a.f124237a, cVarM131197a.f124236a, true, false, System.currentTimeMillis());
            }
            if (C32097j.m130562a(context2) && C32209v.m131157a(context2, c32059hb, cVarM131197a.f124238a)) {
                C32209v.m131153a(context2, c32059hb);
                AbstractC31818b.m128227a("consume this broadcast by tts");
            } else {
                m131143b(context2, c32059hb, bArr);
            }
        } catch (Exception e11) {
            AbstractC31818b.m128227a("notify push msg error " + e11);
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m131140a(Context context, String str, byte[] bArr) {
        if (C32030g.m129816a(context, str)) {
            Intent intent = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
            intent.putExtra("mipush_payload", bArr);
            intent.setPackage(str);
            try {
                if (!context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty()) {
                    AbstractC31818b.m128227a("broadcast message arrived.");
                    context.sendBroadcast(intent, C32210w.m131172a(str));
                    return true;
                }
            } catch (Exception e11) {
                AbstractC31818b.m128227a("meet error when broadcast message arrived. " + e11);
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m131142a(XMPushService xMPushService, String str, C32059hb c32059hb, C32049gs c32049gs) {
        boolean z11 = true;
        if (c32049gs != null && c32049gs.m129978a() != null && c32049gs.m129978a().containsKey("__check_alive") && c32049gs.m129978a().containsKey("__awake")) {
            C32062he c32062he = new C32062he();
            c32062he.m130195b(c32059hb.m130152a());
            c32062he.m130203d(str);
            c32062he.m130199c(EnumC32046gp.AwakeSystemApp.f123192a);
            c32062he.m130182a(c32049gs.m129977a());
            c32062he.f123457a = new HashMap();
            boolean zM129816a = C32030g.m129816a(xMPushService.getApplicationContext(), str);
            c32062he.f123457a.put("app_running", Boolean.toString(zM129816a));
            if (!zM129816a) {
                boolean z12 = Boolean.parseBoolean(c32049gs.m129978a().get("__awake"));
                c32062he.f123457a.put("awaked", Boolean.toString(z12));
                if (!z12) {
                    z11 = false;
                }
            }
            try {
                C32210w.m131174a(xMPushService, C32210w.m131169a(c32059hb.m130160b(), c32059hb.m130152a(), c32062he, EnumC32036gf.Notification));
            } catch (C32012fi e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
        return z11;
    }

    /* renamed from: a */
    private static void m131131a(final XMPushService xMPushService, final C32059hb c32059hb) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.1
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32210w.m131174a(xMPushService, C32210w.m131168a(c32059hb.m130160b(), c32059hb.m130152a()));
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send app absent message.";
            }
        });
    }

    /* renamed from: a */
    private static boolean m131141a(C32059hb c32059hb) {
        return "com.xiaomi.xmsf".equals(c32059hb.f123428b) && c32059hb.m130145a() != null && c32059hb.m130145a().m129978a() != null && c32059hb.m130145a().m129978a().containsKey("miui_package_name");
    }

    /* renamed from: a */
    private static boolean m131139a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (listQueryBroadcastReceivers.isEmpty()) {
                return !listQueryIntentServices.isEmpty();
            }
            return true;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }

    /* renamed from: a */
    private static void m131133a(final XMPushService xMPushService, final C32059hb c32059hb, final String str) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.5
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32059hb c32059hbM131127a = C32208u.m131127a((Context) xMPushService, c32059hb);
                    c32059hbM131127a.m130145a().m129980a("absent_target_package", str);
                    C32210w.m131174a(xMPushService, c32059hbM131127a);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send app absent ack message for message.";
            }
        });
    }

    /* renamed from: a */
    private static void m131134a(final XMPushService xMPushService, final C32059hb c32059hb, final String str, final String str2) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.6
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32059hb c32059hbM131127a = C32208u.m131127a((Context) xMPushService, c32059hb);
                    c32059hbM131127a.f123422a.m129980a("error", str);
                    c32059hbM131127a.f123422a.m129980a(C8560b.f28065B, str2);
                    C32210w.m131174a(xMPushService, c32059hbM131127a);
                } catch (C32012fi e11) {
                    AbstractC31818b.m128231a(e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send wrong message ack for message.";
            }
        });
    }

    /* renamed from: a */
    private static void m131132a(final XMPushService xMPushService, final C32059hb c32059hb, final C32062he c32062he) {
        xMPushService.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.u.7
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                try {
                    C32053gw c32053gw = new C32053gw();
                    c32053gw.m130073c(EnumC32046gp.CancelPushMessageACK.f123192a);
                    c32053gw.m130063a(c32062he.m130187a());
                    c32053gw.m130062a(c32062he.m130181a());
                    c32053gw.m130070b(c32062he.m130196b());
                    c32053gw.m130077e(c32062he.m130204d());
                    c32053gw.m130061a(0L);
                    c32053gw.m130075d("success clear push message.");
                    C32210w.m131174a(xMPushService, C32210w.m131179b(c32059hb.m130160b(), c32059hb.m130152a(), c32053gw, EnumC32036gf.Notification));
                } catch (C32012fi e11) {
                    AbstractC31818b.m128241d("clear push message. " + e11);
                    xMPushService.m130676a(10, e11);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "send ack message for clear push message.";
            }
        });
    }

    /* renamed from: a */
    public static C32059hb m131127a(Context context, C32059hb c32059hb) {
        return m131128a(context, c32059hb, (Map<String, String>) null);
    }

    /* renamed from: a */
    public static C32059hb m131128a(Context context, C32059hb c32059hb, Map<String, String> map) {
        C32052gv c32052gv = new C32052gv();
        c32052gv.m130034b(c32059hb.m130152a());
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        if (c32049gsM130145a != null) {
            c32052gv.m130028a(c32049gsM130145a.m129977a());
            c32052gv.m130027a(c32049gsM130145a.m129972a());
            if (!TextUtils.isEmpty(c32049gsM130145a.m129987b())) {
                c32052gv.m130037c(c32049gsM130145a.m129987b());
            }
        }
        c32052gv.m130029a(C32073hp.m130444a(context, c32059hb));
        C32059hb c32059hbM131169a = C32210w.m131169a(c32059hb.m130160b(), c32059hb.m130152a(), c32052gv, EnumC32036gf.AckMessage);
        C32049gs c32049gsM130145a2 = c32059hb.m130145a();
        if (c32049gsM130145a2 != null) {
            c32049gsM130145a2 = C32167au.m130893a(c32049gsM130145a2.m129973a());
            Map<String, String> mapM129978a = c32049gsM130145a2.m129978a();
            String str = mapM129978a != null ? mapM129978a.get("channel_id") : null;
            c32049gsM130145a2.m129980a("mat", Long.toString(System.currentTimeMillis()));
            c32049gsM130145a2.m129980a("cs", String.valueOf(C32185f.m130966a(context, c32059hb.f123428b, str)));
        }
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (String str2 : map.keySet()) {
                        c32049gsM130145a2.m129980a(str2, map.get(str2));
                    }
                }
            } catch (Throwable th2) {
                AbstractC31818b.m128241d("error adding params to ack message :" + th2);
            }
        }
        c32059hbM131169a.m130147a(c32049gsM130145a2);
        return c32059hbM131169a;
    }

    /* renamed from: a */
    private static boolean m131138a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                return !listQueryBroadcastReceivers.isEmpty();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }
}
