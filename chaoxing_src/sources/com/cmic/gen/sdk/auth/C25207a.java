package com.cmic.gen.sdk.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.cmic.gen.sdk.C25198a;
import com.cmic.gen.sdk.C25211b;
import com.cmic.gen.sdk.p273c.p276c.C25230a;
import com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d;
import com.cmic.gen.sdk.p279e.C25242a;
import com.cmic.gen.sdk.p279e.C25243b;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25245d;
import com.cmic.gen.sdk.p279e.C25250i;
import com.cmic.gen.sdk.p279e.C25253l;
import com.cmic.gen.sdk.p279e.C25254m;
import com.cmic.gen.sdk.p279e.C25256o;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONException;
import org.json.JSONObject;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.auth.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25207a {

    /* renamed from: c */
    @SuppressLint({"StaticFieldLeak"})
    private static C25207a f95711c;

    /* renamed from: a */
    private final C25230a f95712a = C25230a.m103106a();

    /* renamed from: b */
    private final Context f95713b;

    /* renamed from: c */
    private void m103000c(C25198a c25198a) throws UnsupportedEncodingException {
        byte[] bytes = new byte[0];
        if (c25198a.m102909b("use2048PublicKey", false)) {
            C25244c.m103186a("AuthnBusiness", "使用2048公钥对应的对称秘钥生成方式");
            bytes = C25242a.m103175a();
        } else {
            C25244c.m103186a("AuthnBusiness", "使用1024公钥对应的对称秘钥生成方式");
            try {
                bytes = UUID.randomUUID().toString().substring(0, 16).getBytes("utf-8");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        byte[] bArrM103175a = C25242a.m103175a();
        c25198a.m102902a(C25211b.a.f95759a, bytes);
        c25198a.m102902a(C25211b.a.f95760b, bArrM103175a);
        c25198a.m102900a("authType", "3");
    }

    /* renamed from: b */
    public void m103002b(final C25198a c25198a, final InterfaceC25208b interfaceC25208b) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        m102996a(c25198a);
        C25244c.m103188b("AuthnBusiness", "getScripAndToken start");
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100005");
        c25198a.m102900a("methodCostTime", c25198a.m102907b("methodCostTime") + "," + (System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        boolean zM102909b = c25198a.m102909b("isGotScrip", false);
        C25244c.m103188b("AuthnBusiness", "isGotScrip = " + zM102909b);
        if (!zM102909b) {
            m102999b(c25198a);
            if (!c25198a.m102909b("isCacheScrip", false)) {
                m103000c(c25198a);
                if (c25198a.m102910c("networktype") == 3 && !"loginAuth".equals(c25198a.m102907b("loginMethod")) && c25198a.m102910c("logintype") != 3) {
                    c25198a.m102901a("isRisk", true);
                }
            }
            if (c25198a.m102910c("logintype") == 1) {
                c25198a.m102900a("userCapaid", BasicPushStatus.SUCCESS_CODE);
            } else if (c25198a.m102910c("logintype") == 0) {
                c25198a.m102900a("userCapaid", "50");
            }
        }
        this.f95712a.m103112b(c25198a, new InterfaceC25233d() { // from class: com.cmic.gen.sdk.auth.a.2
            @Override // com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d
            /* renamed from: a */
            public void mo102967a(String str, String str2, JSONObject jSONObject) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
                C25207a.this.m102997a(c25198a, interfaceC25208b, str, str2, jSONObject);
            }
        });
    }

    private C25207a(Context context) {
        this.f95713b = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C25207a m102994a(Context context) {
        if (f95711c == null) {
            synchronized (C25207a.class) {
                try {
                    if (f95711c == null) {
                        f95711c = new C25207a(context);
                    }
                } finally {
                }
            }
        }
        return f95711c;
    }

    /* renamed from: a */
    public void m103001a(C25198a c25198a, InterfaceC25208b interfaceC25208b) {
        C25244c.m103188b("AuthnBusiness", "LoginCheck method start");
        int iM102910c = c25198a.m102910c("logintype");
        c25198a.m102900a("methodChain", c25198a.m102907b("methodChain") + ",100004");
        c25198a.m102900a("methodCostTime", c25198a.m102907b("methodCostTime") + "," + (System.currentTimeMillis() - c25198a.m102905b("methodCostTimePre", 0L)));
        c25198a.m102899a("methodCostTimePre", System.currentTimeMillis());
        if (c25198a.m102909b("isCacheScrip", false)) {
            String strM102908b = c25198a.m102908b("securityphone", "");
            if (iM102910c == 3) {
                interfaceC25208b.mo102993a("103000", C40111a.f146200j, c25198a, C25210d.m103008a(strM102908b));
                return;
            } else {
                m103002b(c25198a, interfaceC25208b);
                return;
            }
        }
        m103002b(c25198a, interfaceC25208b);
    }

    /* renamed from: b */
    private void m102999b(C25198a c25198a) throws NoSuchAlgorithmException {
        String packageName = this.f95713b.getPackageName();
        String strM103191a = C25245d.m103191a(C25254m.m103247a(this.f95713b, packageName));
        c25198a.m102900a("apppackage", packageName);
        c25198a.m102900a("appsign", strM103191a);
    }

    /* renamed from: a */
    private void m102996a(final C25198a c25198a) {
        C25256o.m103256a(new C25256o.a(this.f95713b, c25198a) { // from class: com.cmic.gen.sdk.auth.a.1
            @Override // com.cmic.gen.sdk.p279e.C25256o.a
            /* renamed from: a */
            public void mo102968a() {
                C25207a.this.f95712a.m103109a(c25198a, new InterfaceC25233d() { // from class: com.cmic.gen.sdk.auth.a.1.1
                    @Override // com.cmic.gen.sdk.p273c.p276c.InterfaceC25233d
                    /* renamed from: a */
                    public void mo102967a(String str, String str2, JSONObject jSONObject) {
                        C25244c.m103186a("AuthnBusiness", "jsonobj=" + jSONObject.toString());
                        try {
                            String strOptString = jSONObject.optString("authPrivacyLink", "");
                            C25244c.m103186a("AuthnBusiness", "authPrivacyLinkStr=" + strOptString);
                            JSONObject jSONObject2 = new JSONObject(strOptString.replace("\t", ""));
                            C25244c.m103186a("AuthnBusiness", "authPrivacyLink=" + jSONObject2.toString());
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("1");
                            C25244c.m103186a("AuthnBusiness", "cmcc=" + jSONObjectOptJSONObject.toString());
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("2");
                            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("3");
                            JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("4");
                            C25253l.m103236a("operator1", jSONObjectOptJSONObject.toString());
                            C25253l.m103236a("operator2", jSONObjectOptJSONObject2.toString());
                            C25253l.m103236a("operator3", jSONObjectOptJSONObject3.toString());
                            C25253l.m103236a("operator4", jSONObjectOptJSONObject4.toString());
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m102997a(C25198a c25198a, InterfaceC25208b interfaceC25208b, String str, String str2, JSONObject jSONObject) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        String strM103176b;
        String str3;
        JSONObject jSONObject2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject jSONObject3;
        String strOptString4;
        String str4;
        if ("103000".equals(str)) {
            String strOptString5 = jSONObject.optString("resultdata");
            if (TextUtils.isEmpty(strOptString5)) {
                strM103176b = jSONObject.toString();
            } else {
                strM103176b = C25242a.m103176b(c25198a.m102903a(C25211b.a.f95759a), strOptString5, c25198a.m102903a(C25211b.a.f95760b));
            }
            try {
                jSONObject3 = new JSONObject(strM103176b);
                try {
                    strOptString2 = jSONObject3.optString("phonescrip");
                    try {
                        strOptString4 = jSONObject3.optString("securityphone");
                    } catch (JSONException e11) {
                        e = e11;
                        jSONObject2 = jSONObject3;
                        str3 = null;
                    }
                } catch (JSONException e12) {
                    e = e12;
                    jSONObject2 = jSONObject3;
                    str3 = null;
                    strOptString = null;
                    strOptString2 = null;
                    strOptString3 = null;
                    e.printStackTrace();
                    jSONObject3 = jSONObject2;
                    strOptString4 = str3;
                    String str5 = strOptString2;
                    String str6 = strOptString3;
                    C25244c.m103188b("AuthnBusiness", "securityPhone  = " + strOptString4);
                    c25198a.m102900a("openId", str6);
                    c25198a.m102900a("phonescrip", str5);
                    c25198a.m102900a("securityphone", strOptString4);
                    if (!TextUtils.isEmpty(strOptString)) {
                    }
                    if (jSONObject3 != null) {
                    }
                }
                try {
                    strOptString = jSONObject3.optString("operatortype");
                    try {
                        strOptString3 = jSONObject3.optString("openId");
                    } catch (JSONException e13) {
                        e = e13;
                        str3 = strOptString4;
                        jSONObject2 = jSONObject3;
                        strOptString3 = null;
                        e.printStackTrace();
                        jSONObject3 = jSONObject2;
                        strOptString4 = str3;
                        String str52 = strOptString2;
                        String str62 = strOptString3;
                        C25244c.m103188b("AuthnBusiness", "securityPhone  = " + strOptString4);
                        c25198a.m102900a("openId", str62);
                        c25198a.m102900a("phonescrip", str52);
                        c25198a.m102900a("securityphone", strOptString4);
                        if (!TextUtils.isEmpty(strOptString)) {
                        }
                        if (jSONObject3 != null) {
                        }
                    }
                    try {
                        if (!jSONObject3.has("token")) {
                            if (jSONObject3.has("imageUrl") && jSONObject3.has("displayLogo")) {
                                C25253l.a aVarM103232a = C25253l.m103232a();
                                aVarM103232a.m103244a("imageUrl", jSONObject3.optString("imageUrl"));
                                aVarM103232a.m103244a("displayLogo", jSONObject3.optString("displayLogo"));
                                aVarM103232a.m103245b();
                            } else {
                                C25253l.a aVarM103232a2 = C25253l.m103232a();
                                aVarM103232a2.m103241a("imageUrl");
                                aVarM103232a2.m103241a("displayLogo");
                                aVarM103232a2.m103245b();
                            }
                        }
                        if (TextUtils.isEmpty(strOptString3)) {
                            strOptString3 = jSONObject3.optString("pcid");
                        }
                        C25243b.m103178a();
                        C25250i.m103207a(this.f95713b, strOptString4, strOptString);
                    } catch (JSONException e14) {
                        e = e14;
                        str3 = strOptString4;
                        jSONObject2 = jSONObject3;
                        e.printStackTrace();
                        jSONObject3 = jSONObject2;
                        strOptString4 = str3;
                        String str522 = strOptString2;
                        String str622 = strOptString3;
                        C25244c.m103188b("AuthnBusiness", "securityPhone  = " + strOptString4);
                        c25198a.m102900a("openId", str622);
                        c25198a.m102900a("phonescrip", str522);
                        c25198a.m102900a("securityphone", strOptString4);
                        if (!TextUtils.isEmpty(strOptString)) {
                        }
                        if (jSONObject3 != null) {
                        }
                    }
                } catch (JSONException e15) {
                    e = e15;
                    str3 = strOptString4;
                    jSONObject2 = jSONObject3;
                    strOptString = null;
                    strOptString3 = null;
                    e.printStackTrace();
                    jSONObject3 = jSONObject2;
                    strOptString4 = str3;
                    String str5222 = strOptString2;
                    String str6222 = strOptString3;
                    C25244c.m103188b("AuthnBusiness", "securityPhone  = " + strOptString4);
                    c25198a.m102900a("openId", str6222);
                    c25198a.m102900a("phonescrip", str5222);
                    c25198a.m102900a("securityphone", strOptString4);
                    if (!TextUtils.isEmpty(strOptString)) {
                    }
                    if (jSONObject3 != null) {
                    }
                }
            } catch (JSONException e16) {
                e = e16;
                str3 = null;
                jSONObject2 = null;
            }
            String str52222 = strOptString2;
            String str62222 = strOptString3;
            C25244c.m103188b("AuthnBusiness", "securityPhone  = " + strOptString4);
            c25198a.m102900a("openId", str62222);
            c25198a.m102900a("phonescrip", str52222);
            c25198a.m102900a("securityphone", strOptString4);
            if (!TextUtils.isEmpty(strOptString)) {
                c25198a.m102900a("operatortype", strOptString);
            }
            if (jSONObject3 != null) {
                if (c25198a.m102909b("isRisk", false)) {
                    str4 = strOptString4;
                } else {
                    str4 = strOptString4;
                    C25250i.m103209a(this.f95713b, str52222, str4, Long.parseLong(jSONObject3.optString("scripExpiresIn", "0")), c25198a.m102908b("scripKey", ""), c25198a.m102908b("scripType", ""));
                }
                if (c25198a.m102910c("logintype") == 3) {
                    interfaceC25208b.mo102993a(str, C40111a.f146200j, c25198a, C25210d.m103008a(str4));
                    return;
                } else {
                    if (c25198a.m102909b("isRisk", false)) {
                        c25198a.m102901a("isRisk", false);
                        c25198a.m102901a("isGotScrip", true);
                        m103002b(c25198a, interfaceC25208b);
                        return;
                    }
                    interfaceC25208b.mo102993a(str, str2, c25198a, jSONObject3);
                    return;
                }
            }
            C25244c.m103186a("AuthnBusiness", "返回103000，但是数据解析出错");
            interfaceC25208b.mo102993a(String.valueOf(102223), "数据解析异常", c25198a, C25210d.m103010a(String.valueOf(102223), "数据解析异常"));
            return;
        }
        if (c25198a.m102910c("logintype") == 3) {
            interfaceC25208b.mo102993a(str, C40111a.f146200j, c25198a, C25210d.m103012b(str, str2));
        } else {
            interfaceC25208b.mo102993a(str, str2, c25198a, jSONObject);
        }
    }
}
