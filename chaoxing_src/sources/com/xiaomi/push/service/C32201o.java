package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32040gj;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.C32073hp;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.InterfaceC32035ge;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32201o implements InterfaceC32035ge {

    /* renamed from: a */
    private final XMPushService f124171a;

    public C32201o(XMPushService xMPushService) {
        this.f124171a = xMPushService;
    }

    @Override // com.xiaomi.push.InterfaceC32035ge
    /* renamed from: a */
    public void mo129847a(final List<C32040gj> list, final String str, final String str2) {
        this.f124171a.m130678a(new XMPushService.AbstractC32134j(4) { // from class: com.xiaomi.push.service.o.1
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() throws NumberFormatException {
                String strM131089a = C32201o.this.m131089a(str);
                ArrayList<C32062he> arrayListM130923a = C32172az.m130923a(list, str, strM131089a, 32768);
                if (arrayListM130923a == null) {
                    AbstractC31818b.m128241d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
                    return;
                }
                Iterator<C32062he> it = arrayListM130923a.iterator();
                while (it.hasNext()) {
                    C32062he next = it.next();
                    next.m130190a("uploadWay", "longXMPushService");
                    C32059hb c32059hbM131169a = C32210w.m131169a(str, strM131089a, next, EnumC32036gf.Notification);
                    if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
                        if (c32059hbM131169a.m130145a() == null) {
                            C32049gs c32049gs = new C32049gs();
                            c32049gs.m129975a("-1");
                            c32059hbM131169a.m130147a(c32049gs);
                        }
                        c32059hbM131169a.m130145a().m129989b("ext_traffic_source_pkg", str2);
                    }
                    C32201o.this.f124171a.m130683a(str, C32073hp.m130448a(c32059hbM131169a), true);
                }
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "Send tiny data.";
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m131089a(String str) {
        if ("com.xiaomi.xmsf".equals(str)) {
            return "1000271";
        }
        return this.f124171a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }
}
