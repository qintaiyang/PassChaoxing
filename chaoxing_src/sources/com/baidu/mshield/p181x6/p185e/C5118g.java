package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.EngineImpl;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p183c.C5108a;
import com.baidu.mshield.p181x6.p183c.C5109b;
import com.baidu.mshield.p181x6.p186f.C5125f;
import com.baidu.xclient.gdid.C5371a;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5118g {

    /* renamed from: a */
    public Context f14503a;

    /* renamed from: a */
    public JSONObject m15917a() {
        try {
            return m15919b();
        } catch (Throwable th2) {
            m15918a(th2);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02a9 A[Catch: all -> 0x024b, TryCatch #4 {all -> 0x024b, blocks: (B:3:0x000c, B:5:0x0027, B:7:0x0031, B:9:0x003b, B:11:0x004e, B:13:0x0061, B:15:0x0087, B:20:0x0098, B:22:0x009e, B:24:0x00a8, B:50:0x0114, B:52:0x012c, B:79:0x01c6, B:82:0x01cd, B:84:0x01f8, B:86:0x0223, B:88:0x0231, B:90:0x0237, B:91:0x023b, B:93:0x0241, B:96:0x024e, B:97:0x0263, B:99:0x028e, B:101:0x0298, B:102:0x029f, B:104:0x02a9, B:106:0x02b5, B:108:0x02d5, B:110:0x02db, B:111:0x02df, B:113:0x02e5, B:114:0x02ef, B:115:0x0304, B:116:0x030a, B:71:0x01b0, B:76:0x01bf, B:49:0x0111, B:26:0x00ca, B:35:0x00f2, B:40:0x00fd, B:42:0x0103, B:46:0x010c, B:73:0x01b6), top: B:128:0x000c, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f8 A[Catch: all -> 0x024b, TRY_LEAVE, TryCatch #4 {all -> 0x024b, blocks: (B:3:0x000c, B:5:0x0027, B:7:0x0031, B:9:0x003b, B:11:0x004e, B:13:0x0061, B:15:0x0087, B:20:0x0098, B:22:0x009e, B:24:0x00a8, B:50:0x0114, B:52:0x012c, B:79:0x01c6, B:82:0x01cd, B:84:0x01f8, B:86:0x0223, B:88:0x0231, B:90:0x0237, B:91:0x023b, B:93:0x0241, B:96:0x024e, B:97:0x0263, B:99:0x028e, B:101:0x0298, B:102:0x029f, B:104:0x02a9, B:106:0x02b5, B:108:0x02d5, B:110:0x02db, B:111:0x02df, B:113:0x02e5, B:114:0x02ef, B:115:0x0304, B:116:0x030a, B:71:0x01b0, B:76:0x01bf, B:49:0x0111, B:26:0x00ca, B:35:0x00f2, B:40:0x00fd, B:42:0x0103, B:46:0x010c, B:73:0x01b6), top: B:128:0x000c, inners: #0, #5 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject m15919b() {
        Throwable th2;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strM15964b;
        String strOptString2 = "";
        try {
            JSONObject jSONObjectM16963a = C5371a.m16963a();
            C5036a.m15289a("praseJsonData jsonObject=" + jSONObjectM16963a);
            if (jSONObjectM16963a != null) {
                C5106b c5106b = new C5106b(this.f14503a);
                jSONObjectM16963a.put("15004", C5125f.m15953a());
                jSONObjectM16963a.put("15101", EngineImpl.getInstance(this.f14503a).getPropertyByType("cuid"));
                jSONObjectM16963a.put("15110", EngineImpl.getInstance(this.f14503a).getPropertyByType("aid"));
                jSONObjectM16963a.put("15018", EngineImpl.getInstance(this.f14503a).getPropertyByType(EngineImpl.KEY_OAID));
                String propertyByType = EngineImpl.getInstance(this.f14503a).getPropertyByType("sl");
                jSONObjectM16963a.put("07001", propertyByType);
                jSONObjectM16963a.put("02037", C5125f.m15960a(this.f14503a) ? "1" : "0");
                jSONObjectM16963a.put("17001", C5109b.m15886a());
                jSONObjectM16963a.put("06005", m15916a(this.f14503a));
                C5036a.m15291b("07001 sensor list=" + propertyByType);
                try {
                    jSONObjectM16963a.put("15100", C5125f.m15975g(this.f14503a));
                    boolean zM15899a = C5112a.m15899a(this.f14503a, C5106b.f14473n);
                    jSONObjectM16963a.put("15090", zM15899a && C5112a.m15900a(this.f14503a, C5106b.f14473n, "2", true) ? "1" : "0");
                    jSONObjectM16963a.put("15093", zM15899a ? "1" : "0");
                    jSONObjectM16963a.put("15099", c5106b.m15762C() ? "0" : "1");
                } catch (Throwable th3) {
                    C5125f.m15966b(th3);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("3", EngineImpl.getInstance(this.f14503a).getPropertyByType("p"));
                jSONObject.put("4", EngineImpl.getInstance(this.f14503a).getPropertyByType("s"));
                EngineImpl.getInstance(this.f14503a).getSecApi().mo15563a(this.f14503a, jSONObject);
                jSONObjectM16963a.put("1011105", jSONObject);
                try {
                    strM15964b = C5125f.m15964b(this.f14503a);
                } catch (Throwable th4) {
                    th2 = th4;
                    strOptString = "";
                    str = strOptString;
                }
                if (TextUtils.isEmpty(strM15964b)) {
                    str3 = "";
                    str2 = str3;
                    jSONObjectM16963a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                    jSONObjectM16963a.put("15082", str3 + "#" + c5106b.m15764E());
                    jSONObjectM16963a.put("15083", str2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                    }
                    if (C5112a.m15899a(this.f14503a, C5106b.f14474o)) {
                    }
                    jSONObjectM16963a.put("15086", C5125f.m15972e() + "#" + C5125f.m15970d());
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM15964b);
                    String strOptString3 = jSONObject2.optString("1");
                    if (TextUtils.isEmpty(strOptString3)) {
                        str = "";
                    } else {
                        str = new String(AbstractC5030c.m15268b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                        C5036a.m15289a("getJsonDataPart18 ungzDrf : " + str);
                    }
                    try {
                        strOptString = jSONObject2.optString("3");
                        try {
                            strOptString2 = jSONObject2.optString("2");
                        } catch (Throwable th5) {
                            th2 = th5;
                            C5125f.m15966b(th2);
                            try {
                                jSONObjectM16963a.put("15094", C5125f.m15957a(th2));
                            } catch (Throwable th6) {
                                C5125f.m15966b(th6);
                            }
                            str2 = strOptString;
                            str3 = strOptString2;
                            strOptString2 = str;
                            jSONObjectM16963a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                            jSONObjectM16963a.put("15082", str3 + "#" + c5106b.m15764E());
                            jSONObjectM16963a.put("15083", str2);
                            if (!TextUtils.isEmpty(strOptString2)) {
                            }
                            if (C5112a.m15899a(this.f14503a, C5106b.f14474o)) {
                            }
                            jSONObjectM16963a.put("15086", C5125f.m15972e() + "#" + C5125f.m15970d());
                            return jSONObjectM16963a;
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        strOptString = "";
                    }
                    str2 = strOptString;
                    str3 = strOptString2;
                    strOptString2 = str;
                    jSONObjectM16963a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                    jSONObjectM16963a.put("15082", str3 + "#" + c5106b.m15764E());
                    jSONObjectM16963a.put("15083", str2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        C5036a.m15289a("real machine sig is not empty");
                        C5036a.m15289a("getEmulatorResultPolicy datas===" + strOptString2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<String> listM15868a = C5108a.m15868a(strOptString2);
                        jSONObjectM16963a.put("d0005", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        JSONArray jSONArray = new JSONArray();
                        if (listM15868a != null && listM15868a.size() > 0) {
                            Iterator<String> it = listM15868a.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next());
                            }
                            C5036a.m15289a("getEmulatorResult 15084===" + jSONArray);
                        }
                        jSONObjectM16963a.put("15084", jSONArray);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        JSONObject jSONObjectM15873b = C5108a.m15873b(strOptString2);
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        C5036a.m15289a("cpp param 2 result : " + jSONObjectM15873b);
                        jSONObjectM16963a.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                        jSONObjectM16963a.put("15085", jSONObjectM15873b.toString());
                    }
                    if (C5112a.m15899a(this.f14503a, C5106b.f14474o)) {
                        String strM15969c = C5125f.m15969c(this.f14503a);
                        if (!TextUtils.isEmpty(strM15969c)) {
                            C5036a.m15289a("getEmulatorResultPolicy===" + strM15969c);
                            List<String> listM15868a2 = C5108a.m15868a(strM15969c);
                            JSONArray jSONArray2 = new JSONArray();
                            if (listM15868a2 != null && listM15868a2.size() > 0) {
                                Iterator<String> it2 = listM15868a2.iterator();
                                while (it2.hasNext()) {
                                    jSONArray2.put(it2.next());
                                }
                                C5036a.m15289a("getEmulatorResult 14001===" + jSONArray2);
                            }
                            jSONObjectM16963a.put("14001", jSONArray2);
                        }
                    }
                    jSONObjectM16963a.put("15086", C5125f.m15972e() + "#" + C5125f.m15970d());
                }
            }
            return jSONObjectM16963a;
        } catch (Throwable th8) {
            m15918a(th8);
            return null;
        }
    }

    public C5118g(Context context, int i11) {
        this.f14503a = context;
    }

    /* renamed from: a */
    public final void m15918a(Throwable th2) {
        C5125f.m15966b(th2);
    }

    /* renamed from: a */
    public static String m15916a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            String stringExtra = intentRegisterReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? "unknown" : stringExtra;
        } catch (Exception e11) {
            C5125f.m15966b(e11);
            return null;
        }
    }
}
