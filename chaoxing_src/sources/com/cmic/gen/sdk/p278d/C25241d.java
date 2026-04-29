package com.cmic.gen.sdk.p278d;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.p271a.C25199a;
import com.cmic.gen.sdk.p273c.p276c.C25230a;
import com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25248g;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25255n;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25241d {

    /* renamed from: a */
    private C25198a f95919a;

    /* renamed from: a */
    private static void m103170a(C25239b c25239b, C25198a c25198a) {
        if (c25239b == null || c25198a == null) {
            return;
        }
        c25239b.m103144b(c25198a.m102908b("appid", ""));
        c25239b.m103147e(C25255n.m103249a());
        c25239b.m103150h(c25198a.m102908b("interfaceType", ""));
        c25239b.m103149g(c25198a.m102908b("interfaceCode", ""));
        c25239b.m103148f(c25198a.m102908b("interfaceElasped", ""));
        c25239b.m103153k(c25198a.m102907b("timeOut"));
        c25239b.m103160r(c25198a.m102907b("traceId"));
        c25239b.m103155m(c25198a.m102907b("simCardNum"));
        c25239b.m103156n(c25198a.m102907b("operatortype"));
        c25239b.m103157o(C25255n.m103252b());
        c25239b.m103158p(C25255n.m103253c());
        c25239b.m103164v(String.valueOf(c25198a.m102904b("networktype", 0)));
        c25239b.m103161s(c25198a.m102907b("starttime"));
        c25239b.m103162t(c25198a.m102907b("endtime"));
        c25239b.m103154l(String.valueOf(c25198a.m102905b("systemEndTime", 0L) - c25198a.m102905b("systemStartTime", 0L)));
        c25239b.m103145c(c25198a.m102907b("imsiState"));
        c25239b.m103165w(C25253l.m103239b("AID", ""));
        c25239b.m103166y(c25198a.m102907b("operatortype"));
        c25239b.m103167z(c25198a.m102907b("scripType"));
        c25239b.m103142A(c25198a.m102907b("networkTypeByAPI"));
        C25244c.m103186a("SendLog", "traceId" + c25198a.m102907b("traceId"));
    }

    /* renamed from: a */
    public void m103172a(Context context, String str, C25198a c25198a) {
        JSONArray jSONArray;
        String str2 = "";
        try {
            C25239b c25239bM102895a = c25198a.m102895a();
            String strM103200b = C25248g.m103200b(context);
            c25239bM102895a.m103146d(str);
            c25239bM102895a.m103163u(c25198a.m102908b("loginMethod", ""));
            if (c25198a.m102909b("isCacheScrip", false)) {
                c25239bM102895a.m103159q("scrip");
            } else {
                c25239bM102895a.m103159q("pgw");
            }
            c25239bM102895a.m103151i(C25248g.m103199a(context));
            if (!TextUtils.isEmpty(strM103200b)) {
                str2 = strM103200b;
            }
            c25239bM102895a.m103152j(str2);
            m103170a(c25239bM102895a, c25198a);
            if (c25239bM102895a.f95890a.size() > 0) {
                jSONArray = new JSONArray();
                Iterator<Throwable> it = c25239bM102895a.f95890a.iterator();
                while (it.hasNext()) {
                    Throwable next = it.next();
                    StringBuffer stringBuffer = new StringBuffer();
                    JSONObject jSONObject = new JSONObject();
                    for (StackTraceElement stackTraceElement : next.getStackTrace()) {
                        stringBuffer.append("\n");
                        stringBuffer.append(stackTraceElement.toString());
                    }
                    jSONObject.put("message", next.toString());
                    jSONObject.put("stack", stringBuffer.toString());
                    jSONArray.put(jSONObject);
                }
                c25239bM102895a.f95890a.clear();
            } else {
                jSONArray = null;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                c25239bM102895a.mo103143a(jSONArray);
            }
            C25244c.m103186a("SendLog", "登录日志");
            m103173a(c25239bM102895a.mo103066b(), c25198a);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m103173a(JSONObject jSONObject, C25198a c25198a) {
        this.f95919a = c25198a;
        m103171a(jSONObject);
    }

    /* renamed from: a */
    private void m103171a(JSONObject jSONObject) {
        C25230a.m103106a().m103110a(jSONObject, this.f95919a, new InterfaceC25233d() { // from class: com.cmic.gen.sdk.d.d.1
            @Override // com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d
            /* renamed from: a */
            public void mo102967a(String str, String str2, JSONObject jSONObject2) {
                C25199a c25199aM102906b = C25241d.this.f95919a.m102906b();
                HashMap map = new HashMap();
                if (str.equals("103000")) {
                    map.put("logFailTimes", 0);
                    map.put("logCloseTime", 0L);
                } else if (c25199aM102906b.m102934l() != 0 && c25199aM102906b.m102933k() != 0) {
                    int iM103228a = C25253l.m103228a("logFailTimes", 0) + 1;
                    if (iM103228a >= c25199aM102906b.m102933k()) {
                        map.put("logFailTimes", 0);
                        map.put("logCloseTime", Long.valueOf(System.currentTimeMillis()));
                    } else {
                        map.put("logFailTimes", Integer.valueOf(iM103228a));
                    }
                }
                C25253l.m103237a(map);
            }
        });
    }
}
