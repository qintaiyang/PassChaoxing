package com.baidu.mshield.p181x6.p186f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p156a.C5034g;
import com.baidu.mshield.p155b.p157b.C5035a;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p182b.C5107c;
import com.baidu.mshield.p181x6.p183c.C5109b;
import com.baidu.mshield.p181x6.p184d.C5110a;
import com.baidu.mshield.p181x6.p185e.C5119h;
import com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a;
import com.baidu.mshield.p181x6.p186f.p187m.C5134c;
import com.tencent.connect.common.Constants;
import org.json.JSONArray;
import org.json.JSONObject;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5131l {

    /* renamed from: a */
    public static String f14525a = null;

    /* renamed from: b */
    public static String f14526b = "";

    /* renamed from: c */
    public static String f14527c = "";

    /* renamed from: d */
    public static String f14528d = "";

    /* renamed from: e */
    public static String f14529e = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.f.l$a */
    public static class a extends AbstractC5132a {

        /* renamed from: b */
        public final /* synthetic */ int f14530b;

        /* renamed from: c */
        public final /* synthetic */ Context f14531c;

        public a(int i11, Context context) {
            this.f14530b = i11;
            this.f14531c = context;
        }

        @Override // com.baidu.mshield.p181x6.p186f.p187m.AbstractC5132a
        /* renamed from: a */
        public void mo15927a() {
            try {
                C5036a.m15289a("token respone order trigger token delay : " + this.f14530b);
                Thread.sleep((long) (this.f14530b * 1000));
                C5119h.m15921a(this.f14531c).m15923a(7);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x015e A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #2 {all -> 0x0087, blocks: (B:5:0x0004, B:12:0x001e, B:16:0x004c, B:32:0x007a, B:39:0x008a, B:41:0x0090, B:43:0x0096, B:45:0x00c5, B:47:0x00cb, B:49:0x00d1, B:51:0x00d7, B:44:0x00ae, B:52:0x00da, B:54:0x00e0, B:56:0x00e6, B:58:0x0115, B:60:0x011b, B:62:0x0121, B:64:0x0127, B:57:0x00fe, B:71:0x0158, B:73:0x015e, B:70:0x013c, B:30:0x0074, B:25:0x0067, B:20:0x005a, B:27:0x006b, B:22:0x005e, B:17:0x0051, B:65:0x012a, B:67:0x0137), top: B:86:0x0004, outer: #5, inners: #0, #1, #3, #4 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m15990a(Context context, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strM15844u;
        String strM15937b;
        String strM15932a;
        String strM15760A;
        String strM15937b2;
        String strM15932a2;
        synchronized (C5131l.class) {
            try {
                C5106b c5106b = new C5106b(context);
                if (System.currentTimeMillis() - c5106b.m15763D() < 300000) {
                    return -1;
                }
                String strOptString4 = null;
                String strM15889b = new C5110a(context, null).m15889b(str);
                c5106b.m15779a(System.currentTimeMillis());
                C5036a.m15292c("ret: " + strM15889b);
                if (TextUtils.isEmpty(strM15889b)) {
                    return -1;
                }
                JSONObject jSONObject = new JSONObject(strM15889b);
                try {
                    strOptString = jSONObject.optString("status");
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObject.optString("xid");
                } catch (Throwable th3) {
                    C5125f.m15966b(th3);
                    strOptString2 = null;
                }
                try {
                    strOptString3 = jSONObject.optString("bs");
                } catch (Throwable th4) {
                    C5125f.m15966b(th4);
                    strOptString3 = null;
                }
                if (strOptString != null && strOptString.equals("99999999")) {
                    return -99;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (C5109b.m15887b()) {
                        strM15760A = new C5106b(context).m15776Q();
                        strM15937b2 = C5121b.m15937b(context, "x_o_b_d");
                        strM15932a2 = C5121b.m15932a(context, ".x_o_b_d");
                    } else {
                        strM15760A = new C5106b(context).m15760A();
                        strM15937b2 = C5121b.m15937b(context, "x_b_d");
                        strM15932a2 = C5121b.m15932a(context, ".x_b_d");
                    }
                    if (!strOptString2.equals(strM15937b2) || !strOptString2.equals(strM15932a2) || !strOptString2.equals(strM15760A)) {
                        C5121b.m15941d(context, strOptString2);
                    }
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    if (C5109b.m15887b()) {
                        strM15844u = new C5106b(context).m15775P();
                        strM15937b = C5121b.m15937b(context, "g_m_o_bs");
                        strM15932a = C5121b.m15932a(context, ".g_m_o_bs");
                    } else {
                        strM15844u = new C5106b(context).m15844u();
                        strM15937b = C5121b.m15937b(context, "g_m_b_s");
                        strM15932a = C5121b.m15932a(context, ".g_m_b_s");
                    }
                    if (!strOptString3.equals(strM15937b) || !strOptString3.equals(strM15932a) || !strOptString3.equals(strM15844u)) {
                        C5121b.m15940c(context, strOptString3);
                    }
                }
                try {
                    strOptString4 = jSONObject.optString("ver");
                } catch (Throwable th5) {
                    C5036a.m15292c("1" + th5.toString());
                    C5125f.m15966b(th5);
                }
                if (TextUtils.isEmpty(strOptString4)) {
                    if (!TextUtils.isEmpty(strOptString4)) {
                    }
                    return 0;
                }
                C5121b.m15942e(context, strOptString4);
                if (!TextUtils.isEmpty(strOptString4)) {
                    C5121b.m15942e(context, strOptString4);
                }
                return 0;
            } catch (Throwable th6) {
                C5036a.m15292c("2" + th6.toString());
                C5125f.m15966b(th6);
                return -1;
            }
        }
    }

    /* renamed from: b */
    public static boolean m15994b(Context context) {
        try {
            C5106b c5106b = new C5106b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c5106b.m15768I() > 86400000) {
                c5106b.m15801e(1);
                c5106b.m15787b(jCurrentTimeMillis);
                C5036a.m15289a("time limit , reset last time and count");
            }
            int iM15767H = c5106b.m15767H();
            if (iM15767H >= c5106b.m15821k()) {
                C5036a.m15289a("count limit return false ");
                return false;
            }
            int i11 = iM15767H + 1;
            c5106b.m15801e(i11);
            C5036a.m15289a("count not limit return true , count : " + i11);
            return true;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return false;
        }
    }

    /* renamed from: b */
    public static void m15993b(Context context, String str) {
        int i11;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C5106b c5106b = new C5106b(context);
            JSONObject jSONObject = new JSONObject(str);
            C5036a.m15289a("sdata:" + str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("1");
            if (jSONObjectOptJSONObject != null) {
                c5106b.m15782a(C5106b.f14460a, jSONObjectOptJSONObject.toString());
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("2");
            if (jSONObjectOptJSONObject2 != null) {
                c5106b.m15782a(C5106b.f14461b, jSONObjectOptJSONObject2.toString());
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject3 != null) {
                c5106b.m15782a(C5106b.f14462c, jSONObjectOptJSONObject3.toString());
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("4");
            if (jSONObjectOptJSONObject4 != null) {
                c5106b.m15782a(C5106b.f14463d, jSONObjectOptJSONObject4.toString());
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("5");
            if (jSONObjectOptJSONObject5 != null) {
                c5106b.m15782a(C5106b.f14464e, jSONObjectOptJSONObject5.toString());
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("6");
            if (jSONObjectOptJSONObject6 != null) {
                c5106b.m15782a(C5106b.f14465f, jSONObjectOptJSONObject6.toString());
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("7");
            if (jSONObjectOptJSONObject7 != null) {
                c5106b.m15782a(C5106b.f14466g, jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("8");
            if (jSONObjectOptJSONObject8 != null) {
                c5106b.m15782a(C5106b.f14467h, jSONObjectOptJSONObject8.toString());
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("9");
            if (jSONObjectOptJSONObject9 != null) {
                c5106b.m15782a(C5106b.f14468i, jSONObjectOptJSONObject9.toString());
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("10");
            if (jSONObjectOptJSONObject10 != null) {
                c5106b.m15782a(C5106b.f14469j, jSONObjectOptJSONObject10.toString());
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("11");
            if (jSONObjectOptJSONObject11 != null) {
                c5106b.m15782a(C5106b.f14470k, jSONObjectOptJSONObject11.toString());
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("12");
            if (jSONObjectOptJSONObject12 != null) {
                c5106b.m15782a(C5106b.f14471l, jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("13");
            if (jSONObjectOptJSONObject13 != null) {
                c5106b.m15782a(C5106b.f14472m, jSONObjectOptJSONObject13.toString());
            }
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("14");
            if (jSONObjectOptJSONObject14 != null) {
                try {
                    JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject14.optJSONObject("2");
                    if (jSONObjectOptJSONObject15 != null && jSONObjectOptJSONObject15.has("1")) {
                        String strOptString = jSONObjectOptJSONObject15.optString("1");
                        C5036a.m15289a("14 prv 1 origin : " + strOptString);
                        jSONObjectOptJSONObject15.put("1", Base64.encodeToString(AbstractC5030c.m15266a(strOptString.getBytes()), 0));
                        jSONObjectOptJSONObject14.put("2", jSONObjectOptJSONObject15);
                    }
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                }
                c5106b.m15782a(C5106b.f14473n, jSONObjectOptJSONObject14.toString());
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject16 != null) {
                try {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject16.getJSONObject("2");
                    if (jSONObject2 != null && (i11 = jSONObject2.getInt("1")) != c5106b.m15832o() && i11 > 0) {
                        c5106b.m15824l(i11);
                    }
                } catch (Throwable th3) {
                    C5125f.m15966b(th3);
                }
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject(Constants.VIA_ACT_TYPE_NINETEEN);
            if (jSONObjectOptJSONObject17 != null) {
                C5036a.m15289a("emulator retry policy:" + jSONObjectOptJSONObject17.toString());
                JSONObject jSONObjectOptJSONObject18 = jSONObjectOptJSONObject17.optJSONObject("2");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("emulator 2 json:");
                sb2.append(jSONObjectOptJSONObject18);
                C5036a.m15289a(sb2.toString() == null ? "null" : jSONObjectOptJSONObject18.toString());
                if (jSONObjectOptJSONObject18 != null) {
                    int iOptInt = jSONObjectOptJSONObject18.optInt("1", 0);
                    C5036a.m15289a("emulator set totalCount:" + iOptInt);
                    c5106b.m15791c(iOptInt);
                }
            }
            JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject19 != null) {
                c5106b.m15782a(C5106b.f14474o, jSONObjectOptJSONObject19.toString());
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("22");
            if (jSONObjectOptJSONObject20 != null) {
                JSONObject jSONObjectOptJSONObject21 = jSONObjectOptJSONObject20.optJSONObject("2");
                C5036a.m15291b("intervalJson=" + jSONObjectOptJSONObject21);
                if (jSONObjectOptJSONObject21 != null) {
                    c5106b.m15804f(jSONObjectOptJSONObject21.optInt("1", 180));
                    c5106b.m15813h(jSONObjectOptJSONObject21.optInt("2", 360));
                    c5106b.m15809g(jSONObjectOptJSONObject21.optInt("3", 360));
                    c5106b.m15786b(jSONObjectOptJSONObject21.optInt("6", 10));
                    c5106b.m15819j(jSONObjectOptJSONObject21.optInt("7", 10));
                }
            }
            JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("23");
            if (jSONObjectOptJSONObject22 != null) {
                c5106b.m15782a(C5106b.f14475p, jSONObjectOptJSONObject22.toString());
            }
            JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("24");
            if (jSONObjectOptJSONObject23 != null) {
                c5106b.m15782a(C5106b.f14476q, jSONObjectOptJSONObject23.toString());
            }
            JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject(Constants.VIA_REPORT_TYPE_CHAT_AUDIO);
            if (jSONObjectOptJSONObject24 != null) {
                c5106b.m15782a(C5106b.f14477r, jSONObjectOptJSONObject24.toString());
            }
            JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject(Constants.VIA_REPORT_TYPE_CHAT_VIDEO);
            if (jSONObjectOptJSONObject25 != null) {
                c5106b.m15782a(C5106b.f14478s, jSONObjectOptJSONObject25.toString());
            }
            JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("27");
            if (jSONObjectOptJSONObject26 != null) {
                c5106b.m15782a(C5106b.f14479t, jSONObjectOptJSONObject26.toString());
            }
            JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject(Constants.VIA_ACT_TYPE_TWENTY_EIGHT);
            if (jSONObjectOptJSONObject27 != null) {
                c5106b.m15782a(C5106b.f14480u, jSONObjectOptJSONObject27.toString());
            }
            c5106b.m15839r(C5125f.m15968c());
            C5036a.m15289a("pull static Policy for load success");
        } catch (Throwable th4) {
            C5125f.m15966b(th4);
        }
    }

    /* renamed from: a */
    public static int m15991a(Context context, String str, int i11) {
        String strOptString;
        try {
            C5106b c5106b = new C5106b(context);
            if (!C5031d.m15270b(context)) {
                c5106b.m15796d(-1);
                return -100;
            }
            String strM15888a = new C5110a(context, null).m15888a(str);
            if (TextUtils.isEmpty(strM15888a)) {
                if (c5106b.m15765F() == 0) {
                    c5106b.m15796d(-2);
                }
                return -100;
            }
            c5106b.m15851x(strM15888a);
            JSONObject jSONObject = new JSONObject(strM15888a);
            C5107c c5107c = new C5107c(context);
            try {
                String strOptString2 = jSONObject.optString("token");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (i11 == 1) {
                        c5107c.m15858b(strOptString2);
                        c5107c.m15860c(String.valueOf(System.currentTimeMillis()));
                    } else {
                        c5107c.m15856a(strOptString2);
                        c5107c.m15862d(String.valueOf(System.currentTimeMillis()));
                        c5107c.m15858b("");
                        c5107c.m15860c("");
                        c5106b.m15797d(System.currentTimeMillis());
                    }
                }
                c5106b.m15811g(true);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
            try {
                strOptString = jSONObject.optString("nc");
            } catch (Throwable th3) {
                C5125f.m15966b(th3);
                strOptString = "";
            }
            if (c5106b.m15854z()) {
                c5106b.m15783a(false);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject != null) {
                    if (C5125f.m15962a(context, false)) {
                        c5106b.m15847v(jSONObjectOptJSONObject.toString());
                        f14529e = "";
                    } else {
                        f14529e = jSONObjectOptJSONObject.toString();
                        c5106b.m15834p();
                    }
                    C5036a.m15289a("getZidChecktor ungzRmf : " + new String(AbstractC5030c.m15268b(Base64.decode(jSONObjectOptJSONObject.optString("1").getBytes(), 0)), "utf-8"));
                } else {
                    f14529e = "";
                }
            } catch (Throwable th4) {
                C5125f.m15966b(th4);
            }
            if (!((TextUtils.equals(strOptString, "1") || (jSONObject.has("nt") && jSONObject.optInt("nt") > 0)) ? m15994b(context) : false)) {
                return 0;
            }
            try {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "1")) {
                    C5119h.m15921a(context).m15925a(2, true);
                }
            } catch (Throwable th5) {
                C5125f.m15966b(th5);
            }
            try {
                int iOptInt = jSONObject.optInt("op");
                c5106b.m15849w(jSONObject.optJSONArray("da").toString());
                c5106b.m15816i(iOptInt);
                if (jSONObject.has("nt") && jSONObject.optInt("nt") > 0) {
                    c5106b.m15811g(false);
                    C5134c.m15996b().m15998a(new a(jSONObject.optInt("nt"), context));
                }
                return 0;
            } catch (Throwable th6) {
                C5125f.m15966b(th6);
                return -100;
            }
        } catch (Throwable th7) {
            C5125f.m15966b(th7);
            try {
                C5106b c5106b2 = new C5106b(context);
                if (c5106b2.m15765F() == 0) {
                    c5106b2.m15796d(-4);
                }
            } catch (Throwable th8) {
                C5125f.m15966b(th8);
            }
            return -100;
        }
    }

    /* renamed from: a */
    public static String m15992a(Context context) {
        try {
            C5110a c5110a = new C5110a(context, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("4", C5035a.m15285a(context));
            JSONObject jSONObject2 = new JSONObject();
            C5106b c5106b = new C5106b(context);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1", c5106b.m15850x());
            String strM15771L = c5106b.m15771L();
            if (TextUtils.isEmpty(strM15771L)) {
                String strM15278a = C5034g.m15278a(context);
                C5036a.m15289a(" manufacturer: " + strM15278a.toLowerCase());
                if (!TextUtils.isEmpty(strM15278a)) {
                    strM15771L = C5048e.m15340a(strM15278a.toLowerCase());
                    c5106b.m15825l(strM15771L);
                }
            }
            jSONObject3.put("2", strM15771L);
            String strM15772M = c5106b.m15772M();
            if (TextUtils.isEmpty(strM15772M)) {
                String propertyByType = EngineImpl.getInstance(context).getPropertyByType("mod");
                C5036a.m15289a(" model: " + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    strM15772M = C5048e.m15340a(propertyByType.toLowerCase());
                    c5106b.m15829m(strM15772M);
                }
            }
            jSONObject3.put("3", strM15772M);
            String strM15840s = c5106b.m15840s();
            if (TextUtils.isEmpty(strM15840s)) {
                String lowerCase = Build.ID.toLowerCase();
                C5036a.m15289a(" buildId: " + lowerCase);
                strM15840s = C5048e.m15340a(lowerCase);
                c5106b.m15798d(strM15840s);
            }
            jSONObject3.put("4", strM15840s);
            String strM15795d = c5106b.m15795d();
            if (TextUtils.isEmpty(strM15795d)) {
                String strM15282b = C5034g.m15282b(context);
                C5036a.m15289a(" romName: " + strM15282b.toLowerCase());
                if (!TextUtils.isEmpty(strM15282b)) {
                    strM15795d = C5048e.m15340a(strM15282b.toLowerCase());
                    c5106b.m15843t(strM15795d);
                }
            }
            jSONObject3.put("5", strM15795d);
            String strM15800e = c5106b.m15800e();
            if (TextUtils.isEmpty(strM15800e)) {
                String strM15284c = C5034g.m15284c(context);
                C5036a.m15289a(" romVersion: " + strM15284c.toLowerCase());
                if (!TextUtils.isEmpty(strM15284c)) {
                    strM15800e = C5048e.m15340a(strM15284c.toLowerCase());
                    c5106b.m15845u(strM15800e);
                }
            }
            jSONObject3.put("6", strM15800e);
            String strM15842t = c5106b.m15842t();
            if (TextUtils.isEmpty(strM15842t)) {
                String propertyByType2 = EngineImpl.getInstance(context).getPropertyByType("arv");
                C5036a.m15289a(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    strM15842t = C5048e.m15340a(propertyByType2.toLowerCase());
                    c5106b.m15802e(strM15842t);
                }
            }
            jSONObject3.put("7", strM15842t);
            String strM15971d = C5125f.m15971d(context);
            if (TextUtils.isEmpty(strM15971d)) {
                jSONObject3.put("9", "");
            } else {
                try {
                    jSONObject3.put("9", new JSONObject(strM15971d).optString("2", ""));
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                }
            }
            jSONObject2.put(C39598f.f143720f, jSONObject3);
            jSONObject.put("module_section", new JSONArray().put(jSONObject2));
            C5036a.m15289a("f/2/sig post body : " + jSONObject.toString());
            return c5110a.m15890c(jSONObject.toString());
        } catch (Throwable unused) {
            return "";
        }
    }
}
