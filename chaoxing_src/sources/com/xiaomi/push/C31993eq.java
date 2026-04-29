package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.C32159am;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.eq */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31993eq {
    /* renamed from: a */
    public static void m129559a(C32159am.b bVar, String str, AbstractC32004fa abstractC32004fa) throws NumberFormatException {
        String strM128728a;
        C31965dp.c cVar = new C31965dp.c();
        if (!TextUtils.isEmpty(bVar.f123982c)) {
            cVar.m129267a(bVar.f123982c);
        }
        if (!TextUtils.isEmpty(bVar.f123984e)) {
            cVar.m129276d(bVar.f123984e);
        }
        if (!TextUtils.isEmpty(bVar.f123985f)) {
            cVar.m129279e(bVar.f123985f);
        }
        cVar.m129270b(bVar.f123978a ? "1" : "0");
        if (TextUtils.isEmpty(bVar.f123983d)) {
            cVar.m129273c("XIAOMI-SASL");
        } else {
            cVar.m129273c(bVar.f123983d);
        }
        C31994er c31994er = new C31994er();
        c31994er.m129589c(bVar.f123980b);
        c31994er.m129569a(Integer.parseInt(bVar.f123986g));
        c31994er.m129583b(bVar.f123976a);
        c31994er.m129573a("BIND", (String) null);
        c31994er.m129572a(c31994er.m129590e());
        AbstractC31818b.m128227a("[Slim]: bind id=" + c31994er.m129590e());
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.f123982c);
        map.put("chid", bVar.f123986g);
        map.put("from", bVar.f123980b);
        map.put("id", c31994er.m129590e());
        map.put("to", "xiaomi.com");
        if (bVar.f123978a) {
            map.put("kick", "1");
        } else {
            map.put("kick", "0");
        }
        if (TextUtils.isEmpty(bVar.f123984e)) {
            map.put("client_attrs", "");
        } else {
            map.put("client_attrs", bVar.f123984e);
        }
        if (TextUtils.isEmpty(bVar.f123985f)) {
            map.put("cloud_attrs", "");
        } else {
            map.put("cloud_attrs", bVar.f123985f);
        }
        if (bVar.f123983d.equals("XIAOMI-PASS") || bVar.f123983d.equals("XMPUSH-PASS")) {
            strM128728a = C31894az.m128728a(bVar.f123983d, null, map, bVar.f123987h);
        } else {
            bVar.f123983d.equals("XIAOMI-SASL");
            strM128728a = null;
        }
        cVar.m129282f(strM128728a);
        c31994er.m129575a(cVar.m129471a(), (String) null);
        abstractC32004fa.mo129629b(c31994er);
    }

    /* renamed from: a */
    public static void m129560a(String str, String str2, AbstractC32004fa abstractC32004fa) throws NumberFormatException {
        C31994er c31994er = new C31994er();
        c31994er.m129589c(str2);
        c31994er.m129569a(Integer.parseInt(str));
        c31994er.m129573a("UBND", (String) null);
        abstractC32004fa.mo129629b(c31994er);
    }
}
