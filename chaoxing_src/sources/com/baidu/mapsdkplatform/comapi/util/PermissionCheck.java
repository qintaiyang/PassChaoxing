package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.umeng.analytics.pro.C30777bt;
import java.util.Hashtable;
import org.json.JSONException;
import org.json.JSONObject;
import p056c2.C3087b;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PermissionCheck {

    /* renamed from: a */
    private static final String f14184a = "PermissionCheck";

    /* renamed from: b */
    private static Context f14185b = null;

    /* renamed from: c */
    private static String f14186c = null;

    /* renamed from: d */
    private static Hashtable<String, String> f14187d = null;

    /* renamed from: e */
    private static LBSAuthManager f14188e = null;

    /* renamed from: f */
    private static LBSAuthManagerListener f14189f = null;

    /* renamed from: g */
    private static InterfaceC5015d f14190g = null;

    /* renamed from: h */
    private static int f14191h = 601;

    /* renamed from: i */
    private static boolean f14192i = false;

    /* renamed from: j */
    public static int f14193j = 200;

    /* renamed from: k */
    public static int f14194k = 202;

    /* renamed from: l */
    public static int f14195l = 252;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$b */
    public static class C5013b implements LBSAuthManagerListener {
        private C5013b() {
        }

        @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
        public void onAuthResult(int i11, String str) {
            if (str == null) {
                Log.e(PermissionCheck.f14184a, "The result is null");
                int iPermissionCheck = PermissionCheck.permissionCheck();
                Log.d(PermissionCheck.f14184a, "onAuthResult try permissionCheck result is: " + iPermissionCheck);
                return;
            }
            C5014c c5014c = new C5014c();
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("status")) {
                    c5014c.f14196a = jSONObject.optInt("status");
                }
                if (jSONObject.has("appid")) {
                    c5014c.f14198c = jSONObject.optString("appid");
                }
                if (jSONObject.has("uid")) {
                    c5014c.f14197b = jSONObject.optString("uid");
                }
                if (jSONObject.has("message")) {
                    c5014c.f14199d = jSONObject.optString("message");
                }
                if (jSONObject.has("token")) {
                    c5014c.f14200e = jSONObject.optString("token");
                }
                if (jSONObject.has("ak_permission")) {
                    c5014c.f14201f = jSONObject.optInt("ak_permission");
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            int unused = PermissionCheck.f14191h = c5014c.f14196a;
            if (PermissionCheck.f14190g == null || !PermissionCheck.f14192i) {
                return;
            }
            PermissionCheck.f14190g.mo14786a(c5014c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$d */
    public interface InterfaceC5015d {
        /* renamed from: a */
        void mo14786a(C5014c c5014c);
    }

    public static void destory() {
        f14190g = null;
        f14185b = null;
        f14189f = null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.PermissionCheck$c */
    public static class C5014c {

        /* renamed from: a */
        public int f14196a = 0;

        /* renamed from: b */
        public String f14197b = "-1";

        /* renamed from: c */
        public String f14198c = "-1";

        /* renamed from: d */
        public String f14199d = "";

        /* renamed from: e */
        public String f14200e;

        /* renamed from: f */
        public int f14201f;

        public String toString() {
            return String.format("=============================================\n----------------- 鉴权错误信息 ------------\nsha1;package:%s\nkey:%s\nerrorcode: %d uid: %s appid %s msg: %s\n请仔细核查 SHA1、package与key申请信息是否对应，key是否删除，平台是否匹配\n=============================================\n", C5016a.m15166a(PermissionCheck.f14185b), PermissionCheck.f14186c, Integer.valueOf(this.f14196a), this.f14197b, this.f14198c, this.f14199d);
        }
    }

    public static int getPermissionResult() {
        return f14191h;
    }

    public static void init(Context context) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        String string;
        f14185b = context;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(f14185b.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null && TextUtils.isEmpty(f14186c)) {
            f14186c = applicationInfo.metaData.getString("com.baidu.lbsapi.API_KEY");
        }
        if (f14187d == null) {
            f14187d = new Hashtable<>();
        }
        if (f14188e == null) {
            f14188e = LBSAuthManager.getInstance(f14185b);
        }
        if (f14189f == null) {
            f14189f = new C5013b();
        }
        try {
            string = context.getPackageManager().getPackageInfo(f14185b.getPackageName(), 0).applicationInfo.loadLabel(f14185b.getPackageManager()).toString();
        } catch (Exception e12) {
            e12.printStackTrace();
            string = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(C5021f.m15229r());
            f14187d.put("mb", jSONObject.optString("mb"));
            f14187d.put("os", jSONObject.optString("os"));
            f14187d.put(C37307a.f137772q, jSONObject.optString(C37307a.f137772q));
            f14187d.put("imt", "1");
            f14187d.put(C3087b.f3580k, jSONObject.optString(C3087b.f3580k));
            f14187d.put(C30777bt.f118049w, jSONObject.optString(C30777bt.f118049w));
            f14187d.put("glr", jSONObject.optString("glr"));
            f14187d.put("glv", jSONObject.optString("glv"));
            f14187d.put("resid", jSONObject.optString("resid"));
            f14187d.put("appid", "-1");
            f14187d.put("ver", "1");
            f14187d.put("screen", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("screen_x")), Integer.valueOf(jSONObject.optInt("screen_y"))));
            f14187d.put("dpi", String.format("(%d,%d)", Integer.valueOf(jSONObject.optInt("dpi_x")), Integer.valueOf(jSONObject.optInt("dpi_y"))));
            f14187d.put("pcn", jSONObject.optString("pcn"));
            f14187d.put("cuid", jSONObject.optString("cuid"));
            f14187d.put("name", string);
        } catch (Exception unused) {
        }
    }

    public static synchronized int permissionCheck() {
        try {
            if (!f14192i) {
                return 0;
            }
            LBSAuthManager lBSAuthManager = f14188e;
            if (lBSAuthManager != null && f14189f != null && f14185b != null) {
                lBSAuthManager.setKey(f14186c);
                CommonInfo commonInfo = Initializer.getCommonInfo();
                if (commonInfo != null) {
                    String androidID = commonInfo.getAndroidID();
                    if (!TextUtils.isEmpty(androidID)) {
                        f14188e.setAndroidId(androidID);
                    }
                }
                int iAuthenticate = f14188e.authenticate(false, "lbs_androidmapsdk", f14187d, f14189f);
                if (iAuthenticate != 0) {
                    Log.e(f14184a, "permission check result is: " + iAuthenticate);
                }
                return iAuthenticate;
            }
            Log.e(f14184a, "The authManager is: " + f14188e + "; the authCallback is: " + f14189f + "; the mContext is: " + f14185b);
            return 0;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static void setApiKey(String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        f14186c = str;
    }

    public static void setPermissionCheckResultListener(InterfaceC5015d interfaceC5015d) {
        f14190g = interfaceC5015d;
    }

    public static void setPrivacyMode(boolean z11) {
        f14192i = z11;
        if (z11) {
            permissionCheck();
        } else {
            C5021f.m15231t();
        }
    }
}
