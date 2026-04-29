package com.bangcle.everisk.core;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.coralline.sea01.C25296b0;
import com.coralline.sea01.C25300c0;
import com.coralline.sea01.C25304d0;
import com.coralline.sea01.C25308e0;
import com.coralline.sea01.C25316g0;
import com.coralline.sea01.C25319h0;
import com.coralline.sea01.C25322i0;
import com.coralline.sea01.C25342p;
import com.coralline.sea01.C25348r;
import com.coralline.sea01.C25354t;
import com.coralline.sea01.C25357u;
import com.coralline.sea01.C25363w;
import com.coralline.sea01.C25366x;
import com.coralline.sea01.C25369y;
import com.coralline.sea01.C25372z;
import et.C32902c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RiskStubAPI {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Keep
    public enum Param {
        CONTEXT,
        KEY,
        START_DELAY,
        INITAPPLIST
    }

    public static boolean addActivityToMonitor(Activity activity) {
        return false;
    }

    public static boolean addExtraUserData(JSONObject jSONObject) {
        C25308e0.m103503a(jSONObject);
        return true;
    }

    public static boolean addExtraUserID(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("user_id", str);
            C25308e0.m103505b(jSONObject);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String checkCallStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.CALL_STATUS);
    }

    public static JSONObject checkScreenSharingStatus() throws InterruptedException {
        try {
            String strM103700a = C25369y.m103699a().m103700a(null, Type.SCREEN_SHARING);
            if (!TextUtils.isEmpty(strM103700a)) {
                return new JSONObject(strM103700a);
            }
        } catch (JSONException unused) {
        }
        return new JSONObject();
    }

    public static boolean initBangcleEverisk(Context context, String str) {
        return C25348r.m103602a(context, str, null);
    }

    public static boolean initOfflineBangcleEverisk(Context context) {
        return C25348r.m103602a(context, C25354t.m103632a(context, "key"), null);
    }

    public static boolean regEnvInfo(double d11, OfflineType... offlineTypeArr) {
        return C25296b0.f96308e.m103481a(d11, offlineTypeArr);
    }

    public static boolean regRiskInfo() {
        return C25300c0.f96317h.m103486a(0.01d);
    }

    public static boolean registerOfflineService(OfflineCallBack offlineCallBack, OfflineType offlineType) {
        return C25372z.m103707b(offlineCallBack, offlineType, 0.01d);
    }

    public static boolean registerService(CallBack callBack, Type type) {
        return registerService(callBack, type, 0.01d);
    }

    public static boolean setLoginInfo(String str) {
        return false;
    }

    public static boolean addExtraLocation(JSONObject jSONObject) {
        C25308e0.f96347b = jSONObject;
        C25342p.m103589a().m103592a(jSONObject, 103);
        return true;
    }

    public static boolean addExtraUserData(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, str2);
            C25308e0.m103503a(jSONObject);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean addExtraUserID(JSONObject jSONObject) {
        C25342p.m103589a().m103592a(jSONObject, 101);
        return true;
    }

    public static boolean changeABCEncrypt(boolean z11) {
        if (C25348r.f96470g != null) {
            return false;
        }
        C25322i0.m103538a().f96396c = z11;
        return true;
    }

    public static boolean changeBankCommMode(boolean z11) {
        if (C25348r.f96470g != null) {
            return false;
        }
        C25322i0.m103538a().f96395b = z11;
        return true;
    }

    public static boolean changeEncryptToSm4() {
        if (C25348r.f96470g != null) {
            return false;
        }
        C25322i0.m103538a().f96394a = true;
        return true;
    }

    public static JSONObject checkCallStatus(String str) {
        JSONObject jSONObject;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject();
                jSONObject.put("custom_param", str);
            }
            return new JSONObject(checkCallStatus(jSONObject));
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static JSONObject checkScreenSharingStatus(JSONObject jSONObject) throws InterruptedException {
        try {
            String strM103700a = C25369y.m103699a().m103700a(jSONObject, Type.SCREEN_SHARING);
            if (!TextUtils.isEmpty(strM103700a)) {
                return new JSONObject(strM103700a);
            }
        } catch (JSONException unused) {
        }
        return new JSONObject();
    }

    public static JSONObject getEnvInfo() {
        return C25296b0.f96308e.m103479a();
    }

    public static String getEveriskSdkVersion() {
        C25348r c25348r = C25348r.f96470g;
        String str = "everisk";
        if (c25348r != null && c25348r.f96474c.f96354c) {
            str = "everisk_offline";
        }
        return str + " Android5.1.2.SP4.SJCX.2511070";
    }

    public static JSONObject getEveriskToken() {
        return C25300c0.f96317h.m103487b();
    }

    public static String getEveriskUdid() throws InterruptedException {
        C25357u c25357u;
        if (C25348r.f96470g == null) {
            throw new RuntimeException("call RiskStub.initBangcleEverisk(...) first before querying udid");
        }
        while (true) {
            try {
                c25357u = C25357u.f96512j;
                if (c25357u != null) {
                    break;
                }
                Thread.sleep(30L);
            } catch (Exception unused) {
                throw new RuntimeException("get udid errors");
            }
        }
        if (!c25357u.m103652a()) {
            C25357u.f96512j.f96513a.lock();
            C25357u.f96512j.f96514b.await();
            C25357u.f96512j.f96513a.unlock();
        }
        return C25357u.f96512j.f96516d;
    }

    public static String getNowEveriskUdid() {
        C25348r c25348r = C25348r.f96470g;
        if (c25348r == null) {
            throw new RuntimeException("call RiskStub.initBangcleEverisk(...) first before querying udid");
        }
        C25357u.m103650a(c25348r.f96472a, c25348r.f96474c.f96354c);
        C25357u c25357u = C25357u.f96512j;
        if (c25357u == null) {
            return null;
        }
        return c25357u.m103653b();
    }

    public static JSONObject getRiskInfo() {
        return C25300c0.f96317h.m103482a();
    }

    public static boolean initBangcleEverisk(Context context, String str, String str2, String str3) {
        boolean zM103602a = C25348r.m103602a(context, str, null);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str2);
            jSONObject.put("uuid", str3);
            addTokenAndUuid(jSONObject);
            return zM103602a;
        } catch (Exception unused) {
            Log.d("initBangcleEverisk", "Json process error");
            return zM103602a;
        }
    }

    public static boolean initOfflineBangcleEverisk(Context context, boolean z11) {
        HashMap map = new HashMap();
        map.put(Param.INITAPPLIST, Boolean.valueOf(z11));
        return C25348r.m103602a(context, C25354t.m103632a(context, "key"), map);
    }

    public static boolean regEveriskToken() {
        C25300c0.f96317h.m103488c();
        return true;
    }

    public static boolean registerOfflineService(OfflineCallBack offlineCallBack, OfflineType offlineType, double d11) {
        return C25372z.m103707b(offlineCallBack, offlineType, d11);
    }

    @Deprecated
    public static boolean registerService(CallBack callBack, Type type, double d11) {
        return C25372z.m103707b(callBack, type, d11);
    }

    public static boolean setClosePrivacyList(List<PrivacyPolic> list) {
        if (C25348r.f96470g != null || list == null) {
            return false;
        }
        C25322i0.m103538a().m103539a(list);
        return true;
    }

    public static boolean setDialogTitle(String str) {
        if (C25348r.f96470g != null || TextUtils.isEmpty(str)) {
            return false;
        }
        C25319h0.m103519b().f96365a = str;
        return true;
    }

    public static boolean addEveriskUrl(String str, int i11) {
        C25304d0.m103494a(str, i11);
        return true;
    }

    public static boolean addExtraUserData(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("phone_num", str);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("id_card", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("customer_id", str3);
            }
            if (jSONObject.length() == 0) {
                return false;
            }
            C25308e0.m103503a(jSONObject);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean addPluginUrl(String str, int i11) {
        C25304d0.m103496b(str, i11);
        return true;
    }

    public static boolean addTokenAndUuid(JSONObject jSONObject) {
        C25342p.m103589a().m103592a(jSONObject, 508);
        return true;
    }

    public static boolean addUserScenario(JSONObject jSONObject) {
        C25342p.m103589a().m103592a(jSONObject, 510);
        return true;
    }

    public static String checkAccessibilityAppsStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.ACCESSIBILITY_APPS);
    }

    public static String checkAccessibilityStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.ACCESSIBILITY);
    }

    public static String checkAutoClickStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.AUTO_CLICK);
    }

    public static String checkCredentialStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.CREDENTIAL);
    }

    public static String checkEmulatorStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.EMULATOR);
    }

    public static String checkHttpProxyStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.HTTPPROXY);
    }

    public static String checkHttpsStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.HTTPS);
    }

    public static String checkMagiskDeltaRiskStatus() {
        return C25369y.m103699a().m103700a(new JSONObject(), Type.MAGISK_DELTA);
    }

    public static String checkMicrophone(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.MICROPHONE);
    }

    public static String checkMultiOpenStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.MULTI_OPEN);
    }

    public static String checkRiskFrameStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.RISKFRAME);
    }

    public static String checkRootStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.ROOT);
    }

    public static String checkSysConfStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.SYSCFG);
    }

    public static String checkVirtualEnvStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.VIRTUAL_ENV);
    }

    public static String checkVpnProxyStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.VPNPROXY);
    }

    public static String checkWindowsEmulatorStatus(JSONObject jSONObject) {
        return C25369y.m103699a().m103700a(jSONObject, Type.EMULATOR_WIN11);
    }

    public static JSONObject checkerInitialStatus() {
        return C25363w.m103662a().f96531a;
    }

    public static boolean initBangcleEverisk(Context context, String str, boolean z11) {
        HashMap map = new HashMap();
        map.put(Param.INITAPPLIST, Boolean.valueOf(z11));
        return C25348r.m103602a(context, str, map);
    }

    public static void initBangclePermission(Activity activity, String[] strArr) {
        C25316g0.m103518a(activity, strArr);
    }

    public static void initBangcleUsageStatsAlways(Activity activity, Boolean bool) {
        C25316g0.m103517a(activity, bool);
    }

    public static boolean initOfflineBangcleEverisk(Map<Param, Object> map) {
        if (map != null) {
            map.put(Param.KEY, C25354t.m103632a((Context) map.get(Param.CONTEXT), "key"));
        }
        return C25348r.m103602a(null, null, map);
    }

    public static boolean isIncludeInWhiteList() {
        return C25319h0.m103519b().m103520a();
    }

    public static boolean isRiskDevice() {
        C25342p.m103589a().m103592a((Object) null, 509);
        if (C25369y.m103699a().f96559b == 1) {
            return true;
        }
        return false;
    }

    public static boolean regEnvInfo(OfflineType... offlineTypeArr) {
        return C25296b0.f96308e.m103481a(0.01d, offlineTypeArr);
    }

    public static boolean regRiskInfo(double d11) {
        return C25300c0.f96317h.m103486a(d11);
    }

    public static String sendDownloadMessage(String str, String str2) {
        return C25366x.m103665a().m103666a("download", str, str2);
    }

    public static String sendUploadMessage(String str, String str2) {
        return C25366x.m103665a().m103666a(C32902c.c.f126783a, str, str2);
    }

    public static boolean setEveriskBusinessURL(String[] strArr) {
        C25304d0.m103495a(strArr);
        return true;
    }

    public static boolean setEveriskPluginURL(String[] strArr) {
        C25304d0.m103497b(strArr);
        return true;
    }

    public static boolean setHijack(Boolean bool) {
        C25342p.m103589a().m103592a(bool, 503);
        return true;
    }

    public static void setOnRiskDeviceListener(OnRiskDeviceListener onRiskDeviceListener) {
        C25369y.m103699a().f96558a = onRiskDeviceListener;
    }

    public static boolean setScreenShare(Boolean bool) {
        C25342p.m103589a().m103592a(bool, 502);
        return true;
    }

    public static void setStandardForNormalDevice(boolean z11) {
        C25322i0.m103538a().f96397d = z11;
    }

    public static boolean initBangcleEverisk(Map<Param, Object> map) {
        return C25348r.m103602a(null, null, map);
    }
}
