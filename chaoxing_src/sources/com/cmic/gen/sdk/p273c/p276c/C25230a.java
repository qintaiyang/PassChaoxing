package com.cmic.gen.sdk.p273c.p276c;

import android.util.Base64;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.C25211b;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.auth.C25210d;
import com.cmic.gen.sdk.p271a.C25199a;
import com.cmic.gen.sdk.p273c.p274a.C25215a;
import com.cmic.gen.sdk.p273c.p274a.C25217c;
import com.cmic.gen.sdk.p273c.p274a.C25218d;
import com.cmic.gen.sdk.p273c.p275b.C25221b;
import com.cmic.gen.sdk.p273c.p275b.C25224e;
import com.cmic.gen.sdk.p273c.p275b.C25225f;
import com.cmic.gen.sdk.p273c.p275b.C25226g;
import com.cmic.gen.sdk.p273c.p275b.C25228i;
import com.cmic.gen.sdk.p273c.p277d.C25235a;
import com.cmic.gen.sdk.p273c.p277d.C25236b;
import com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25251j;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25255n;
import com.cmic.gen.sdk.p279e.C25257p;
import com.cmic.gen.sdk.p279e.C25259r;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.tencent.open.SocialConstants;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.c.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25230a {

    /* renamed from: a */
    private static C25230a f95857a;

    /* renamed from: a */
    public static C25230a m103106a() {
        if (f95857a == null) {
            synchronized (C25230a.class) {
                try {
                    if (f95857a == null) {
                        f95857a = new C25230a();
                    }
                } finally {
                }
            }
        }
        return f95857a;
    }

    /* renamed from: b */
    public void m103112b(C25198a c25198a, InterfaceC25233d interfaceC25233d) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        C25232c c25232c;
        String strM103220a;
        C25244c.m103188b("BaseRequest", "time+" + System.currentTimeMillis());
        C25244c.m103188b("BaseRequest", "methodCostTimePre+" + c25198a.m102905b("methodCostTimePre", 0L));
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100006");
        c25198a.m102900a("methodCostTime", c25198a.m102907b("methodCostTime") + "," + (System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("stackInfo", jSONObject2);
            jSONObject2.put("appid", c25198a.m102907b("appid"));
            jSONObject2.put("packageName", c25198a.m102907b("apppackage"));
            jSONObject2.put("methodCostTime", c25198a.m102907b("methodCostTime"));
            jSONObject2.put("pathOfCallingMethod", c25198a.m102907b("pathOfCallingMethod"));
            jSONObject.put("methodChain", c25198a.m102907b("methodChain"));
            int iM102910c = c25198a.m102910c("networktype");
            C25228i c25228i = new C25228i();
            c25228i.m103042a(jSONObject);
            c25228i.m103043b("1.0");
            c25228i.m103044c(C25209c.SDK_VERSION);
            c25228i.m103063v(C25209c.SDK_VERSION);
            c25228i.m103045d(c25198a.m102907b("appid"));
            c25228i.m103046e(c25198a.m102907b("operatortype"));
            c25228i.m103047f(iM102910c + "");
            c25228i.m103048g(C25255n.m103249a());
            c25228i.m103049h(C25255n.m103252b());
            c25228i.m103050i(C25255n.m103253c());
            c25228i.m103051j("0");
            c25228i.m103052k("3.1");
            c25228i.m103053l(C25259r.m103264b());
            c25228i.m103054m(C25257p.m103258a());
            c25228i.m103056o(c25198a.m102907b("apppackage"));
            c25228i.m103057p(c25198a.m102907b("appsign"));
            c25228i.m103064w(c25198a.m102907b("operator"));
            c25228i.mo103041a(C25253l.m103239b("AID", ""));
            if (c25198a.m102910c("logintype") == 3 || c25198a.m102909b("isRisk", false)) {
                c25228i.m103060s(C40111a.f146203m);
            } else {
                c25228i.m103104z(c25198a.m102907b("userCapaid"));
                if (c25198a.m102910c("logintype") == 1) {
                    c25228i.m103104z(BasicPushStatus.SUCCESS_CODE);
                } else {
                    c25228i.m103104z("50");
                }
                c25228i.m103060s("authz");
            }
            C25259r.m103261a(c25198a, "scripAndTokenForHttps");
            C25199a c25199aM102906b = c25198a.m102906b();
            if (c25198a.m102909b("isCacheScrip", false) || c25198a.m102910c("logintype") == 1 || c25198a.m102909b("isGotScrip", false)) {
                c25228i.m103103y(c25198a.m102907b("phonescrip"));
                c25228i.m103055n(c25228i.m103102x(c25198a.m102907b("appkey")));
                c25232c = new C25232c("https://" + c25199aM102906b.m102923a() + "/unisdk/rs/scripAndTokenForHttpsBx", c25228i, "POST", c25198a.m102907b("traceId"));
            } else {
                C25224e c25224e = new C25224e();
                c25224e.m103079a(c25198a.m102903a(C25211b.a.f95759a));
                c25224e.m103081b(c25198a.m102903a(C25211b.a.f95760b));
                c25224e.m103077a(c25228i);
                c25224e.m103078a(false);
                c25198a.m102901a("isCloseIpv4", c25199aM102906b.m102930h());
                c25198a.m102901a("isCloseIpv6", c25199aM102906b.m102931i());
                String str = "https://" + c25199aM102906b.m102924b() + "/unisdk/rs/scripAndTokenForHttpsBx";
                if (c25198a.m102909b("use2048PublicKey", false)) {
                    C25244c.m103186a("BaseRequest", "使用2对应的编码");
                    c25224e.m103080b("2");
                    strM103220a = C25251j.m103217a().m103221b(c25198a.m102903a(C25211b.a.f95759a));
                } else {
                    strM103220a = C25251j.m103217a().m103220a(c25198a.m102903a(C25211b.a.f95759a));
                }
                c25224e.m103083c(strM103220a);
                c25232c = new C25231b(str, c25224e, "POST", c25198a.m102907b("traceId"));
                if (iM102910c == 3) {
                    c25232c.m103119a(true);
                    c25198a.m102901a("doNetworkSwitch", true);
                } else {
                    c25232c.m103119a(false);
                    c25198a.m102901a("doNetworkSwitch", false);
                }
            }
            c25232c.m103118a("dnsParseResult", "1");
            c25232c.m103118a("interfaceVersion", "3.1");
            m103107a(c25232c, interfaceC25233d, c25198a);
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    private C25230a() {
    }

    /* renamed from: a */
    public void m103111a(boolean z11, C25198a c25198a, InterfaceC25233d interfaceC25233d) {
        C25221b c25221b = new C25221b();
        c25221b.m103067b("1.0");
        c25221b.m103068c("Android");
        c25221b.m103069d(C25253l.m103239b("AID", ""));
        c25221b.m103070e(z11 ? "1" : "0");
        c25221b.m103071f(C25209c.SDK_VERSION);
        c25221b.m103072g(c25198a.m102907b("appid"));
        c25221b.m103073h(c25221b.m103102x("iYm0HAnkxQtpvN44"));
        m103107a(new C25232c("https://" + c25198a.m102906b().m102925c() + "/client/uniConfig", c25221b, "POST", c25198a.m102907b("traceId")), interfaceC25233d, c25198a);
    }

    /* renamed from: a */
    public String m103108a(String str) {
        C25244c.m103186a("BaseRequest", "sha256=" + str);
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8")), 0).replace("\n", "");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void m103109a(C25198a c25198a, InterfaceC25233d interfaceC25233d) {
        C25225f c25225f = new C25225f();
        c25225f.m103084b(c25198a.m102907b("appid"));
        c25225f.m103086c(C25257p.m103258a());
        c25225f.m103087d(m103108a("1.0" + c25198a.m102907b("traceId") + c25225f.mo103040a() + c25225f.m103085c() + c25198a.m102907b("appkey")));
        c25198a.m102906b();
        m103107a(new C25232c("https://onekey2.cmpassport.com/unisdk/getSdkPageOption", c25225f, "POST", c25198a.m102907b("traceId")), interfaceC25233d, c25198a);
    }

    /* renamed from: a */
    public void m103110a(JSONObject jSONObject, C25198a c25198a, InterfaceC25233d interfaceC25233d) {
        C25226g c25226g = new C25226g();
        C25226g.a aVar = new C25226g.a();
        C25226g.b bVar = new C25226g.b();
        bVar.m103099e(C25259r.m103264b());
        bVar.m103101f(C25257p.m103258a());
        bVar.m103093b("2.0");
        bVar.m103095c(c25198a.m102908b("appid", ""));
        bVar.m103097d(bVar.m103102x(""));
        aVar.m103091a(jSONObject);
        c25226g.m103088a(aVar);
        c25226g.m103089a(bVar);
        m103107a(new C25232c("https://" + c25198a.m102906b().m102926d() + "/log/logReport", c25226g, "POST", c25198a.m102907b("traceId")), interfaceC25233d, c25198a);
    }

    /* renamed from: a */
    private void m103107a(final C25232c c25232c, final InterfaceC25233d interfaceC25233d, final C25198a c25198a) {
        C25218d c25218d = new C25218d();
        C25217c c25217c = new C25217c();
        C25215a c25215a = new C25215a();
        c25218d.m103033a(c25217c);
        c25217c.m103029a(c25215a);
        c25218d.mo103027a(c25232c, new InterfaceC25237c() { // from class: com.cmic.gen.sdk.c.c.a.1
            @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
            /* renamed from: a */
            public void mo103032a(C25236b c25236b) {
                if (c25232c.m103125g()) {
                    try {
                        JSONObject jSONObject = new JSONObject(c25236b.m103135c());
                        String string = jSONObject.has("resultcode") ? jSONObject.getString("resultcode") : jSONObject.getString(AbstractC30272b.JSON_ERRORCODE);
                        C25259r.m103265b(c25198a, string);
                        interfaceC25233d.mo102967a(string, jSONObject.optString(SocialConstants.PARAM_APP_DESC), jSONObject);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        mo103031a(C25235a.m103130a(102223));
                    }
                }
            }

            @Override // com.cmic.gen.sdk.p273c.p277d.InterfaceC25237c
            /* renamed from: a */
            public void mo103031a(C25235a c25235a) {
                if (c25232c.m103125g()) {
                    C25259r.m103265b(c25198a, String.valueOf(c25235a.m103131a()));
                    interfaceC25233d.mo102967a(String.valueOf(c25235a.m103131a()), c25235a.m103132b(), C25210d.m103010a(String.valueOf(c25235a.m103131a()), c25235a.m103132b()));
                }
            }
        }, c25198a);
    }
}
