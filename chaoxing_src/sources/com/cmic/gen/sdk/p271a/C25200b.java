package com.cmic.gen.sdk.p271a;

import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.auth.C25209c;
import com.cmic.gen.sdk.p271a.C25199a;
import com.cmic.gen.sdk.p273c.p276c.C25230a;
import com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25256o;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25200b {

    /* renamed from: c */
    private static C25200b f95678c;

    /* renamed from: a */
    private C25199a f95679a;

    /* renamed from: b */
    private final C25199a f95680b;

    /* renamed from: d */
    private volatile boolean f95681d = false;

    /* renamed from: e */
    private a f95682e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo102969a(C25199a c25199a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m102959b(C25198a c25198a) {
        if (this.f95681d) {
            C25244c.m103186a("UmcConfigHandle", "正在获取配置中...");
        } else {
            this.f95681d = true;
            C25230a.m103106a().m103111a(false, c25198a, new InterfaceC25233d() { // from class: com.cmic.gen.sdk.a.b.1
                @Override // com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d
                /* renamed from: a */
                public void mo102967a(String str, String str2, JSONObject jSONObject) {
                    try {
                        if ("103000".equals(str)) {
                            C25200b.this.m102955a(jSONObject);
                            C25253l.m103236a("sdk_config_version", C25209c.SDK_VERSION);
                            C25200b c25200b = C25200b.this;
                            c25200b.f95679a = c25200b.m102961d();
                            if (C25200b.this.f95682e != null) {
                                C25200b.this.f95682e.mo102969a(C25200b.this.f95679a);
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    C25200b.this.f95681d = false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public C25199a m102961d() {
        return new C25199a.a().m102937a(C25202d.m102980b(this.f95680b.m102923a())).m102943c(C25202d.m102976a(this.f95680b.m102925c())).m102941b(C25202d.m102980b(this.f95680b.m102924b())).m102945d(C25202d.m102982c(this.f95680b.m102926d())).m102946d(C25202d.m102978a(this.f95680b.m102930h())).m102947e(C25202d.m102981b(this.f95680b.m102931i())).m102938a(C25202d.m102985e(this.f95680b.m102927e())).m102942b(C25202d.m102984d(this.f95680b.m102928f())).m102944c(C25202d.m102983c(this.f95680b.m102929g())).m102948f(C25202d.m102986f(this.f95680b.m102932j())).m102936a(C25202d.m102975a(this.f95680b.m102933k())).m102940b(C25202d.m102979b(this.f95680b.m102934l())).m102939a();
    }

    /* renamed from: c */
    public void m102966c() {
        C25253l.a aVarM103238b = C25253l.m103238b("sso_config_xf");
        aVarM103238b.m103246c();
        aVarM103238b.m103245b();
    }

    private C25200b(boolean z11) {
        C25199a c25199aM102939a = new C25199a.a().m102939a();
        this.f95680b = c25199aM102939a;
        if (!z11) {
            this.f95679a = m102961d();
        } else {
            this.f95679a = c25199aM102939a;
        }
    }

    /* renamed from: a */
    public void m102963a(a aVar) {
        this.f95682e = aVar;
    }

    /* renamed from: b */
    public C25199a m102965b() {
        return this.f95679a;
    }

    /* renamed from: a */
    public static C25200b m102951a(boolean z11) {
        if (f95678c == null) {
            synchronized (C25200b.class) {
                try {
                    if (f95678c == null) {
                        f95678c = new C25200b(z11);
                    }
                } finally {
                }
            }
        }
        return f95678c;
    }

    /* renamed from: a */
    public C25199a m102962a() {
        return this.f95680b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m102955a(JSONObject jSONObject) throws NumberFormatException {
        C25253l.a aVarM103238b = C25253l.m103238b("sso_config_xf");
        try {
            if (jSONObject.has("client_valid")) {
                aVarM103238b.m103243a("client_valid", System.currentTimeMillis() + (Integer.parseInt(jSONObject.getString("client_valid")) * 3600000));
            }
            if (jSONObject.has("Configlist")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("Configlist");
                if (jSONObject2.has("CHANGE_HOST")) {
                    String string = jSONObject2.getString("CHANGE_HOST");
                    if (string.contains("M007")) {
                        String strM102952a = m102952a(string, "M007");
                        if (!TextUtils.isEmpty(strM102952a)) {
                            aVarM103238b.m103244a("logHost", strM102952a);
                        }
                    }
                    if (string.contains("M008")) {
                        String strM102952a2 = m102952a(string, "M008");
                        if (!TextUtils.isEmpty(strM102952a2)) {
                            aVarM103238b.m103244a("https_get_phone_scrip_host", strM102952a2);
                        }
                    }
                    if (string.contains("M009")) {
                        String strM102952a3 = m102952a(string, "M009");
                        if (!TextUtils.isEmpty(strM102952a3)) {
                            aVarM103238b.m103244a("config_host", strM102952a3);
                        }
                    }
                } else {
                    aVarM103238b.m103241a("logHost");
                    aVarM103238b.m103241a("https_get_phone_scrip_host");
                    aVarM103238b.m103241a("config_host");
                }
                m102956a(jSONObject2, "CLOSE_FRIEND_WAPKS", "0", aVarM103238b);
                m102956a(jSONObject2, "CLOSE_LOGS_VERSION", "0", aVarM103238b);
                m102956a(jSONObject2, "CLOSE_IPV4_LIST", "0", aVarM103238b);
                m102956a(jSONObject2, "CLOSE_IPV6_LIST", "0", aVarM103238b);
                m102956a(jSONObject2, "CLOSE_M008_SDKVERSION_LIST", "0", aVarM103238b);
                m102956a(jSONObject2, "CLOSE_M008_APPID_LIST", "0", aVarM103238b);
                if (jSONObject2.has("LOGS_CONTROL")) {
                    String[] strArrSplit = jSONObject2.getString("LOGS_CONTROL").replace("h", "").split("&");
                    if (strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                        try {
                            int i11 = Integer.parseInt(strArrSplit[0]);
                            int i12 = Integer.parseInt(strArrSplit[1]);
                            aVarM103238b.m103242a("maxFailedLogTimes", i11);
                            aVarM103238b.m103242a("pauseTime", i12);
                        } catch (Exception unused) {
                            C25244c.m103186a("UmcConfigHandle", "解析日志上报限制时间次数异常");
                        }
                    }
                } else {
                    aVarM103238b.m103241a("maxFailedLogTimes");
                    aVarM103238b.m103241a("pauseTime");
                }
            }
            aVarM103238b.m103245b();
        } catch (Exception e11) {
            C25244c.m103186a("UmcConfigHandle", "配置项异常，配置失效");
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private String m102952a(String str, String str2) {
        String str3;
        String[] strArrSplit = str.split("&");
        int length = strArrSplit.length;
        int i11 = 0;
        while (true) {
            if (i11 < length) {
                str3 = strArrSplit[i11];
                if (str3.contains(str2)) {
                    break;
                }
                i11++;
            } else {
                str3 = "";
                break;
            }
        }
        return !TextUtils.isEmpty(str3) ? str3.substring(str3.lastIndexOf("=") + 1) : str3;
    }

    /* renamed from: a */
    private void m102956a(JSONObject jSONObject, String str, String str2, C25253l.a aVar) {
        if (jSONObject.has(str)) {
            String strOptString = jSONObject.optString(str, str2);
            if (!"CLOSE_FRIEND_WAPKS".equals(str)) {
                if (!"0".equals(strOptString) && !"1".equals(strOptString)) {
                    return;
                }
            } else {
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                if (!strOptString.contains("CU") && !strOptString.contains("CT") && !strOptString.contains("CM")) {
                    return;
                }
            }
            aVar.m103244a(str, jSONObject.optString(str, str2));
            return;
        }
        aVar.m103241a(str);
    }

    /* renamed from: a */
    public void m102964a(final C25198a c25198a) {
        if (C25202d.m102977a()) {
            C25256o.m103256a(new C25256o.a() { // from class: com.cmic.gen.sdk.a.b.2
                @Override // com.cmic.gen.sdk.p279e.C25256o.a
                /* renamed from: a */
                public void mo102968a() {
                    C25244c.m103188b("UmcConfigHandle", "开始拉取配置..");
                    C25200b.this.m102959b(c25198a);
                }
            });
        }
    }
}
