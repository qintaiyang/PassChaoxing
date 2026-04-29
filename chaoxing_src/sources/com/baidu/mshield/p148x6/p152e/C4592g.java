package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.EngineImpl;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p150c.C4582a;
import com.baidu.mshield.p148x6.p150c.C4583b;
import com.baidu.mshield.p148x6.p153f.C4599f;
import com.baidu.xclient.gdid.C4845a;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4592g {

    /* renamed from: a */
    public Context f12776a;

    /* renamed from: a */
    public JSONObject m12636a() {
        try {
            return m12638b();
        } catch (Throwable th) {
            m12637a(th);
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
    public final JSONObject m12638b() {
        Throwable th;
        String strOptString;
        String str;
        String str2;
        String str3;
        String strM12683b;
        String strOptString2 = "";
        try {
            JSONObject jSONObjectM13682a = C4845a.m13682a();
            C4510a.m12008a("praseJsonData jsonObject=" + jSONObjectM13682a);
            if (jSONObjectM13682a != null) {
                C4580b c4580b = new C4580b(this.f12776a);
                jSONObjectM13682a.put("15004", C4599f.m12672a());
                jSONObjectM13682a.put("15101", EngineImpl.getInstance(this.f12776a).getPropertyByType("cuid"));
                jSONObjectM13682a.put("15110", EngineImpl.getInstance(this.f12776a).getPropertyByType("aid"));
                jSONObjectM13682a.put("15018", EngineImpl.getInstance(this.f12776a).getPropertyByType(EngineImpl.KEY_OAID));
                String propertyByType = EngineImpl.getInstance(this.f12776a).getPropertyByType("sl");
                jSONObjectM13682a.put("07001", propertyByType);
                jSONObjectM13682a.put("02037", C4599f.m12679a(this.f12776a) ? "1" : "0");
                jSONObjectM13682a.put("17001", C4583b.m12605a());
                jSONObjectM13682a.put("06005", m12635a(this.f12776a));
                C4510a.m12010b("07001 sensor list=" + propertyByType);
                try {
                    jSONObjectM13682a.put("15100", C4599f.m12694g(this.f12776a));
                    boolean zM12618a = C4586a.m12618a(this.f12776a, C4580b.f12746n);
                    jSONObjectM13682a.put("15090", zM12618a && C4586a.m12619a(this.f12776a, C4580b.f12746n, "2", true) ? "1" : "0");
                    jSONObjectM13682a.put("15093", zM12618a ? "1" : "0");
                    jSONObjectM13682a.put("15099", c4580b.m12481C() ? "0" : "1");
                } catch (Throwable th2) {
                    C4599f.m12685b(th2);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("3", EngineImpl.getInstance(this.f12776a).getPropertyByType("p"));
                jSONObject.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, EngineImpl.getInstance(this.f12776a).getPropertyByType("s"));
                EngineImpl.getInstance(this.f12776a).getSecApi().mo12282a(this.f12776a, jSONObject);
                jSONObjectM13682a.put("1011105", jSONObject);
                try {
                    strM12683b = C4599f.m12683b(this.f12776a);
                } catch (Throwable th3) {
                    th = th3;
                    strOptString = "";
                    str = strOptString;
                }
                if (TextUtils.isEmpty(strM12683b)) {
                    str3 = "";
                    str2 = str3;
                    jSONObjectM13682a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                    jSONObjectM13682a.put("15082", str3 + "#" + c4580b.m12483E());
                    jSONObjectM13682a.put("15083", str2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                    }
                    if (C4586a.m12618a(this.f12776a, C4580b.f12747o)) {
                    }
                    jSONObjectM13682a.put("15086", C4599f.m12691e() + "#" + C4599f.m12689d());
                } else {
                    JSONObject jSONObject2 = new JSONObject(strM12683b);
                    String strOptString3 = jSONObject2.optString("1");
                    if (TextUtils.isEmpty(strOptString3)) {
                        str = "";
                    } else {
                        str = new String(AbstractC4504c.m11987b(Base64.decode(strOptString3.getBytes(), 0)), "utf-8");
                        C4510a.m12008a("getJsonDataPart18 ungzDrf : " + str);
                    }
                    try {
                        strOptString = jSONObject2.optString("3");
                        try {
                            strOptString2 = jSONObject2.optString("2");
                        } catch (Throwable th4) {
                            th = th4;
                            C4599f.m12685b(th);
                            try {
                                jSONObjectM13682a.put("15094", C4599f.m12676a(th));
                            } catch (Throwable th5) {
                                C4599f.m12685b(th5);
                            }
                            str2 = strOptString;
                            str3 = strOptString2;
                            strOptString2 = str;
                            jSONObjectM13682a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                            jSONObjectM13682a.put("15082", str3 + "#" + c4580b.m12483E());
                            jSONObjectM13682a.put("15083", str2);
                            if (!TextUtils.isEmpty(strOptString2)) {
                            }
                            if (C4586a.m12618a(this.f12776a, C4580b.f12747o)) {
                            }
                            jSONObjectM13682a.put("15086", C4599f.m12691e() + "#" + C4599f.m12689d());
                            return jSONObjectM13682a;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        strOptString = "";
                    }
                    str2 = strOptString;
                    str3 = strOptString2;
                    strOptString2 = str;
                    jSONObjectM13682a.put("15091", TextUtils.isEmpty(strOptString2) ? "0" : "1");
                    jSONObjectM13682a.put("15082", str3 + "#" + c4580b.m12483E());
                    jSONObjectM13682a.put("15083", str2);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        C4510a.m12008a("real machine sig is not empty");
                        C4510a.m12008a("getEmulatorResultPolicy datas===" + strOptString2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<String> listM12587a = C4582a.m12587a(strOptString2);
                        jSONObjectM13682a.put("d0005", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        JSONArray jSONArray = new JSONArray();
                        if (listM12587a != null && listM12587a.size() > 0) {
                            Iterator<String> it = listM12587a.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next());
                            }
                            C4510a.m12008a("getEmulatorResult 15084===" + jSONArray);
                        }
                        jSONObjectM13682a.put("15084", jSONArray);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        JSONObject jSONObjectM12592b = C4582a.m12592b(strOptString2);
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        C4510a.m12008a("cpp param 2 result : " + jSONObjectM12592b);
                        jSONObjectM13682a.put("d0006", String.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2));
                        jSONObjectM13682a.put("15085", jSONObjectM12592b.toString());
                    }
                    if (C4586a.m12618a(this.f12776a, C4580b.f12747o)) {
                        String strM12688c = C4599f.m12688c(this.f12776a);
                        if (!TextUtils.isEmpty(strM12688c)) {
                            C4510a.m12008a("getEmulatorResultPolicy===" + strM12688c);
                            List<String> listM12587a2 = C4582a.m12587a(strM12688c);
                            JSONArray jSONArray2 = new JSONArray();
                            if (listM12587a2 != null && listM12587a2.size() > 0) {
                                Iterator<String> it2 = listM12587a2.iterator();
                                while (it2.hasNext()) {
                                    jSONArray2.put(it2.next());
                                }
                                C4510a.m12008a("getEmulatorResult 14001===" + jSONArray2);
                            }
                            jSONObjectM13682a.put("14001", jSONArray2);
                        }
                    }
                    jSONObjectM13682a.put("15086", C4599f.m12691e() + "#" + C4599f.m12689d());
                }
            }
            return jSONObjectM13682a;
        } catch (Throwable th7) {
            m12637a(th7);
            return null;
        }
    }

    public C4592g(Context context, int i9) {
        this.f12776a = context;
    }

    /* renamed from: a */
    public final void m12637a(Throwable th) {
        C4599f.m12685b(th);
    }

    /* renamed from: a */
    public static String m12635a(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return null;
            }
            String stringExtra = intentRegisterReceiver.getStringExtra("technology");
            return TextUtils.isEmpty(stringExtra) ? "unknown" : stringExtra;
        } catch (Exception e10) {
            C4599f.m12685b(e10);
            return null;
        }
    }
}
