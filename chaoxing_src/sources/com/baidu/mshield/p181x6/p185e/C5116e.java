package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p182b.C5107c;
import com.baidu.mshield.p181x6.p186f.C5121b;
import com.baidu.mshield.p181x6.p186f.C5123d;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.mshield.p181x6.p186f.C5126g;
import com.baidu.mshield.p181x6.p186f.C5129j;
import com.baidu.mshield.p181x6.p186f.C5131l;
import com.baidu.mshield.utility.C5066c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.xclient.gdid.C5371a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.ccg.C30869a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5116e {

    /* renamed from: a */
    public Context f14495a;

    /* renamed from: b */
    public C5107c f14496b;

    /* renamed from: c */
    public int f14497c;

    /* renamed from: d */
    public int f14498d;

    public C5116e(Context context, int i11) {
        this(context, i11, 0);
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
    public void m15909a() {
        String strM15812h;
        String strM15971d;
        String strM15536b;
        JSONObject jSONObjectM15959a;
        int iM15991a;
        int i11;
        try {
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
        synchronized (C5116e.class) {
            try {
                if (!C5041a.m15321d(this.f14495a)) {
                    C5036a.m15289a("run isCanRequestNetBackground=false");
                    return;
                }
                C5036a.m15289a("startzidcheck===" + this.f14497c + ";" + C5119h.f14505b);
                C5119h.f14505b = true;
                Object objM15936b = C5121b.m15936b(this.f14495a);
                String strM15857b = this.f14496b.m15857b();
                String strM15863e = this.f14496b.m15863e();
                String strM15859c = this.f14496b.m15859c();
                String strM15864f = this.f14496b.m15864f();
                String strM15861d = this.f14496b.m15861d();
                Object obj = strM15857b + "#" + strM15859c;
                if (!TextUtils.isEmpty(strM15864f) || TextUtils.isEmpty(strM15861d)) {
                    if (!TextUtils.isEmpty(strM15864f) && !TextUtils.isEmpty(strM15861d)) {
                        try {
                            if (Long.parseLong(strM15861d) > Long.parseLong(strM15864f)) {
                                if (!TextUtils.isEmpty(strM15859c)) {
                                    strM15857b = strM15859c;
                                }
                            }
                        } catch (Throwable th3) {
                            C5125f.m15966b(th3);
                        }
                    }
                    if (TextUtils.isEmpty(strM15857b) || TextUtils.isEmpty(strM15863e)) {
                        strM15863e = strM15857b;
                    }
                    Object objM15536b = C5066c.m15536b(this.f14495a);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("token", strM15863e);
                    jSONObject.put("ut", C5125f.m15975g(this.f14495a));
                    jSONObject.put("magic", objM15936b);
                    jSONObject.put("token_rt", this.f14496b.m15864f());
                    C5106b c5106b = new C5106b(this.f14495a);
                    c5106b.m15822k(this.f14497c);
                    Object objM15536b2 = C5066c.m15536b(this.f14495a);
                    jSONObject.put("mz", objM15536b);
                    jSONObject.put("ds", C5121b.m15931a(this.f14495a));
                    jSONObject.put(C30777bt.f117988al, objM15536b2);
                    jSONObject.put("act_st", String.valueOf(this.f14498d));
                    jSONObject.put("chn_st", C5125f.m15961a(this.f14495a, "plc95", false) ? "1" : "0");
                    jSONObject.put("os_ver", EngineImpl.getInstance(this.f14495a).getPropertyByType("arl"));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("1", c5106b.m15769J());
                    jSONObject2.put("2", c5106b.m15770K());
                    jSONObject2.put("3", jCurrentTimeMillis);
                    jSONObject2.put("4", c5106b.m15827m());
                    jSONObject.put(C8560b.f28065B, jSONObject2);
                    jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE, String.valueOf(this.f14497c));
                    jSONObject.put("tk", obj);
                    jSONObject.put(AdvanceSettingEx.PRIORITY_DISPLAY, String.valueOf(Process.myPid()));
                    jSONObject.put("lrc", String.valueOf(c5106b.m15765F()));
                    jSONObject.put(C30869a.f118750a, c5106b.m15761B());
                    strM15812h = c5106b.m15812h();
                    if (!TextUtils.isEmpty(strM15812h)) {
                        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_DESCRIPTOR, String.valueOf(C5123d.m15945a(c5106b.m15815i(), strM15812h)));
                    }
                    jSONObject.put("lre", c5106b.m15818j());
                    jSONObject.put("ipo", !c5106b.m15854z() ? "1" : "0");
                    strM15971d = C5125f.m15971d(this.f14495a);
                    if (TextUtils.isEmpty(strM15971d)) {
                        try {
                            jSONObject.put("rmf", new JSONObject(strM15971d).optString("2", ""));
                        } catch (Throwable th4) {
                            C5125f.m15966b(th4);
                        }
                    } else {
                        jSONObject.put("rmf", "");
                    }
                    m15910a(jSONObject);
                    c5106b.m15796d(0);
                    strM15536b = "";
                    try {
                        strM15536b = C5066c.m15536b(this.f14495a);
                    } catch (Throwable th5) {
                        C5125f.m15966b(th5);
                    }
                    if (TextUtils.isEmpty(strM15536b)) {
                        strM15536b = "";
                    }
                    jSONObject.put("cuid", strM15536b);
                    jSONObjectM15959a = C5125f.m15959a(this.f14495a, jSONObject, C5126g.f14523d, false);
                    iM15991a = C5131l.m15991a(this.f14495a, jSONObjectM15959a.toString(), this.f14498d);
                    for (i11 = 1; iM15991a == -100 && i11 < 3; i11++) {
                        Thread.sleep(C23470c.f86893b);
                        iM15991a = C5131l.m15991a(this.f14495a, jSONObjectM15959a.toString(), this.f14498d);
                    }
                    if (iM15991a != -100) {
                        c5106b.m15811g(false);
                        if (C5031d.m15270b(this.f14495a)) {
                            C5117f.m15913b(this.f14495a).m15914a(300000L);
                        }
                    } else {
                        c5106b.m15792c(jCurrentTimeMillis);
                        c5106b.m15796d(1);
                    }
                } else {
                    if (!TextUtils.isEmpty(strM15859c)) {
                        strM15857b = strM15859c;
                    }
                    if (TextUtils.isEmpty(strM15857b)) {
                        strM15863e = strM15857b;
                        Object objM15536b3 = C5066c.m15536b(this.f14495a);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("token", strM15863e);
                        jSONObject3.put("ut", C5125f.m15975g(this.f14495a));
                        jSONObject3.put("magic", objM15936b);
                        jSONObject3.put("token_rt", this.f14496b.m15864f());
                        C5106b c5106b2 = new C5106b(this.f14495a);
                        c5106b2.m15822k(this.f14497c);
                        Object objM15536b22 = C5066c.m15536b(this.f14495a);
                        jSONObject3.put("mz", objM15536b3);
                        jSONObject3.put("ds", C5121b.m15931a(this.f14495a));
                        jSONObject3.put(C30777bt.f117988al, objM15536b22);
                        jSONObject3.put("act_st", String.valueOf(this.f14498d));
                        jSONObject3.put("chn_st", C5125f.m15961a(this.f14495a, "plc95", false) ? "1" : "0");
                        jSONObject3.put("os_ver", EngineImpl.getInstance(this.f14495a).getPropertyByType("arl"));
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        JSONObject jSONObject22 = new JSONObject();
                        jSONObject22.put("1", c5106b2.m15769J());
                        jSONObject22.put("2", c5106b2.m15770K());
                        jSONObject22.put("3", jCurrentTimeMillis2);
                        jSONObject22.put("4", c5106b2.m15827m());
                        jSONObject3.put(C8560b.f28065B, jSONObject22);
                        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_REQUEST_TYPE, String.valueOf(this.f14497c));
                        jSONObject3.put("tk", obj);
                        jSONObject3.put(AdvanceSettingEx.PRIORITY_DISPLAY, String.valueOf(Process.myPid()));
                        jSONObject3.put("lrc", String.valueOf(c5106b2.m15765F()));
                        jSONObject3.put(C30869a.f118750a, c5106b2.m15761B());
                        strM15812h = c5106b2.m15812h();
                        if (!TextUtils.isEmpty(strM15812h)) {
                        }
                        jSONObject3.put("lre", c5106b2.m15818j());
                        jSONObject3.put("ipo", !c5106b2.m15854z() ? "1" : "0");
                        strM15971d = C5125f.m15971d(this.f14495a);
                        if (TextUtils.isEmpty(strM15971d)) {
                        }
                        m15910a(jSONObject3);
                        c5106b2.m15796d(0);
                        strM15536b = "";
                        strM15536b = C5066c.m15536b(this.f14495a);
                        if (TextUtils.isEmpty(strM15536b)) {
                        }
                        jSONObject3.put("cuid", strM15536b);
                        jSONObjectM15959a = C5125f.m15959a(this.f14495a, jSONObject3, C5126g.f14523d, false);
                        iM15991a = C5131l.m15991a(this.f14495a, jSONObjectM15959a.toString(), this.f14498d);
                        while (iM15991a == -100) {
                            Thread.sleep(C23470c.f86893b);
                            iM15991a = C5131l.m15991a(this.f14495a, jSONObjectM15959a.toString(), this.f14498d);
                        }
                        if (iM15991a != -100) {
                        }
                    }
                }
                C5119h.f14505b = false;
            } finally {
            }
        }
    }

    public C5116e(Context context, int i11, int i12) {
        this.f14495a = context;
        this.f14497c = i11;
        this.f14498d = i12;
        this.f14496b = new C5107c(context);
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
    public final void m15910a(JSONObject jSONObject) {
        String str;
        Throwable th2;
        String strOptString;
        String str2;
        String str3;
        String strM15764E;
        String strM15766G;
        String strM15971d;
        String strOptString2 = "";
        try {
            strM15971d = C5125f.m15971d(this.f14495a);
        } catch (Throwable th3) {
            str = "";
            th2 = th3;
            strOptString = str;
        }
        if (!TextUtils.isEmpty(strM15971d)) {
            JSONObject jSONObject2 = new JSONObject(strM15971d);
            String strOptString3 = jSONObject2.optString("1");
            if (TextUtils.isEmpty(strOptString3)) {
                str = "";
            } else {
                str = new String(AbstractC5030c.m15268b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                C5036a.m15289a("doRmfDetect ungzDrf : " + str);
            }
            try {
                strOptString = jSONObject2.optString("3");
                try {
                    strOptString2 = jSONObject2.optString("2");
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        C5125f.m15966b(th2);
                        try {
                            jSONObject.put("15094", C5125f.m15957a(th2));
                        } catch (Throwable th5) {
                            C5125f.m15966b(th5);
                        }
                        str2 = strOptString;
                        str3 = strOptString2;
                        strOptString2 = str;
                        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
                        C5106b c5106b = new C5106b(this.f14495a);
                        strM15764E = c5106b.m15764E();
                        if (TextUtils.isEmpty(strM15764E)) {
                        }
                        boolean zM15962a = C5125f.m15962a(this.f14495a, false);
                        jSONObject.put("15082", str3 + "#" + strM15764E + "#" + (zM15962a ? 1 : 0));
                        jSONObject.put("15083", str2);
                        strM15766G = c5106b.m15766G();
                        if (TextUtils.isEmpty(strM15766G)) {
                        }
                        jSONObject.put("15112", str3 + "#" + strM15766G + "#" + (zM15962a ? 1 : 0));
                        boolean zM16976f = C5371a.m16976f(this.f14495a);
                        jSONObject.put("15006", zM16976f ? "1" : "0");
                        if (TextUtils.isEmpty(strOptString2)) {
                        }
                    } catch (Throwable th6) {
                        C5125f.m15966b(th6);
                        return;
                    }
                }
            } catch (Throwable th7) {
                th2 = th7;
                strOptString = "";
            }
            str2 = strOptString;
            str3 = strOptString2;
            strOptString2 = str;
            jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
            C5106b c5106b2 = new C5106b(this.f14495a);
            strM15764E = c5106b2.m15764E();
            if (TextUtils.isEmpty(strM15764E)) {
                strM15764E = "#";
            }
            boolean zM15962a2 = C5125f.m15962a(this.f14495a, false);
            jSONObject.put("15082", str3 + "#" + strM15764E + "#" + (zM15962a2 ? 1 : 0));
            jSONObject.put("15083", str2);
            strM15766G = c5106b2.m15766G();
            if (TextUtils.isEmpty(strM15766G)) {
                strM15766G = "#";
            }
            jSONObject.put("15112", str3 + "#" + strM15766G + "#" + (zM15962a2 ? 1 : 0));
            boolean zM16976f2 = C5371a.m16976f(this.f14495a);
            jSONObject.put("15006", zM16976f2 ? "1" : "0");
            if (TextUtils.isEmpty(strOptString2)) {
                C5036a.m15289a("real machine sig is empty");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (zM16976f2) {
                String strM15908a = m15908a(strOptString2, true);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C5036a.m15289a("cpp param 2 result : " + strM15908a);
                jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                jSONObject.put("15085", strM15908a);
                jSONObject.put("isj", "0");
                jSONObject.put("ise", "1");
                C5036a.m15291b("native cpp=" + strM15908a);
                return;
            }
            String strM15908a2 = m15908a(strOptString2, false);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            C5036a.m15289a("java param 2 result : " + strM15908a2);
            jSONObject.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis));
            jSONObject.put("15085", strM15908a2);
            jSONObject.put("isj", "1");
            jSONObject.put("ise", "0");
            return;
        }
        str3 = "";
        str2 = str3;
        jSONObject.put("15091", !TextUtils.isEmpty(strOptString2) ? "1" : "0");
        C5106b c5106b22 = new C5106b(this.f14495a);
        strM15764E = c5106b22.m15764E();
        if (TextUtils.isEmpty(strM15764E)) {
        }
        boolean zM15962a22 = C5125f.m15962a(this.f14495a, false);
        jSONObject.put("15082", str3 + "#" + strM15764E + "#" + (zM15962a22 ? 1 : 0));
        jSONObject.put("15083", str2);
        strM15766G = c5106b22.m15766G();
        if (TextUtils.isEmpty(strM15766G)) {
        }
        jSONObject.put("15112", str3 + "#" + strM15766G + "#" + (zM15962a22 ? 1 : 0));
        boolean zM16976f22 = C5371a.m16976f(this.f14495a);
        jSONObject.put("15006", zM16976f22 ? "1" : "0");
        if (TextUtils.isEmpty(strOptString2)) {
        }
    }

    /* renamed from: a */
    public final String m15908a(String str, boolean z11) {
        int iOptInt;
        int iOptInt2;
        String strOptString;
        String strOptString2;
        String strValueOf;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                    iOptInt = jSONObjectOptJSONObject.optInt("eid");
                    iOptInt2 = jSONObjectOptJSONObject.optInt("pattern");
                    strOptString = jSONObjectOptJSONObject.optString(MapController.ITEM_LAYER_TAG);
                    strOptString2 = jSONObjectOptJSONObject.optString("value");
                } catch (Throwable th2) {
                    C5125f.m15966b(th2);
                }
                if (iOptInt2 != 0) {
                    str2 = "";
                    if (iOptInt2 == 2 || iOptInt2 == 3) {
                        String[] strArrSplit = strOptString.split("\\|");
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        str2 = strArrSplit.length == 3 ? strArrSplit[2] : "";
                        if (iOptInt2 == 2) {
                            if (z11) {
                                strValueOf = (String) C5371a.m16960a(25, strOptString, strOptString2, (Object) null);
                            } else {
                                strValueOf = C5129j.m15988b(str3, str4, str2, strOptString2);
                            }
                        } else if (z11) {
                            strValueOf = (String) C5371a.m16960a(26, strOptString, strOptString2, (Object) null);
                        } else {
                            strValueOf = C5129j.m15984a(str3, str4, str2, strOptString2);
                        }
                    }
                    jSONObject.put(String.valueOf(iOptInt), str2);
                } else if (z11) {
                    strValueOf = (String) C5371a.m16960a(24, strOptString, strOptString2, (Object) null);
                } else {
                    strValueOf = String.valueOf(C5125f.m15967c(strOptString));
                }
                str2 = strValueOf;
                jSONObject.put(String.valueOf(iOptInt), str2);
            }
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
        return jSONObject.toString();
    }
}
