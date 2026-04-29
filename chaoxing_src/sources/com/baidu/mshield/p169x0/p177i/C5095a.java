package com.baidu.mshield.p169x0.p177i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p159d.C5037a;
import com.baidu.mshield.p155b.p161f.C5047d;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p169x0.EngineImpl;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p180l.C5100a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p182b.C5107c;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.utility.C5066c;
import com.taobao.accs.antibrush.C30177b;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.i.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5095a extends C5037a {

    /* renamed from: c */
    public C5096b f14434c;

    /* renamed from: b */
    public HashMap<String, String> m15679b() {
        HashMap<String, String> map;
        String strM15682a;
        String str;
        String str2;
        HashMap<String, String> map2 = new HashMap<>();
        String strOptString = "";
        try {
            byte[] bArrM15609d = C5081d.m15609d();
            try {
                strM15682a = this.f14434c.m15682a(URLEncoder.encode(Base64.encodeToString(C5047d.m15337d(bArrM15609d, C5048e.m15340a(C5066c.m15536b(this.f14275b)).getBytes()), 0)));
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
                strM15682a = "";
            }
            try {
                if (TextUtils.isEmpty(strM15682a)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    C5100a c5100a = new C5100a(this.f14275b);
                    jSONObject2.put("so", c5100a.m15742p());
                    jSONObject.put("jwl", jSONObject2);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    String strM15715c = c5100a.m15715c("plc114");
                    map = null;
                    try {
                        if (TextUtils.isEmpty(strM15715c)) {
                            str = strM15682a;
                            jSONObject4.put("4", "0");
                            jSONObject4.put("5", "0");
                            jSONObject4.put("6", "0");
                        } else {
                            JSONObject jSONObject5 = new JSONObject(strM15715c);
                            if (jSONObject5.has("5") && jSONObject5.optJSONObject("5").has("uv6")) {
                                String strOptString2 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("4", "");
                                str = strM15682a;
                                String strOptString3 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("5", "");
                                String strOptString4 = jSONObject5.optJSONObject("5").optJSONObject("uv6").optString("6", "");
                                jSONObject4.put("4", strOptString2);
                                jSONObject4.put("5", strOptString3);
                                jSONObject4.put("6", strOptString4);
                            } else {
                                str = strM15682a;
                            }
                        }
                        jSONObject3.put("uv6", jSONObject4);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("4", "");
                        String strM15715c2 = c5100a.m15715c("plc115");
                        if (!TextUtils.isEmpty(strM15715c2)) {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strM15715c2).optJSONObject("5");
                            if (jSONObjectOptJSONObject.has("uv4") && jSONObjectOptJSONObject.optJSONObject("uv4").has("4")) {
                                jSONObject6.put("4", jSONObjectOptJSONObject.optJSONObject("uv4").optString("4"));
                            }
                        }
                        jSONObject3.put("uv4", jSONObject6);
                        jSONObject.put(C30177b.KEY_SEC, jSONObject3);
                        try {
                            String strM15852y = new C5106b(this.f14275b).m15852y();
                            if (!TextUtils.isEmpty(strM15852y)) {
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("ver", strM15852y);
                                jSONObject.put("sig", jSONObject7);
                            }
                        } catch (Throwable th3) {
                            C5081d.m15594a(th3);
                        }
                        try {
                            C5106b c5106b = new C5106b(this.f14275b);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("1", c5106b.m15850x());
                            String strM15771L = c5106b.m15771L();
                            if (TextUtils.isEmpty(strM15771L)) {
                                String strM15278a = C5034g.m15278a(this.f14275b);
                                C5036a.m15291b(" manufacturer: " + strM15278a.toLowerCase());
                                if (!TextUtils.isEmpty(strM15278a)) {
                                    strM15771L = C5048e.m15340a(strM15278a.toLowerCase());
                                    c5106b.m15825l(strM15771L);
                                }
                            }
                            jSONObject8.put("2", strM15771L);
                            String strM15772M = c5106b.m15772M();
                            if (TextUtils.isEmpty(strM15772M)) {
                                String propertyByType = EngineImpl.getInstance(this.f14275b).getPropertyByType("mod");
                                C5036a.m15291b(" model: " + propertyByType.toLowerCase());
                                if (!TextUtils.isEmpty(propertyByType)) {
                                    strM15772M = C5048e.m15340a(propertyByType.toLowerCase());
                                    c5106b.m15829m(strM15772M);
                                }
                            }
                            jSONObject8.put("3", strM15772M);
                            String strM15840s = c5106b.m15840s();
                            if (TextUtils.isEmpty(strM15840s)) {
                                String lowerCase = Build.ID.toLowerCase();
                                C5036a.m15291b(" buildId: " + lowerCase);
                                strM15840s = C5048e.m15340a(lowerCase);
                                c5106b.m15798d(strM15840s);
                            }
                            jSONObject8.put("4", strM15840s);
                            String strM15795d = c5106b.m15795d();
                            if (TextUtils.isEmpty(strM15795d)) {
                                String strM15282b = C5034g.m15282b(this.f14275b);
                                C5036a.m15291b(" romName: " + strM15282b.toLowerCase());
                                if (!TextUtils.isEmpty(strM15282b)) {
                                    strM15795d = C5048e.m15340a(strM15282b.toLowerCase());
                                    c5106b.m15843t(strM15795d);
                                }
                            }
                            jSONObject8.put("5", strM15795d);
                            String strM15800e = c5106b.m15800e();
                            if (TextUtils.isEmpty(strM15800e)) {
                                String strM15284c = C5034g.m15284c(this.f14275b);
                                C5036a.m15291b(" romVersion: " + strM15284c.toLowerCase());
                                if (!TextUtils.isEmpty(strM15284c)) {
                                    strM15800e = C5048e.m15340a(strM15284c.toLowerCase());
                                    c5106b.m15845u(strM15800e);
                                }
                            }
                            jSONObject8.put("6", strM15800e);
                            String strM15842t = c5106b.m15842t();
                            if (TextUtils.isEmpty(strM15842t)) {
                                String propertyByType2 = EngineImpl.getInstance(this.f14275b).getPropertyByType("arv");
                                C5036a.m15291b(" romVersion: " + propertyByType2.toLowerCase());
                                if (!TextUtils.isEmpty(propertyByType2)) {
                                    strM15842t = C5048e.m15340a(propertyByType2.toLowerCase());
                                    c5106b.m15802e(strM15842t);
                                }
                            }
                            jSONObject8.put("7", strM15842t);
                            String strM15971d = C5125f.m15971d(this.f14275b);
                            if (TextUtils.isEmpty(strM15971d)) {
                                jSONObject8.put("9", "");
                            } else {
                                try {
                                    jSONObject8.put("9", new JSONObject(strM15971d).optString("2", ""));
                                } catch (Throwable th4) {
                                    C5081d.m15594a(th4);
                                }
                            }
                            jSONObject.put(C39598f.f143720f, jSONObject8);
                        } catch (Throwable th5) {
                            C5081d.m15594a(th5);
                        }
                        try {
                            jSONObject.put("prv", "1");
                            JSONObject jSONObject9 = new JSONObject();
                            jSONObject9.put("cu", C5081d.m15616i(this.f14275b));
                            jSONObject9.put("zi", C5066c.m15536b(this.f14275b));
                            jSONObject9.put("cuw", new C5107c(this.f14275b).m15855a());
                            jSONObject.put("ids", jSONObject9);
                        } catch (Throwable th6) {
                            C5081d.m15594a(th6);
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject);
                        String string = C5081d.m15586a(this.f14275b, "1044103", jSONArray).toString();
                        byte[] bArrM15685a = this.f14434c.m15685a(bArrM15609d, string);
                        C5036a.m15291b("getPolicy: " + string);
                        String str3 = str;
                        String strM15294a = m15294a(str3, bArrM15685a);
                        new C5106b(this.f14275b).m15781a(System.currentTimeMillis(), !TextUtils.isEmpty(strM15294a));
                        C5036a.m15291b("get policy r: " + strM15294a);
                        if (TextUtils.isEmpty(strM15294a)) {
                            return map;
                        }
                        try {
                            JSONObject jSONObject10 = new JSONObject(strM15294a);
                            String strOptString5 = jSONObject10.optString("skey");
                            strOptString = jSONObject10.optString("data");
                            str2 = new String(AbstractC5030c.m15268b(C5047d.m15334a(Base64.decode(strOptString.getBytes(), 0), C5047d.m15336c(Base64.decode(strOptString5.getBytes(), 0), m15293a().getBytes()))));
                        } catch (Throwable th7) {
                            C5081d.m15594a(th7);
                            str2 = strOptString;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            return map;
                        }
                        C5036a.m15291b("policy d: " + str2);
                        map2.put("url", str3);
                        map2.put("source", strM15294a);
                        map2.put("decrpt", str2);
                        return map2;
                    } catch (Throwable th8) {
                        th = th8;
                        C5081d.m15594a(th);
                        return map;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    map = null;
                }
            } catch (Throwable th10) {
                th = th10;
                C5081d.m15594a(th);
                return map;
            }
        } catch (Throwable th11) {
            th = th11;
            map = null;
            C5081d.m15594a(th);
            return map;
        }
    }

    public C5095a(Context context, Handler handler) {
        super(context, handler);
        this.f14275b = context;
        this.f14434c = C5096b.m15680a(context);
    }
}
