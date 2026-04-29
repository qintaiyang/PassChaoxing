package com.coralline.sea01;

import android.text.TextUtils;
import com.bangcle.everisk.core.OnRiskDeviceListener;
import com.bangcle.everisk.core.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25369y {

    /* renamed from: c */
    public static C25369y f96555c;

    /* renamed from: d */
    public static Map<Type, String> f96556d = new HashMap();

    /* renamed from: e */
    public static Map<String, Type> f96557e = new HashMap();

    /* renamed from: a */
    public OnRiskDeviceListener f96558a;

    /* renamed from: b */
    public int f96559b;

    /* renamed from: a */
    public static synchronized C25369y m103699a() {
        try {
            if (f96555c == null) {
                f96555c = new C25369y();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f96555c;
    }

    static {
        Map<Type, String> map = f96556d;
        Type type = Type.EMULATOR;
        map.put(type, "checkEmulatorStatus");
        Map<Type, String> map2 = f96556d;
        Type type2 = Type.MULTI_OPEN;
        map2.put(type2, "checkMultiOpenStatus");
        Map<Type, String> map3 = f96556d;
        Type type3 = Type.ROOT;
        map3.put(type3, "checkRootStatus");
        Map<Type, String> map4 = f96556d;
        Type type4 = Type.HTTPS;
        map4.put(type4, "checkHttpsStatus");
        Map<Type, String> map5 = f96556d;
        Type type5 = Type.HTTPPROXY;
        map5.put(type5, "checkHttpProxyStatus");
        Map<Type, String> map6 = f96556d;
        Type type6 = Type.CREDENTIAL;
        map6.put(type6, "checkCredentialStatus");
        Map<Type, String> map7 = f96556d;
        Type type7 = Type.RISKFRAME;
        map7.put(type7, "checkRiskFrameStatus");
        Map<Type, String> map8 = f96556d;
        Type type8 = Type.SYSCFG;
        map8.put(type8, "checkSysConfStatus");
        Map<Type, String> map9 = f96556d;
        Type type9 = Type.VPNPROXY;
        map9.put(type9, "checkVpnProxyStatus");
        Map<Type, String> map10 = f96556d;
        Type type10 = Type.VIRTUAL_ENV;
        map10.put(type10, "checkVirtualEnvStatus");
        Map<Type, String> map11 = f96556d;
        Type type11 = Type.EMULATOR_WIN11;
        map11.put(type11, "checkWindowsEmulatorStatus");
        Map<Type, String> map12 = f96556d;
        Type type12 = Type.SCREEN_SHARING;
        map12.put(type12, "checkScreenSharingStatus");
        Map<Type, String> map13 = f96556d;
        Type type13 = Type.AUTO_CLICK;
        map13.put(type13, "checkAutoClickStatus");
        Map<Type, String> map14 = f96556d;
        Type type14 = Type.ACCESSIBILITY;
        map14.put(type14, "checkAccessibilityStatus");
        Map<Type, String> map15 = f96556d;
        Type type15 = Type.ACCESSIBILITY_APPS;
        map15.put(type15, "checkAccessibilityAppsStatus");
        f96556d.put(Type.MAGISK_DELTA, "checkMagiskDeltaRiskStatus");
        f96556d.put(Type.CALL_STATUS, "checkCallStatus");
        Map<Type, String> map16 = f96556d;
        Type type16 = Type.MICROPHONE;
        map16.put(type16, "checkMicrophone");
        f96557e.put("emulator", type);
        f96557e.put("multi_open", type2);
        f96557e.put("new_root", type3);
        f96557e.put("https", type4);
        f96557e.put("httpproxy", type5);
        f96557e.put("credential", type6);
        f96557e.put("risk_frame", type7);
        f96557e.put("sys_conf", type8);
        f96557e.put("vpnproxy", type9);
        f96557e.put("virtual_env", type10);
        f96557e.put("emulator_win11", type11);
        f96557e.put("screen_sharing", type12);
        f96557e.put("auto_click", type13);
        f96557e.put("accessibility_service_enabled", type14);
        f96557e.put("accessibility_apps", type15);
        f96557e.put("microphone_usage", type16);
    }

    /* renamed from: a */
    public void m103701a(Object obj) {
        try {
        } catch (Exception unused) {
        }
    }

    public C25369y() {
        new JSONObject();
        this.f96559b = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        r9 = com.coralline.sea01.C25342p.m103589a().f96457g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r8 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r8.length() > 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        r9 = r8;
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        r9 = new org.json.JSONObject();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0083, code lost:
    
        return r8.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m103700a(JSONObject jSONObject, Type type) throws InterruptedException {
        JSONObject jSONObject2;
        C25291a.m103473a("on_demand getRiskInfo riskType：").append(type.name());
        int i11 = 0;
        while (true) {
            if (i11 >= 70) {
                break;
            }
            try {
                if (C25342p.m103589a().f96457g != null) {
                    String str = f96556d.get(type);
                    if (!TextUtils.isEmpty(str)) {
                        Class<?> cls = C25342p.m103589a().f96457g;
                        Object obj = new C25340o0(cls, cls).m103582a(str, jSONObject).f96447b;
                        type.name();
                        if (obj instanceof JSONObject) {
                            jSONObject2 = (JSONObject) obj;
                        } else if (obj instanceof String) {
                            return (String) obj;
                        }
                    }
                } else {
                    Thread.sleep(200L);
                    i11++;
                }
            } catch (Exception e11) {
                Exception e12 = e11;
                JSONObject jSONObject3 = null;
                e12.toString();
                jSONObject2 = jSONObject3;
                if (jSONObject2 == null) {
                }
            }
        }
    }
}
