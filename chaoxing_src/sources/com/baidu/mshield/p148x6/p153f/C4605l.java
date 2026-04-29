package com.baidu.mshield.p148x6.p153f;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p123a.C4508g;
import com.baidu.mshield.p122b.p124b.C4509a;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p149b.C4581c;
import com.baidu.mshield.p148x6.p150c.C4583b;
import com.baidu.mshield.p148x6.p151d.C4584a;
import com.baidu.mshield.p148x6.p152e.C4593h;
import com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a;
import com.baidu.mshield.p148x6.p153f.p154m.C4608c;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import org.json.JSONArray;
import org.json.JSONObject;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4605l {

    /* renamed from: a */
    public static String f12798a = null;

    /* renamed from: b */
    public static String f12799b = "";

    /* renamed from: c */
    public static String f12800c = "";

    /* renamed from: d */
    public static String f12801d = "";

    /* renamed from: e */
    public static String f12802e = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x6.f.l$a */
    public static class a extends AbstractC4606a {

        /* renamed from: b */
        public final /* synthetic */ int f12803b;

        /* renamed from: c */
        public final /* synthetic */ Context f12804c;

        public a(int i9, Context context) {
            this.f12803b = i9;
            this.f12804c = context;
        }

        @Override // com.baidu.mshield.p148x6.p153f.p154m.AbstractC4606a
        /* renamed from: a */
        public void mo12646a() {
            try {
                C4510a.m12008a("token respone order trigger token delay : " + this.f12803b);
                Thread.sleep((long) (this.f12803b * 1000));
                C4593h.m12640a(this.f12804c).m12642a(7);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x015e A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #2 {all -> 0x0087, blocks: (B:5:0x0004, B:12:0x001e, B:16:0x004c, B:32:0x007a, B:39:0x008a, B:41:0x0090, B:43:0x0096, B:45:0x00c5, B:47:0x00cb, B:49:0x00d1, B:51:0x00d7, B:44:0x00ae, B:52:0x00da, B:54:0x00e0, B:56:0x00e6, B:58:0x0115, B:60:0x011b, B:62:0x0121, B:64:0x0127, B:57:0x00fe, B:71:0x0158, B:73:0x015e, B:70:0x013c, B:30:0x0074, B:25:0x0067, B:20:0x005a, B:27:0x006b, B:22:0x005e, B:17:0x0051, B:65:0x012a, B:67:0x0137), top: B:86:0x0004, outer: #5, inners: #0, #1, #3, #4 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m12709a(Context context, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strM12563u;
        String strM12656b;
        String strM12651a;
        String strM12479A;
        String strM12656b2;
        String strM12651a2;
        synchronized (C4605l.class) {
            try {
                C4580b c4580b = new C4580b(context);
                if (System.currentTimeMillis() - c4580b.m12482D() < 300000) {
                    return -1;
                }
                String strOptString4 = null;
                String strM12608b = new C4584a(context, null).m12608b(str);
                c4580b.m12498a(System.currentTimeMillis());
                C4510a.m12011c("ret: " + strM12608b);
                if (TextUtils.isEmpty(strM12608b)) {
                    return -1;
                }
                JSONObject jSONObject = new JSONObject(strM12608b);
                try {
                    strOptString = jSONObject.optString("status");
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObject.optString("xid");
                } catch (Throwable th2) {
                    C4599f.m12685b(th2);
                    strOptString2 = null;
                }
                try {
                    strOptString3 = jSONObject.optString("bs");
                } catch (Throwable th3) {
                    C4599f.m12685b(th3);
                    strOptString3 = null;
                }
                if (strOptString != null && strOptString.equals("99999999")) {
                    return -99;
                }
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (C4583b.m12606b()) {
                        strM12479A = new C4580b(context).m12495Q();
                        strM12656b2 = C4595b.m12656b(context, "x_o_b_d");
                        strM12651a2 = C4595b.m12651a(context, ".x_o_b_d");
                    } else {
                        strM12479A = new C4580b(context).m12479A();
                        strM12656b2 = C4595b.m12656b(context, "x_b_d");
                        strM12651a2 = C4595b.m12651a(context, ".x_b_d");
                    }
                    if (!strOptString2.equals(strM12656b2) || !strOptString2.equals(strM12651a2) || !strOptString2.equals(strM12479A)) {
                        C4595b.m12660d(context, strOptString2);
                    }
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    if (C4583b.m12606b()) {
                        strM12563u = new C4580b(context).m12494P();
                        strM12656b = C4595b.m12656b(context, "g_m_o_bs");
                        strM12651a = C4595b.m12651a(context, ".g_m_o_bs");
                    } else {
                        strM12563u = new C4580b(context).m12563u();
                        strM12656b = C4595b.m12656b(context, "g_m_b_s");
                        strM12651a = C4595b.m12651a(context, ".g_m_b_s");
                    }
                    if (!strOptString3.equals(strM12656b) || !strOptString3.equals(strM12651a) || !strOptString3.equals(strM12563u)) {
                        C4595b.m12659c(context, strOptString3);
                    }
                }
                try {
                    strOptString4 = jSONObject.optString("ver");
                } catch (Throwable th4) {
                    C4510a.m12011c("1" + th4.toString());
                    C4599f.m12685b(th4);
                }
                if (TextUtils.isEmpty(strOptString4)) {
                    if (!TextUtils.isEmpty(strOptString4)) {
                    }
                    return 0;
                }
                C4595b.m12661e(context, strOptString4);
                if (!TextUtils.isEmpty(strOptString4)) {
                    C4595b.m12661e(context, strOptString4);
                }
                return 0;
            } catch (Throwable th5) {
                C4510a.m12011c("2" + th5.toString());
                C4599f.m12685b(th5);
                return -1;
            }
        }
    }

    /* renamed from: b */
    public static boolean m12713b(Context context) {
        try {
            C4580b c4580b = new C4580b(context);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - c4580b.m12487I() > 86400000) {
                c4580b.m12520e(1);
                c4580b.m12506b(jCurrentTimeMillis);
                C4510a.m12008a("time limit , reset last time and count");
            }
            int iM12486H = c4580b.m12486H();
            if (iM12486H >= c4580b.m12540k()) {
                C4510a.m12008a("count limit return false ");
                return false;
            }
            int i9 = iM12486H + 1;
            c4580b.m12520e(i9);
            C4510a.m12008a("count not limit return true , count : " + i9);
            return true;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return false;
        }
    }

    /* renamed from: b */
    public static void m12712b(Context context, String str) {
        int i9;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C4580b c4580b = new C4580b(context);
            JSONObject jSONObject = new JSONObject(str);
            C4510a.m12008a("sdata:" + str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("1");
            if (jSONObjectOptJSONObject != null) {
                c4580b.m12501a(C4580b.f12733a, jSONObjectOptJSONObject.toString());
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("2");
            if (jSONObjectOptJSONObject2 != null) {
                c4580b.m12501a(C4580b.f12734b, jSONObjectOptJSONObject2.toString());
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("3");
            if (jSONObjectOptJSONObject3 != null) {
                c4580b.m12501a(C4580b.f12735c, jSONObjectOptJSONObject3.toString());
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject(GeoFence.BUNDLE_KEY_LOCERRORCODE);
            if (jSONObjectOptJSONObject4 != null) {
                c4580b.m12501a(C4580b.f12736d, jSONObjectOptJSONObject4.toString());
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject(GeoFence.BUNDLE_KEY_FENCE);
            if (jSONObjectOptJSONObject5 != null) {
                c4580b.m12501a(C4580b.f12737e, jSONObjectOptJSONObject5.toString());
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(AiChannelData.channel_writing);
            if (jSONObjectOptJSONObject6 != null) {
                c4580b.m12501a(C4580b.f12738f, jSONObjectOptJSONObject6.toString());
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("7");
            if (jSONObjectOptJSONObject7 != null) {
                c4580b.m12501a(C4580b.f12739g, jSONObjectOptJSONObject7.toString());
            }
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("8");
            if (jSONObjectOptJSONObject8 != null) {
                c4580b.m12501a(C4580b.f12740h, jSONObjectOptJSONObject8.toString());
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject(AiChannelData.channel_translation);
            if (jSONObjectOptJSONObject9 != null) {
                c4580b.m12501a(C4580b.f12741i, jSONObjectOptJSONObject9.toString());
            }
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("10");
            if (jSONObjectOptJSONObject10 != null) {
                c4580b.m12501a(C4580b.f12742j, jSONObjectOptJSONObject10.toString());
            }
            JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("11");
            if (jSONObjectOptJSONObject11 != null) {
                c4580b.m12501a(C4580b.f12743k, jSONObjectOptJSONObject11.toString());
            }
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject(AiChannelData.channel_text_to_image);
            if (jSONObjectOptJSONObject12 != null) {
                c4580b.m12501a(C4580b.f12744l, jSONObjectOptJSONObject12.toString());
            }
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject(AiChannelData.channel_ppt);
            if (jSONObjectOptJSONObject13 != null) {
                c4580b.m12501a(C4580b.f12745m, jSONObjectOptJSONObject13.toString());
            }
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("14");
            if (jSONObjectOptJSONObject14 != null) {
                try {
                    JSONObject jSONObjectOptJSONObject15 = jSONObjectOptJSONObject14.optJSONObject("2");
                    if (jSONObjectOptJSONObject15 != null && jSONObjectOptJSONObject15.has("1")) {
                        String strOptString = jSONObjectOptJSONObject15.optString("1");
                        C4510a.m12008a("14 prv 1 origin : " + strOptString);
                        jSONObjectOptJSONObject15.put("1", Base64.encodeToString(AbstractC4504c.m11985a(strOptString.getBytes()), 0));
                        jSONObjectOptJSONObject14.put("2", jSONObjectOptJSONObject15);
                    }
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                }
                c4580b.m12501a(C4580b.f12746n, jSONObjectOptJSONObject14.toString());
            }
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("15");
            if (jSONObjectOptJSONObject16 != null) {
                try {
                    JSONObject jSONObject2 = jSONObjectOptJSONObject16.getJSONObject("2");
                    if (jSONObject2 != null && (i9 = jSONObject2.getInt("1")) != c4580b.m12551o() && i9 > 0) {
                        c4580b.m12543l(i9);
                    }
                } catch (Throwable th2) {
                    C4599f.m12685b(th2);
                }
            }
            JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("19");
            if (jSONObjectOptJSONObject17 != null) {
                C4510a.m12008a("emulator retry policy:" + jSONObjectOptJSONObject17.toString());
                JSONObject jSONObjectOptJSONObject18 = jSONObjectOptJSONObject17.optJSONObject("2");
                StringBuilder sb = new StringBuilder();
                sb.append("emulator 2 json:");
                sb.append(jSONObjectOptJSONObject18);
                C4510a.m12008a(sb.toString() == null ? "null" : jSONObjectOptJSONObject18.toString());
                if (jSONObjectOptJSONObject18 != null) {
                    int iOptInt = jSONObjectOptJSONObject18.optInt("1", 0);
                    C4510a.m12008a("emulator set totalCount:" + iOptInt);
                    c4580b.m12510c(iOptInt);
                }
            }
            JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("20");
            if (jSONObjectOptJSONObject19 != null) {
                c4580b.m12501a(C4580b.f12747o, jSONObjectOptJSONObject19.toString());
            }
            JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("22");
            if (jSONObjectOptJSONObject20 != null) {
                JSONObject jSONObjectOptJSONObject21 = jSONObjectOptJSONObject20.optJSONObject("2");
                C4510a.m12010b("intervalJson=" + jSONObjectOptJSONObject21);
                if (jSONObjectOptJSONObject21 != null) {
                    c4580b.m12523f(jSONObjectOptJSONObject21.optInt("1", InterfaceC5687r.f17547g1));
                    c4580b.m12532h(jSONObjectOptJSONObject21.optInt("2", 360));
                    c4580b.m12528g(jSONObjectOptJSONObject21.optInt("3", 360));
                    c4580b.m12505b(jSONObjectOptJSONObject21.optInt(AiChannelData.channel_writing, 10));
                    c4580b.m12538j(jSONObjectOptJSONObject21.optInt("7", 10));
                }
            }
            JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("23");
            if (jSONObjectOptJSONObject22 != null) {
                c4580b.m12501a(C4580b.f12748p, jSONObjectOptJSONObject22.toString());
            }
            JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("24");
            if (jSONObjectOptJSONObject23 != null) {
                c4580b.m12501a(C4580b.f12749q, jSONObjectOptJSONObject23.toString());
            }
            JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("25");
            if (jSONObjectOptJSONObject24 != null) {
                c4580b.m12501a(C4580b.f12750r, jSONObjectOptJSONObject24.toString());
            }
            JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("26");
            if (jSONObjectOptJSONObject25 != null) {
                c4580b.m12501a(C4580b.f12751s, jSONObjectOptJSONObject25.toString());
            }
            JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("27");
            if (jSONObjectOptJSONObject26 != null) {
                c4580b.m12501a(C4580b.f12752t, jSONObjectOptJSONObject26.toString());
            }
            JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("28");
            if (jSONObjectOptJSONObject27 != null) {
                c4580b.m12501a(C4580b.f12753u, jSONObjectOptJSONObject27.toString());
            }
            c4580b.m12558r(C4599f.m12687c());
            C4510a.m12008a("pull static Policy for load success");
        } catch (Throwable th3) {
            C4599f.m12685b(th3);
        }
    }

    /* renamed from: a */
    public static int m12710a(Context context, String str, int i9) {
        String strOptString;
        try {
            C4580b c4580b = new C4580b(context);
            if (!C4505d.m11989b(context)) {
                c4580b.m12515d(-1);
                return -100;
            }
            String strM12607a = new C4584a(context, null).m12607a(str);
            if (TextUtils.isEmpty(strM12607a)) {
                if (c4580b.m12484F() == 0) {
                    c4580b.m12515d(-2);
                }
                return -100;
            }
            c4580b.m12570x(strM12607a);
            JSONObject jSONObject = new JSONObject(strM12607a);
            C4581c c4581c = new C4581c(context);
            try {
                String strOptString2 = jSONObject.optString("token");
                if (!TextUtils.isEmpty(strOptString2)) {
                    if (i9 == 1) {
                        c4581c.m12577b(strOptString2);
                        c4581c.m12579c(String.valueOf(System.currentTimeMillis()));
                    } else {
                        c4581c.m12575a(strOptString2);
                        c4581c.m12581d(String.valueOf(System.currentTimeMillis()));
                        c4581c.m12577b("");
                        c4581c.m12579c("");
                        c4580b.m12516d(System.currentTimeMillis());
                    }
                }
                c4580b.m12530g(true);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
            try {
                strOptString = jSONObject.optString("nc");
            } catch (Throwable th2) {
                C4599f.m12685b(th2);
                strOptString = "";
            }
            if (c4580b.m12573z()) {
                c4580b.m12502a(false);
            }
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rmf");
                if (jSONObjectOptJSONObject != null) {
                    if (C4599f.m12681a(context, false)) {
                        c4580b.m12566v(jSONObjectOptJSONObject.toString());
                        f12802e = "";
                    } else {
                        f12802e = jSONObjectOptJSONObject.toString();
                        c4580b.m12553p();
                    }
                    C4510a.m12008a("getZidChecktor ungzRmf : " + new String(AbstractC4504c.m11987b(Base64.decode(jSONObjectOptJSONObject.optString("1").getBytes(), 0)), "utf-8"));
                } else {
                    f12802e = "";
                }
            } catch (Throwable th3) {
                C4599f.m12685b(th3);
            }
            if (!((TextUtils.equals(strOptString, "1") || (jSONObject.has("nt") && jSONObject.optInt("nt") > 0)) ? m12713b(context) : false)) {
                return 0;
            }
            try {
                if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, "1")) {
                    C4593h.m12640a(context).m12644a(2, true);
                }
            } catch (Throwable th4) {
                C4599f.m12685b(th4);
            }
            try {
                int iOptInt = jSONObject.optInt("op");
                c4580b.m12568w(jSONObject.optJSONArray("da").toString());
                c4580b.m12535i(iOptInt);
                if (jSONObject.has("nt") && jSONObject.optInt("nt") > 0) {
                    c4580b.m12530g(false);
                    C4608c.m12715b().m12717a(new a(jSONObject.optInt("nt"), context));
                }
                return 0;
            } catch (Throwable th5) {
                C4599f.m12685b(th5);
                return -100;
            }
        } catch (Throwable th6) {
            C4599f.m12685b(th6);
            try {
                C4580b c4580b2 = new C4580b(context);
                if (c4580b2.m12484F() == 0) {
                    c4580b2.m12515d(-4);
                }
            } catch (Throwable th7) {
                C4599f.m12685b(th7);
            }
            return -100;
        }
    }

    /* renamed from: a */
    public static String m12711a(Context context) {
        try {
            C4584a c4584a = new C4584a(context, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4509a.m12004a(context));
            JSONObject jSONObject2 = new JSONObject();
            C4580b c4580b = new C4580b(context);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1", c4580b.m12569x());
            String strM12490L = c4580b.m12490L();
            if (TextUtils.isEmpty(strM12490L)) {
                String strM11997a = C4508g.m11997a(context);
                C4510a.m12008a(" manufacturer: " + strM11997a.toLowerCase());
                if (!TextUtils.isEmpty(strM11997a)) {
                    strM12490L = C4522e.m12059a(strM11997a.toLowerCase());
                    c4580b.m12544l(strM12490L);
                }
            }
            jSONObject3.put("2", strM12490L);
            String strM12491M = c4580b.m12491M();
            if (TextUtils.isEmpty(strM12491M)) {
                String propertyByType = EngineImpl.getInstance(context).getPropertyByType("mod");
                C4510a.m12008a(" model: " + propertyByType.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType)) {
                    strM12491M = C4522e.m12059a(propertyByType.toLowerCase());
                    c4580b.m12548m(strM12491M);
                }
            }
            jSONObject3.put("3", strM12491M);
            String strM12559s = c4580b.m12559s();
            if (TextUtils.isEmpty(strM12559s)) {
                String lowerCase = Build.ID.toLowerCase();
                C4510a.m12008a(" buildId: " + lowerCase);
                strM12559s = C4522e.m12059a(lowerCase);
                c4580b.m12517d(strM12559s);
            }
            jSONObject3.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, strM12559s);
            String strM12514d = c4580b.m12514d();
            if (TextUtils.isEmpty(strM12514d)) {
                String strM12001b = C4508g.m12001b(context);
                C4510a.m12008a(" romName: " + strM12001b.toLowerCase());
                if (!TextUtils.isEmpty(strM12001b)) {
                    strM12514d = C4522e.m12059a(strM12001b.toLowerCase());
                    c4580b.m12562t(strM12514d);
                }
            }
            jSONObject3.put(GeoFence.BUNDLE_KEY_FENCE, strM12514d);
            String strM12519e = c4580b.m12519e();
            if (TextUtils.isEmpty(strM12519e)) {
                String strM12003c = C4508g.m12003c(context);
                C4510a.m12008a(" romVersion: " + strM12003c.toLowerCase());
                if (!TextUtils.isEmpty(strM12003c)) {
                    strM12519e = C4522e.m12059a(strM12003c.toLowerCase());
                    c4580b.m12564u(strM12519e);
                }
            }
            jSONObject3.put(AiChannelData.channel_writing, strM12519e);
            String strM12561t = c4580b.m12561t();
            if (TextUtils.isEmpty(strM12561t)) {
                String propertyByType2 = EngineImpl.getInstance(context).getPropertyByType("arv");
                C4510a.m12008a(" romVersion: " + propertyByType2.toLowerCase());
                if (!TextUtils.isEmpty(propertyByType2)) {
                    strM12561t = C4522e.m12059a(propertyByType2.toLowerCase());
                    c4580b.m12521e(strM12561t);
                }
            }
            jSONObject3.put("7", strM12561t);
            String strM12690d = C4599f.m12690d(context);
            if (TextUtils.isEmpty(strM12690d)) {
                jSONObject3.put(AiChannelData.channel_translation, "");
            } else {
                try {
                    jSONObject3.put(AiChannelData.channel_translation, new JSONObject(strM12690d).optString("2", ""));
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                }
            }
            jSONObject2.put("f", jSONObject3);
            jSONObject.put("module_section", new JSONArray().put(jSONObject2));
            C4510a.m12008a("f/2/sig post body : " + jSONObject.toString());
            return c4584a.m12609c(jSONObject.toString());
        } catch (Throwable unused) {
            return "";
        }
    }
}
