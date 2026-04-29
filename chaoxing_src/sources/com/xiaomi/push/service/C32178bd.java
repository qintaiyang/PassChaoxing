package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.bd */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32178bd implements XMPushService.InterfaceC32138n {

    /* renamed from: a */
    private static Context f124114a;

    /* renamed from: a */
    private static final boolean f124116a = Log.isLoggable("UNDatas", 3);

    /* renamed from: a */
    private static final Map<Integer, Map<String, List<String>>> f124115a = new HashMap();

    /* renamed from: b */
    private static void m130956b() {
        HashMap map = new HashMap();
        map.putAll(f124115a);
        if (map.size() > 0) {
            for (Integer num : map.keySet()) {
                Map map2 = (Map) map.get(num);
                if (map2 != null && map2.size() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    for (String str : map2.keySet()) {
                        sb2.append(str);
                        sb2.append(Constants.COLON_SEPARATOR);
                        List list = (List) map2.get(str);
                        if (!C32107s.m130609a(list)) {
                            for (int i11 = 0; i11 < list.size(); i11++) {
                                if (i11 != 0) {
                                    sb2.append(",");
                                }
                                sb2.append((String) list.get(i11));
                            }
                        }
                        sb2.append(";");
                    }
                    C32062he c32062heM130954a = m130954a(null, C32156aj.m130823a(), EnumC32046gp.NotificationRemoved.f123192a, null);
                    c32062heM130954a.m130190a("removed_reason", String.valueOf(num));
                    c32062heM130954a.m130190a("all_delete_msgId_appId", sb2.toString());
                    AbstractC31818b.m128236b("UNDatas upload all removed messages reason: " + num + " allIds: " + sb2.toString());
                    m130955a(f124114a, c32062heM130954a);
                }
                f124115a.remove(num);
            }
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.InterfaceC32138n
    /* renamed from: a */
    public void mo129831a() {
        Map<Integer, Map<String, List<String>>> map = f124115a;
        if (map.size() > 0) {
            synchronized (map) {
                m130956b();
            }
        }
    }

    public C32178bd(Context context) {
        f124114a = context;
    }

    /* renamed from: a */
    private static void m130955a(Context context, final C32062he c32062he) {
        if (f124116a) {
            AbstractC31818b.m128236b("UNDatas upload message notification:" + c32062he);
        }
        C31873ae.m128579a(context).m128584a(new Runnable() { // from class: com.xiaomi.push.service.bd.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                byte[] bArrM130448a = C32073hp.m130448a(C32210w.m131169a(c32062he.m130204d(), c32062he.m130196b(), c32062he, EnumC32036gf.Notification));
                if (C32178bd.f124114a instanceof XMPushService) {
                    ((XMPushService) C32178bd.f124114a).m130683a(c32062he.m130204d(), bArrM130448a, true);
                } else {
                    AbstractC31818b.m128227a("UNDatas UploadNotificationDatas failed because not xmsf");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* renamed from: a */
    private static C32062he m130954a(String str, String str2, String str3, String str4) {
        C32062he c32062he = new C32062he();
        if (str3 != null) {
            c32062he.m130199c(str3);
        }
        if (str != null) {
            c32062he.m130195b(str);
        }
        if (str2 != null) {
            c32062he.m130182a(str2);
        }
        if (str4 != null) {
            c32062he.m130203d(str4);
        }
        c32062he.m130185a(false);
        return c32062he;
    }
}
