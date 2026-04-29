package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p149b.C4581c;
import com.baidu.mshield.p148x6.p153f.C4595b;
import com.baidu.mshield.p148x6.p153f.C4597d;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.mshield.p148x6.p153f.C4600g;
import com.baidu.mshield.p148x6.p153f.C4603j;
import com.baidu.mshield.p148x6.p153f.C4605l;
import com.baidu.mshield.utility.C4540c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.xclient.gdid.C4845a;
import org.json.JSONArray;
import org.json.JSONObject;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4590e {

    /* renamed from: a */
    public Context f12768a;

    /* renamed from: b */
    public C4581c f12769b;

    /* renamed from: c */
    public int f12770c;

    /* renamed from: d */
    public int f12771d;

    public C4590e(Context context, int i9) {
        this(context, i9, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0272 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0012, B:12:0x0017, B:14:0x007b, B:16:0x0081, B:30:0x00ac, B:32:0x00b2, B:36:0x00ba, B:38:0x00ce, B:40:0x00e0, B:42:0x0104, B:44:0x0116, B:48:0x0130, B:50:0x0139, B:52:0x0155, B:54:0x015f, B:56:0x016f, B:58:0x017f, B:60:0x0191, B:62:0x019f, B:64:0x01ad, B:66:0x01be, B:68:0x01c9, B:69:0x01d0, B:71:0x01dd, B:75:0x01ea, B:77:0x01f9, B:83:0x021d, B:90:0x0234, B:93:0x023d, B:98:0x025c, B:100:0x0272, B:102:0x027d, B:104:0x0290, B:103:0x028a, B:88:0x022e, B:82:0x021a, B:19:0x0088, B:21:0x008e, B:29:0x00a9, B:23:0x0094, B:25:0x00a0, B:79:0x0203, B:85:0x0226), top: B:112:0x0004, outer: #1, inners: #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028a A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0012, B:12:0x0017, B:14:0x007b, B:16:0x0081, B:30:0x00ac, B:32:0x00b2, B:36:0x00ba, B:38:0x00ce, B:40:0x00e0, B:42:0x0104, B:44:0x0116, B:48:0x0130, B:50:0x0139, B:52:0x0155, B:54:0x015f, B:56:0x016f, B:58:0x017f, B:60:0x0191, B:62:0x019f, B:64:0x01ad, B:66:0x01be, B:68:0x01c9, B:69:0x01d0, B:71:0x01dd, B:75:0x01ea, B:77:0x01f9, B:83:0x021d, B:90:0x0234, B:93:0x023d, B:98:0x025c, B:100:0x0272, B:102:0x027d, B:104:0x0290, B:103:0x028a, B:88:0x022e, B:82:0x021a, B:19:0x0088, B:21:0x008e, B:29:0x00a9, B:23:0x0094, B:25:0x00a0, B:79:0x0203, B:85:0x0226), top: B:112:0x0004, outer: #1, inners: #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0203 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01be A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0012, B:12:0x0017, B:14:0x007b, B:16:0x0081, B:30:0x00ac, B:32:0x00b2, B:36:0x00ba, B:38:0x00ce, B:40:0x00e0, B:42:0x0104, B:44:0x0116, B:48:0x0130, B:50:0x0139, B:52:0x0155, B:54:0x015f, B:56:0x016f, B:58:0x017f, B:60:0x0191, B:62:0x019f, B:64:0x01ad, B:66:0x01be, B:68:0x01c9, B:69:0x01d0, B:71:0x01dd, B:75:0x01ea, B:77:0x01f9, B:83:0x021d, B:90:0x0234, B:93:0x023d, B:98:0x025c, B:100:0x0272, B:102:0x027d, B:104:0x0290, B:103:0x028a, B:88:0x022e, B:82:0x021a, B:19:0x0088, B:21:0x008e, B:29:0x00a9, B:23:0x0094, B:25:0x00a0, B:79:0x0203, B:85:0x0226), top: B:112:0x0004, outer: #1, inners: #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f9 A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0004, B:7:0x000c, B:8:0x0012, B:12:0x0017, B:14:0x007b, B:16:0x0081, B:30:0x00ac, B:32:0x00b2, B:36:0x00ba, B:38:0x00ce, B:40:0x00e0, B:42:0x0104, B:44:0x0116, B:48:0x0130, B:50:0x0139, B:52:0x0155, B:54:0x015f, B:56:0x016f, B:58:0x017f, B:60:0x0191, B:62:0x019f, B:64:0x01ad, B:66:0x01be, B:68:0x01c9, B:69:0x01d0, B:71:0x01dd, B:75:0x01ea, B:77:0x01f9, B:83:0x021d, B:90:0x0234, B:93:0x023d, B:98:0x025c, B:100:0x0272, B:102:0x027d, B:104:0x0290, B:103:0x028a, B:88:0x022e, B:82:0x021a, B:19:0x0088, B:21:0x008e, B:29:0x00a9, B:23:0x0094, B:25:0x00a0, B:79:0x0203, B:85:0x0226), top: B:112:0x0004, outer: #1, inners: #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023a  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m12628a() {
        String strM12531h;
        String strM12690d;
        String strM12255b;
        JSONObject jSONObjectM12678a;
        int iM12710a;
        int i9;
        try {
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
        synchronized (C4590e.class) {
            try {
                if (!C4515a.m12040d(this.f12768a)) {
                    C4510a.m12008a("run isCanRequestNetBackground=false");
                    return;
                }
                C4510a.m12008a("startzidcheck===" + this.f12770c + C6273f.f19308b + C4593h.f12778b);
                C4593h.f12778b = true;
                Object objM12655b = C4595b.m12655b(this.f12768a);
                String strM12576b = this.f12769b.m12576b();
                String strM12582e = this.f12769b.m12582e();
                String strM12578c = this.f12769b.m12578c();
                String strM12583f = this.f12769b.m12583f();
                String strM12580d = this.f12769b.m12580d();
                Object obj = strM12576b + "#" + strM12578c;
                if (!TextUtils.isEmpty(strM12583f) || TextUtils.isEmpty(strM12580d)) {
                    if (!TextUtils.isEmpty(strM12583f) && !TextUtils.isEmpty(strM12580d)) {
                        try {
                            if (Long.parseLong(strM12580d) > Long.parseLong(strM12583f)) {
                                if (!TextUtils.isEmpty(strM12578c)) {
                                    strM12576b = strM12578c;
                                }
                            }
                        } catch (Throwable th2) {
                            C4599f.m12685b(th2);
                        }
                    }
                    if (TextUtils.isEmpty(strM12576b) || TextUtils.isEmpty(strM12582e)) {
                        strM12582e = strM12576b;
                    }
                    Object objM12255b = C4540c.m12255b(this.f12768a);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("token", strM12582e);
                    jSONObject.put("ut", C4599f.m12694g(this.f12768a));
                    jSONObject.put("magic", objM12655b);
                    jSONObject.put("token_rt", this.f12769b.m12583f());
                    C4580b c4580b = new C4580b(this.f12768a);
                    c4580b.m12541k(this.f12770c);
                    Object objM12255b2 = C4540c.m12255b(this.f12768a);
                    jSONObject.put("mz", objM12255b);
                    jSONObject.put("ds", C4595b.m12650a(this.f12768a));
                    jSONObject.put("zid", objM12255b2);
                    jSONObject.put("act_st", String.valueOf(this.f12771d));
                    jSONObject.put("chn_st", C4599f.m12680a(this.f12768a, "plc95", false) ? "1" : "0");
                    jSONObject.put("os_ver", EngineImpl.getInstance(this.f12768a).getPropertyByType("arl"));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("1", c4580b.m12488J());
                    jSONObject2.put("2", c4580b.m12489K());
                    jSONObject2.put("3", jCurrentTimeMillis);
                    jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, c4580b.m12546m());
                    jSONObject.put("reason", jSONObject2);
                    jSONObject.put("tp", String.valueOf(this.f12770c));
                    jSONObject.put("tk", obj);
                    jSONObject.put("pd", String.valueOf(Process.myPid()));
                    jSONObject.put("lrc", String.valueOf(c4580b.m12484F()));
                    jSONObject.put("cc", c4580b.m12480B());
                    strM12531h = c4580b.m12531h();
                    if (!TextUtils.isEmpty(strM12531h)) {
                        jSONObject.put("dc", String.valueOf(C4597d.m12664a(c4580b.m12534i(), strM12531h)));
                    }
                    jSONObject.put("lre", c4580b.m12537j());
                    jSONObject.put("ipo", !c4580b.m12573z() ? "1" : "0");
                    strM12690d = C4599f.m12690d(this.f12768a);
                    if (TextUtils.isEmpty(strM12690d)) {
                        try {
                            jSONObject.put("rmf", new JSONObject(strM12690d).optString("2", ""));
                        } catch (Throwable th3) {
                            C4599f.m12685b(th3);
                        }
                    } else {
                        jSONObject.put("rmf", "");
                    }
                    m12629a(jSONObject);
                    c4580b.m12515d(0);
                    strM12255b = "";
                    try {
                        strM12255b = C4540c.m12255b(this.f12768a);
                    } catch (Throwable th4) {
                        C4599f.m12685b(th4);
                    }
                    if (TextUtils.isEmpty(strM12255b)) {
                        strM12255b = "";
                    }
                    jSONObject.put("cuid", strM12255b);
                    jSONObjectM12678a = C4599f.m12678a(this.f12768a, jSONObject, C4600g.f12796d, false);
                    iM12710a = C4605l.m12710a(this.f12768a, jSONObjectM12678a.toString(), this.f12771d);
                    for (i9 = 1; iM12710a == -100 && i9 < 3; i9++) {
                        Thread.sleep(2000L);
                        iM12710a = C4605l.m12710a(this.f12768a, jSONObjectM12678a.toString(), this.f12771d);
                    }
                    if (iM12710a != -100) {
                        c4580b.m12530g(false);
                        if (C4505d.m11989b(this.f12768a)) {
                            C4591f.m12632b(this.f12768a).m12633a(300000L);
                        }
                    } else {
                        c4580b.m12511c(jCurrentTimeMillis);
                        c4580b.m12515d(1);
                    }
                } else {
                    if (!TextUtils.isEmpty(strM12578c)) {
                        strM12576b = strM12578c;
                    }
                    if (TextUtils.isEmpty(strM12576b)) {
                        strM12582e = strM12576b;
                        Object objM12255b3 = C4540c.m12255b(this.f12768a);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("token", strM12582e);
                        jSONObject3.put("ut", C4599f.m12694g(this.f12768a));
                        jSONObject3.put("magic", objM12655b);
                        jSONObject3.put("token_rt", this.f12769b.m12583f());
                        C4580b c4580b2 = new C4580b(this.f12768a);
                        c4580b2.m12541k(this.f12770c);
                        Object objM12255b22 = C4540c.m12255b(this.f12768a);
                        jSONObject3.put("mz", objM12255b3);
                        jSONObject3.put("ds", C4595b.m12650a(this.f12768a));
                        jSONObject3.put("zid", objM12255b22);
                        jSONObject3.put("act_st", String.valueOf(this.f12771d));
                        jSONObject3.put("chn_st", C4599f.m12680a(this.f12768a, "plc95", false) ? "1" : "0");
                        jSONObject3.put("os_ver", EngineImpl.getInstance(this.f12768a).getPropertyByType("arl"));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        JSONObject jSONObject22 = new JSONObject();
                        jSONObject22.put("1", c4580b2.m12488J());
                        jSONObject22.put("2", c4580b2.m12489K());
                        jSONObject22.put("3", jCurrentTimeMillis2);
                        jSONObject22.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, c4580b2.m12546m());
                        jSONObject3.put("reason", jSONObject22);
                        jSONObject3.put("tp", String.valueOf(this.f12770c));
                        jSONObject3.put("tk", obj);
                        jSONObject3.put("pd", String.valueOf(Process.myPid()));
                        jSONObject3.put("lrc", String.valueOf(c4580b2.m12484F()));
                        jSONObject3.put("cc", c4580b2.m12480B());
                        strM12531h = c4580b2.m12531h();
                        if (!TextUtils.isEmpty(strM12531h)) {
                        }
                        jSONObject3.put("lre", c4580b2.m12537j());
                        jSONObject3.put("ipo", !c4580b2.m12573z() ? "1" : "0");
                        strM12690d = C4599f.m12690d(this.f12768a);
                        if (TextUtils.isEmpty(strM12690d)) {
                        }
                        m12629a(jSONObject3);
                        c4580b2.m12515d(0);
                        strM12255b = "";
                        strM12255b = C4540c.m12255b(this.f12768a);
                        if (TextUtils.isEmpty(strM12255b)) {
                        }
                        jSONObject3.put("cuid", strM12255b);
                        jSONObjectM12678a = C4599f.m12678a(this.f12768a, jSONObject3, C4600g.f12796d, false);
                        iM12710a = C4605l.m12710a(this.f12768a, jSONObjectM12678a.toString(), this.f12771d);
                        while (iM12710a == -100) {
                            Thread.sleep(2000L);
                            iM12710a = C4605l.m12710a(this.f12768a, jSONObjectM12678a.toString(), this.f12771d);
                        }
                        if (iM12710a != -100) {
                        }
                    }
                }
                C4593h.f12778b = false;
            } finally {
            }
        }
    }

    public C4590e(Context context, int i9, int i10) {
        this.f12768a = context;
        this.f12770c = i9;
        this.f12771d = i10;
        this.f12769b = new C4581c(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110 A[Catch: all -> 0x0118, TryCatch #2 {all -> 0x0118, blocks: (B:29:0x0082, B:34:0x008e, B:38:0x00a6, B:41:0x00db, B:46:0x0107, B:48:0x0110, B:51:0x011b, B:55:0x012e, B:56:0x0172, B:21:0x006c, B:26:0x007b, B:23:0x0072), top: B:64:0x006c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[Catch: all -> 0x0118, TRY_LEAVE, TryCatch #2 {all -> 0x0118, blocks: (B:29:0x0082, B:34:0x008e, B:38:0x00a6, B:41:0x00db, B:46:0x0107, B:48:0x0110, B:51:0x011b, B:55:0x012e, B:56:0x0172, B:21:0x006c, B:26:0x007b, B:23:0x0072), top: B:64:0x006c, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12629a(JSONObject jSONObject) {
        String str;
        Throwable th;
        String strOptString;
        String str2;
        String str3;
        String strM12483E;
        String strM12485G;
        String strM12690d;
        String strOptString2 = "";
        try {
            strM12690d = C4599f.m12690d(this.f12768a);
        } catch (Throwable th2) {
            str = "";
            th = th2;
            strOptString = str;
        }
        if (!TextUtils.isEmpty(strM12690d)) {
            JSONObject jSONObject2 = new JSONObject(strM12690d);
            String strOptString3 = jSONObject2.optString("1");
            if (TextUtils.isEmpty(strOptString3)) {
                str = "";
            } else {
                str = new String(AbstractC4504c.m11987b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                C4510a.m12008a("doRmfDetect ungzDrf : " + str);
            }
            try {
                strOptString = jSONObject2.optString("3");
                try {
                    strOptString2 = jSONObject2.optString("2");
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        C4599f.m12685b(th);
                        try {
                            jSONObject.put("15094", C4599f.m12676a(th));
                        } catch (Throwable th4) {
                            C4599f.m12685b(th4);
                        }
                        str2 = strOptString;
                        str3 = strOptString2;
                        strOptString2 = str;
                        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
                        C4580b c4580b = new C4580b(this.f12768a);
                        strM12483E = c4580b.m12483E();
                        if (TextUtils.isEmpty(strM12483E)) {
                        }
                        boolean zM12681a = C4599f.m12681a(this.f12768a, false);
                        jSONObject.put("15082", str3 + "#" + strM12483E + "#" + (zM12681a ? 1 : 0));
                        jSONObject.put("15083", str2);
                        strM12485G = c4580b.m12485G();
                        if (TextUtils.isEmpty(strM12485G)) {
                        }
                        jSONObject.put("15112", str3 + "#" + strM12485G + "#" + (zM12681a ? 1 : 0));
                        boolean zM13695f = C4845a.m13695f(this.f12768a);
                        jSONObject.put("15006", zM13695f ? "1" : "0");
                        if (TextUtils.isEmpty(strOptString2)) {
                        }
                    } catch (Throwable th5) {
                        C4599f.m12685b(th5);
                        return;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                strOptString = "";
            }
            str2 = strOptString;
            str3 = strOptString2;
            strOptString2 = str;
            jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
            C4580b c4580b2 = new C4580b(this.f12768a);
            strM12483E = c4580b2.m12483E();
            if (TextUtils.isEmpty(strM12483E)) {
                strM12483E = "#";
            }
            boolean zM12681a2 = C4599f.m12681a(this.f12768a, false);
            jSONObject.put("15082", str3 + "#" + strM12483E + "#" + (zM12681a2 ? 1 : 0));
            jSONObject.put("15083", str2);
            strM12485G = c4580b2.m12485G();
            if (TextUtils.isEmpty(strM12485G)) {
                strM12485G = "#";
            }
            jSONObject.put("15112", str3 + "#" + strM12485G + "#" + (zM12681a2 ? 1 : 0));
            boolean zM13695f2 = C4845a.m13695f(this.f12768a);
            jSONObject.put("15006", zM13695f2 ? "1" : "0");
            if (TextUtils.isEmpty(strOptString2)) {
                C4510a.m12008a("real machine sig is empty");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zM13695f2) {
                String strM12627a = m12627a(strOptString2, true);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C4510a.m12008a("cpp param 2 result : " + strM12627a);
                jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                jSONObject.put("15085", strM12627a);
                jSONObject.put("isj", "0");
                jSONObject.put("ise", "1");
                C4510a.m12010b("native cpp=" + strM12627a);
                return;
            }
            String strM12627a2 = m12627a(strOptString2, false);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            C4510a.m12008a("java param 2 result : " + strM12627a2);
            jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
            jSONObject.put("15085", strM12627a2);
            jSONObject.put("isj", "1");
            jSONObject.put("ise", "0");
            return;
        }
        str3 = "";
        str2 = str3;
        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
        C4580b c4580b22 = new C4580b(this.f12768a);
        strM12483E = c4580b22.m12483E();
        if (TextUtils.isEmpty(strM12483E)) {
        }
        boolean zM12681a22 = C4599f.m12681a(this.f12768a, false);
        jSONObject.put("15082", str3 + "#" + strM12483E + "#" + (zM12681a22 ? 1 : 0));
        jSONObject.put("15083", str2);
        strM12485G = c4580b22.m12485G();
        if (TextUtils.isEmpty(strM12485G)) {
        }
        jSONObject.put("15112", str3 + "#" + strM12485G + "#" + (zM12681a22 ? 1 : 0));
        boolean zM13695f22 = C4845a.m13695f(this.f12768a);
        jSONObject.put("15006", zM13695f22 ? "1" : "0");
        if (TextUtils.isEmpty(strOptString2)) {
        }
    }

    /* renamed from: a */
    public final String m12627a(String str, boolean z9) {
        int iOptInt;
        int iOptInt2;
        String strOptString;
        String strOptString2;
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                    iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    strOptString = jSONObjectOptJSONObject.optString(MapController.ITEM_LAYER_TAG);
                    strOptString2 = jSONObjectOptJSONObject.optString("value");
                } catch (Throwable th) {
                    C4599f.m12685b(th);
                }
                if (iOptInt2 != 0) {
                    str2 = "";
                    if (iOptInt2 == 2 || iOptInt2 == 3) {
                        String[] strArrSplit = strOptString.split("\\|");
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                        if (iOptInt2 == 2) {
                            if (z9) {
                                strValueOf = (String) C4845a.m13679a(25, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = C4603j.m12707b(str3, str4, str2, strOptString2);
                            }
                        } else if (z9) {
                            strValueOf = (String) C4845a.m13679a(26, strOptString, strOptString2, (Object) null);
                        } else {
                            strValueOf = C4603j.m12703a(str3, str4, str2, strOptString2);
                        }
                    }
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } else if (z9) {
                    strValueOf = (String) C4845a.m13679a(24, strOptString, strOptString2, (Object) null);
                } else {
                    strValueOf = String.valueOf(C4599f.m12686c(strOptString));
                }
                str2 = strValueOf;
                jSONObject.put(String.valueOf(iOptInt), str2);
            }
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
        return jSONObject.toString();
    }
}
