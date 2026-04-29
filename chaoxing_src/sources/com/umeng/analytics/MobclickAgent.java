package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30756az;
import com.umeng.analytics.pro.C30758ba;
import com.umeng.analytics.pro.C30759bb;
import com.umeng.analytics.pro.C30842l;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.statistics.common.MLog;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MobclickAgent {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1);


        /* renamed from: a */
        private int f117642a;

        public int toValue() {
            return this.f117642a;
        }

        EScenarioType(int i11) {
            this.f117642a = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PageMode {
        AUTO,
        MANUAL,
        LEGACY_AUTO,
        LEGACY_MANUAL
    }

    public static void disable() {
        AnalyticsConfig.enable = false;
    }

    public static void onEvent(Context context, String str) {
        try {
            C30759bb c30759bb = new C30759bb();
            c30759bb.m125230a(C30759bb.a.ID).m125231a(str);
            C30756az.m125205a(context, 101, C30758ba.m125216a(), c30759bb);
        } catch (Throwable unused) {
        }
        C30724b.m125003a().m125018a(context, str, (String) null, -1L, 1);
    }

    public static void onProfileSignIn(String str) {
        onProfileSignIn("_adhoc", str);
    }

    public static void reportError(Context context, String str) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", String.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(cls, str, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void onEventObject(Context context, String str, Map<String, Object> map) {
        HashMap map2;
        try {
            C30759bb c30759bb = new C30759bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c30759bb.m125230a(C30759bb.a.OBJECT_MAP).m125231a(str).m125235b(map2);
            C30756az.m125205a(context, 101, C30758ba.m125216a(), c30759bb);
        } catch (Throwable unused) {
        }
        if (map == null) {
            UMLog.m125946aq(C30842l.f118521a, 0, "\\|");
        } else {
            C30724b.m125003a().m125021a(context, str, map, -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i11) {
        HashMap map2;
        try {
            C30759bb c30759bb = new C30759bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c30759bb.m125230a(C30759bb.a.STRING_MAP).m125231a(str).m125232a(map2).m125233a(true);
            C30756az.m125205a(context, 101, C30758ba.m125216a(), c30759bb);
        } catch (Throwable unused) {
        }
        HashMap map3 = map == null ? new HashMap() : new HashMap(map);
        map3.put("__ct__", Integer.valueOf(i11));
        C30724b.m125003a().m125021a(context, str, map3, -1L);
    }

    public static void onProfileSignIn(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            UMLog.m125946aq(C30842l.f118558t, 0, "\\|");
            return;
        }
        if (str2.length() > 64) {
            UMLog.m125946aq(C30842l.f118559u, 0, "\\|");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C30724b.m125003a().m125029a("_adhoc", str2);
        } else if (str.length() > 32) {
            UMLog.m125946aq(C30842l.f118560v, 0, "\\|");
        } else {
            C30724b.m125003a().m125029a(str, str2);
        }
    }

    public static void onResume(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118552n, 0, "\\|");
        } else {
            C30724b.m125003a().m125034b(context);
        }
    }

    public static void setPageCollectionMode(PageMode pageMode) {
        UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION = pageMode;
    }

    public static void setSessionContinueMillis(long j11) {
        if (j11 <= 30000) {
            j11 = 30000;
        }
        C30724b.m125003a().m125012a(j11);
    }

    public static void userProfileEMail(String str) {
        if (str == null) {
            MLog.m126142e("userProfileEMail: email value is null, please check!");
        } else {
            C30724b.m125003a().m125045d(str);
        }
    }

    public static void userProfileMobile(String str) {
        if (str == null) {
            MLog.m126142e("userProfileMobile: mobile value is null, please check!");
        } else {
            C30724b.m125003a().m125041c(str);
        }
    }

    public static void clearPreProperties(Context context) {
        getAgent().m125053g(context);
    }

    private static void disableExceptionCatch() {
        C30724b.m125003a().m125032a(false);
        AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW = true;
    }

    public static C30724b getAgent() {
        return C30724b.m125003a();
    }

    public static JSONObject getPreProperties(Context context) {
        return getAgent().m125054h(context);
    }

    private static void init(Context context) {
        C30724b.m125003a().m125013a(context);
    }

    private static void onGKVEvent(Context context, String str, HashMap<String, Object> map) {
        C30724b.m125003a().m125019a(context, str, map);
    }

    public static void onKillProcess(Context context) {
        C30724b.m125003a().m125043d(context);
    }

    public static void onPageEnd(String str) {
        if (!TextUtils.isEmpty(str)) {
            C30724b.m125003a().m125037b(str);
        } else {
            UMLog.m125946aq(C30842l.f118498D, 0, "\\|");
        }
    }

    public static void onPageStart(String str) {
        if (!TextUtils.isEmpty(str)) {
            C30724b.m125003a().m125027a(str);
        } else {
            UMLog.m125946aq(C30842l.f118497C, 0, "\\|");
        }
    }

    public static void onPause(Context context) {
        C30724b.m125003a().m125039c(context);
    }

    public static void onProfileSignOff() {
        C30724b.m125003a().m125057j();
    }

    public static void registerPreProperties(Context context, JSONObject jSONObject) {
        getAgent().m125024a(context, jSONObject);
    }

    public static void setCatchUncaughtExceptions(boolean z11) {
        C30724b.m125003a().m125032a(z11);
    }

    public static void setFirstLaunchEvent(Context context, List<String> list) {
        getAgent().m125023a(context, list);
    }

    private static void setGameScenarioType(Context context) {
        C30724b.m125003a().m125015a(context, EScenarioType.E_UM_GAME);
    }

    public static void setLocation(double d11, double d12) {
        C30724b.m125003a().m125011a(d11, d12);
    }

    public static void setOpenGLContext(GL10 gl10) {
        C30724b.m125003a().m125031a(gl10);
    }

    public static void setSecret(Context context, String str) {
        C30724b.m125003a().m125040c(context, str);
    }

    private static void setSysListener(ISysListener iSysListener) {
        C30724b.m125003a().m125025a(iSysListener);
    }

    public static void unregisterPreProperty(Context context, String str) {
        getAgent().m125051f(context, str);
    }

    public static void userProfile(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            MLog.m126142e("userProfile: key is null or empty, please check!");
            return;
        }
        if (str.startsWith("_")) {
            MLog.m126142e("userProfile: The user-defined key cannot start with an underscore, please check!");
            return;
        }
        if (Character.isDigit(str.charAt(0))) {
            MLog.m126142e("userProfile: The user-defined key cannot start with an number, please check!");
            return;
        }
        for (char c11 : str.toCharArray()) {
            if ((c11 < 'a' || c11 > 'z') && ((c11 < 'A' || c11 > 'Z') && !Character.isDigit(c11) && c11 != '_')) {
                MLog.m126142e("userProfile: The user-defined key contains invalid characters, please check!");
                return;
            }
        }
        if (obj == null) {
            MLog.m126142e("userProfile: value is null, please check!");
        } else {
            C30724b.m125003a().m125028a(str, obj);
        }
    }

    public static void reportError(Context context, Throwable th2) {
        try {
            Class<?> cls = Class.forName("com.umeng.umcrash.UMCrash");
            Method declaredMethod = cls.getDeclaredMethod("generateCustomLog", Throwable.class, String.class);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(cls, th2, "DEFAULT");
            }
        } catch (Throwable unused) {
        }
    }

    public static void onEvent(Context context, String str, String str2) {
        try {
            C30759bb c30759bb = new C30759bb();
            c30759bb.m125230a(C30759bb.a.LABEL).m125231a(str).m125234b(str2);
            C30756az.m125205a(context, 101, C30758ba.m125216a(), c30759bb);
        } catch (Throwable unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            UMLog.m125946aq(C30842l.f118549k, 0, "\\|");
        } else {
            C30724b.m125003a().m125018a(context, str, str2, -1L, 1);
        }
    }

    public static void onEvent(Context context, String str, Map<String, String> map) {
        HashMap map2;
        try {
            C30759bb c30759bb = new C30759bb();
            if (map != null) {
                map2 = new HashMap();
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            } else {
                map2 = null;
            }
            c30759bb.m125230a(C30759bb.a.STRING_MAP).m125231a(str).m125232a(map2);
            C30756az.m125205a(context, 101, C30758ba.m125216a(), c30759bb);
        } catch (Throwable unused) {
        }
        if (map == null) {
            UMLog.m125946aq(C30842l.f118521a, 0, "\\|");
        } else {
            C30724b.m125003a().m125021a(context, str, new HashMap(map), -1L);
        }
    }

    @Deprecated
    public static void enableEncrypt(boolean z11) {
    }

    @Deprecated
    public static void setCheckDevice(boolean z11) {
    }

    @Deprecated
    public static void setDebugMode(boolean z11) {
    }

    @Deprecated
    public static void setLatencyWindow(long j11) {
    }

    @Deprecated
    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
    }
}
