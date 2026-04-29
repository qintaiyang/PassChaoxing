package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.filter.C30726a;
import com.umeng.analytics.filter.C30727b;
import com.umeng.analytics.pro.C30731aa;
import com.umeng.analytics.pro.C30836f;
import com.umeng.analytics.pro.C30841k;
import com.umeng.analytics.pro.C30842l;
import com.umeng.analytics.pro.C30843m;
import com.umeng.analytics.pro.C30844n;
import com.umeng.analytics.pro.C30845o;
import com.umeng.analytics.pro.C30847q;
import com.umeng.analytics.pro.C30848r;
import com.umeng.analytics.pro.C30851u;
import com.umeng.analytics.pro.C30853w;
import com.umeng.analytics.pro.C30854x;
import com.umeng.analytics.pro.InterfaceC30846p;
import com.umeng.analytics.pro.InterfaceC30852v;
import com.umeng.common.ISysListener;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30724b implements InterfaceC30846p, InterfaceC30852v {

    /* renamed from: A */
    private static final String f117652A = "umsp_2";

    /* renamed from: B */
    private static final String f117653B = "umsp_3";

    /* renamed from: C */
    private static final String f117654C = "umsp_4";

    /* renamed from: D */
    private static final String f117655D = "umsp_5";

    /* renamed from: a */
    private static Context f117656a = null;

    /* renamed from: h */
    private static final String f117657h = "sp_uapp";

    /* renamed from: i */
    private static final String f117658i = "prepp_uapp";

    /* renamed from: o */
    private static final int f117659o = 128;

    /* renamed from: p */
    private static final int f117660p = 256;

    /* renamed from: q */
    private static String f117661q = "";

    /* renamed from: r */
    private static String f117662r = "";

    /* renamed from: t */
    private static final String f117664t = "ekv_bl_ver";

    /* renamed from: w */
    private static final String f117666w = "ekv_wl_ver";

    /* renamed from: z */
    private static final String f117667z = "umsp_1";

    /* renamed from: b */
    private ISysListener f117668b;

    /* renamed from: c */
    private C30848r f117669c;

    /* renamed from: d */
    private C30854x f117670d;

    /* renamed from: e */
    private C30843m f117671e;

    /* renamed from: f */
    private C30853w f117672f;

    /* renamed from: g */
    private C30844n f117673g;

    /* renamed from: j */
    private boolean f117674j;

    /* renamed from: k */
    private volatile JSONObject f117675k;

    /* renamed from: l */
    private volatile JSONObject f117676l;

    /* renamed from: m */
    private volatile JSONObject f117677m;

    /* renamed from: n */
    private boolean f117678n;

    /* renamed from: u */
    private C30726a f117679u;

    /* renamed from: x */
    private C30727b f117680x;

    /* renamed from: y */
    private C30845o f117681y;

    /* renamed from: s */
    private static final String f117663s = C30836f.f118366ar;

    /* renamed from: v */
    private static final String f117665v = C30836f.f118367as;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.b$a */
    public static class a {

        /* renamed from: a */
        private static final C30724b f117682a = new C30724b();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30724b m125003a() {
        return a.f117682a;
    }

    /* renamed from: i */
    private void m125010i(Context context) {
        try {
            if (context == null) {
                MLog.m126142e("unexpected null context in getNativeSuperProperties");
                return;
            }
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            if (this.f117675k == null) {
                this.f117675k = new JSONObject();
            }
            if (this.f117676l == null) {
                this.f117676l = new JSONObject();
            }
            String string = sharedPreferences.getString(f117658i, null);
            if (!TextUtils.isEmpty(string)) {
                try {
                    this.f117677m = new JSONObject(string);
                } catch (JSONException unused) {
                }
            }
            if (this.f117677m == null) {
                this.f117677m = new JSONObject();
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public JSONObject m125033b() {
        return this.f117675k;
    }

    /* renamed from: c */
    public JSONObject m125038c() {
        return this.f117677m;
    }

    /* renamed from: d */
    public JSONObject m125042d() {
        return this.f117676l;
    }

    /* renamed from: e */
    public void m125048e() {
        this.f117676l = null;
    }

    /* renamed from: f */
    public String m125049f() {
        if (UMUtils.isMainProgress(f117656a)) {
            return f117661q;
        }
        MLog.m126142e("getOnResumedActivityName can not be called in child process");
        return null;
    }

    /* renamed from: g */
    public String m125052g() {
        if (UMUtils.isMainProgress(f117656a)) {
            return f117662r;
        }
        MLog.m126142e("getOnPausedActivityName can not be called in child process");
        return null;
    }

    /* renamed from: h */
    public void m125055h() {
        try {
            Context context = f117656a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m126142e("onStartSessionInternal can not be called in child process");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Context context2 = f117656a;
                UMWorkDispatch.sendEvent(context2, 4352, CoreProtocol.getInstance(context2), Long.valueOf(jCurrentTimeMillis));
                Context context3 = f117656a;
                UMWorkDispatch.sendEvent(context3, 4103, CoreProtocol.getInstance(context3), Long.valueOf(jCurrentTimeMillis));
            }
            ISysListener iSysListener = this.f117668b;
            if (iSysListener != null) {
                iSysListener.onAppResume();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: k */
    public synchronized void m125058k() {
        Context context;
        try {
            context = f117656a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("unregisterSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (this.f117675k != null) {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f117656a).edit();
            editorEdit.putString(f117657h, this.f117675k.toString());
            editorEdit.commit();
        } else {
            this.f117675k = new JSONObject();
        }
    }

    /* renamed from: l */
    public synchronized JSONObject m125059l() {
        Context context;
        try {
            context = f117656a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return null;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("getSuperPropertiesJSONObject can not be called in child process");
            return null;
        }
        if (this.f117675k == null) {
            this.f117675k = new JSONObject();
        }
        return this.f117675k;
    }

    /* renamed from: m */
    public synchronized void m125060m() {
        try {
            Context context = f117656a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m126142e("clearSuperPropertiesByCoreProtocol can not be called in child process");
                } else {
                    SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f117656a).edit();
                    editorEdit.remove(f117657h);
                    editorEdit.commit();
                }
            }
        } catch (Throwable unused) {
        }
    }

    static {
        Context appContext = UMGlobalContext.getAppContext();
        if (appContext != null) {
            f117656a = appContext.getApplicationContext();
        }
    }

    private C30724b() {
        this.f117669c = new C30848r();
        this.f117670d = new C30854x();
        this.f117671e = new C30843m();
        this.f117672f = C30853w.m125803a();
        this.f117673g = null;
        this.f117674j = false;
        this.f117675k = null;
        this.f117676l = null;
        this.f117677m = null;
        this.f117678n = false;
        this.f117679u = null;
        this.f117680x = null;
        this.f117681y = null;
        this.f117669c.m125775a(this);
    }

    /* renamed from: e */
    private boolean m125007e(String str) {
        if (this.f117679u.enabled() && this.f117679u.matchHit(str)) {
            return true;
        }
        if (!this.f117680x.enabled()) {
            return false;
        }
        if (!this.f117680x.matchHit(str)) {
            return true;
        }
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> white list match! id = " + str);
        return false;
    }

    /* renamed from: a */
    public void m125013a(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (this.f117679u == null) {
                C30726a c30726a = new C30726a(f117663s, "ekv_bl_ver");
                this.f117679u = c30726a;
                c30726a.register(f117656a);
            }
            if (this.f117680x == null) {
                C30727b c30727b = new C30727b(f117665v, "ekv_wl_ver");
                this.f117680x = c30727b;
                c30727b.register(f117656a);
            }
            if (UMUtils.isMainProgress(f117656a)) {
                if (!this.f117674j) {
                    this.f117674j = true;
                    m125010i(f117656a);
                }
                synchronized (this) {
                    try {
                        if (!this.f117678n) {
                            C30844n c30844nM125683a = C30844n.m125683a(context);
                            this.f117673g = c30844nM125683a;
                            if (c30844nM125683a.m125701a()) {
                                this.f117678n = true;
                            }
                            this.f117681y = C30845o.m125706a();
                            try {
                                C30845o.m125707a(context);
                                this.f117681y.m125712a(this);
                            } catch (Throwable unused) {
                            }
                        }
                    } finally {
                    }
                }
                if (UMConfigure.isDebugLog()) {
                    UMLog.mutlInfo(C30842l.f118496B, 3, "", null, null);
                }
                UMWorkDispatch.registerConnStateObserver(CoreProtocol.getInstance(f117656a));
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public void m125037b(String str) {
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("onPageEnd can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f117670d.m125824b(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: c */
    public void m125039c(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118554p, 0, "\\|");
            return;
        }
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("onPause can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.m125946aq(C30842l.f118555q, 2, "\\|");
        }
        try {
            if (!this.f117674j || !this.f117678n) {
                m125013a(context);
            }
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                this.f117671e.m125824b(context.getClass().getName());
            }
            m125056i();
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126144e("Exception occurred in Mobclick.onRause(). ", th2);
            }
        }
        if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
            f117662r = context.getClass().getName();
        }
    }

    /* renamed from: d */
    public void m125043d(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f117656a)) {
                MLog.m126142e("onKillProcess can not be called in child process");
                return;
            }
            C30844n c30844n = this.f117673g;
            if (c30844n != null) {
                c30844n.m125704c();
            }
            C30844n.m125685a(context, "onKillProcess");
            C30843m c30843m = this.f117671e;
            if (c30843m != null) {
                c30843m.m125823b();
            }
            C30854x c30854x = this.f117670d;
            if (c30854x != null) {
                c30854x.m125823b();
            }
            Context context2 = f117656a;
            if (context2 != null) {
                C30853w c30853w = this.f117672f;
                if (c30853w != null) {
                    c30853w.m125819c(context2, Long.valueOf(System.currentTimeMillis()));
                }
                C30847q.m125714a(f117656a).m125759d();
                C30854x.m125821a(f117656a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C30844n.m125693c(f117656a);
                }
                PreferenceWrapper.getDefault(f117656a).edit().commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: j */
    public void m125057j() {
        try {
            Context context = f117656a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m126142e("onProfileSignOff can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, 4102, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f117656a;
            UMWorkDispatch.sendEvent(context3, C30847q.a.f118639o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126144e(" Excepthon  in  onProfileSignOff", th2);
            }
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30846p
    /* renamed from: n */
    public void mo125061n() {
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onIntoBackground triggered.");
        if (AnalyticsConfig.enable && FieldManager.m125927b()) {
            if (!FieldManager.allow(C30965d.f119404D)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 退出发送策略: 云控控制字关闭。功能不生效");
            } else {
                if (UMWorkDispatch.eventHasExist(C30847q.a.f118619B)) {
                    return;
                }
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> 退出时发送策略 被触发！");
                Context context = f117656a;
                UMWorkDispatch.sendEvent(context, C30847q.a.f118619B, CoreProtocol.getInstance(context), null);
            }
        }
    }

    /* renamed from: f */
    public synchronized void m125050f(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118529ah, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("clearSuperProperties can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        this.f117675k = new JSONObject();
        Context context2 = f117656a;
        UMWorkDispatch.sendEvent(context2, C30847q.a.f118645u, CoreProtocol.getInstance(context2), null);
    }

    /* renamed from: g */
    public synchronized void m125053g(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118537ap, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("clearPreProperties can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (this.f117677m.length() > 0) {
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, C30847q.a.f118649y, CoreProtocol.getInstance(context2), null);
        }
        this.f117677m = new JSONObject();
    }

    /* renamed from: b */
    public void m125034b(Context context) {
        if (context == null) {
            MLog.m126142e("unexpected null context in onResume");
            return;
        }
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("onResume can not be called in child process");
            return;
        }
        if (UMConfigure.isDebugLog() && !(context instanceof Activity)) {
            UMLog.m125946aq(C30842l.f118553o, 2, "\\|");
        }
        try {
            if (!this.f117674j || !this.f117678n) {
                m125013a(context);
            }
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_MANUAL) {
                this.f117671e.m125822a(context.getClass().getName());
            }
            m125055h();
            if (UMConfigure.isDebugLog() && (context instanceof Activity)) {
                f117661q = context.getClass().getName();
            }
        } catch (Throwable th2) {
            MLog.m126144e("Exception occurred in Mobclick.onResume(). ", th2);
        }
    }

    /* renamed from: e */
    public synchronized Object m125046e(Context context, String str) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118530ai, 0, "\\|");
            return null;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("getSuperProperty can not be called in child process");
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m125946aq(C30842l.f118528ag, 0, "\\|");
            return null;
        }
        if (!str.equals(f117667z) && !str.equals(f117652A) && !str.equals(f117653B) && !str.equals(f117654C) && !str.equals(f117655D)) {
            MLog.m126142e("please check key or value, must be correct!");
            return null;
        }
        if (this.f117675k != null) {
            if (this.f117675k.has(str)) {
                return this.f117675k.opt(str);
            }
        } else {
            this.f117675k = new JSONObject();
        }
        return null;
    }

    /* renamed from: h */
    public synchronized JSONObject m125054h(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118538aq, 0, "\\|");
            return null;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("getPreProperties can not be called in child process");
            return null;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (this.f117677m == null) {
            this.f117677m = new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f117677m.length() > 0) {
            try {
                jSONObject = new JSONObject(this.f117677m.toString());
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    /* renamed from: i */
    public void m125056i() {
        try {
            Context context = f117656a;
            if (context != null) {
                if (!UMUtils.isMainProgress(context)) {
                    MLog.m126142e("onEndSessionInternal can not be called in child process");
                    return;
                }
                Context context2 = f117656a;
                UMWorkDispatch.sendEvent(context2, 4104, CoreProtocol.getInstance(context2), Long.valueOf(System.currentTimeMillis()));
                Context context3 = f117656a;
                UMWorkDispatch.sendEvent(context3, 4100, CoreProtocol.getInstance(context3), null);
                Context context4 = f117656a;
                UMWorkDispatch.sendEvent(context4, 4099, CoreProtocol.getInstance(context4), null);
                Context context5 = f117656a;
                UMWorkDispatch.sendEvent(context5, 4105, CoreProtocol.getInstance(context5), null);
            }
        } catch (Throwable unused) {
        }
        ISysListener iSysListener = this.f117668b;
        if (iSysListener != null) {
            iSysListener.onAppPause();
        }
    }

    /* renamed from: f */
    public synchronized void m125051f(Context context, String str) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118535an, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("unregisterPreProperty can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (this.f117677m == null) {
            this.f117677m = new JSONObject();
        }
        if (str != null && str.length() > 0) {
            if (this.f117677m.has(str)) {
                this.f117677m.remove(str);
                Context context2 = f117656a;
                UMWorkDispatch.sendEvent(context2, 8200, CoreProtocol.getInstance(context2), this.f117677m.toString());
            } else if (UMConfigure.isDebugLog()) {
                UMLog.m125946aq(C30842l.f118536ao, 0, "\\|");
            }
            return;
        }
        MLog.m126142e("please check propertics, property is null!");
    }

    /* renamed from: g */
    private boolean m125009g(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length >= 0 && length < 256) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        MLog.m126142e("The length of profile value must be less than 256 bytes.");
        return false;
    }

    /* renamed from: d */
    public synchronized void m125044d(Context context, String str) {
        try {
        } finally {
        }
        if (context == null) {
            UMLog.m125946aq(C30842l.f118529ah, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("unregisterSuperProperty can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (TextUtils.isEmpty(str)) {
            UMLog.m125946aq(C30842l.f118528ag, 0, "\\|");
            return;
        }
        if (!str.equals(f117667z) && !str.equals(f117652A) && !str.equals(f117653B) && !str.equals(f117654C) && !str.equals(f117655D)) {
            MLog.m126142e("please check key or value, must be correct!");
            return;
        }
        if (this.f117675k == null) {
            this.f117675k = new JSONObject();
        }
        if (this.f117675k.has(str)) {
            this.f117675k.remove(str);
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, 8197, CoreProtocol.getInstance(context2), str);
        }
    }

    /* renamed from: c */
    public void m125040c(Context context, String str) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118564z, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("setSecret can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        AnalyticsConfig.m125000a(f117656a, str);
    }

    /* renamed from: b */
    public void m125035b(Context context, String str) {
        try {
            if (context == null) {
                UMLog.m125946aq(C30842l.f118508N, 0, "\\|");
                return;
            }
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f117656a)) {
                MLog.m126142e("onDeepLinkReceived can not be called in child process");
                return;
            }
            if (!this.f117674j || !this.f117678n) {
                m125013a(f117656a);
            }
            if (TextUtils.isEmpty(str)) {
                UMLog.m125946aq(C30842l.f118509O, 0, "\\|");
                return;
            }
            HashMap map = new HashMap();
            map.put(C30836f.f118345aK, str);
            m125004a(f117656a, C30836f.f118344aJ, (Map<String, Object>) map, -1L, false);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
    }

    /* renamed from: a */
    public void m125027a(String str) {
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("onPageStart can not be called in child process");
            return;
        }
        try {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.LEGACY_AUTO) {
                this.f117670d.m125822a(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    public synchronized String m125047e(Context context) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118530ai, 0, "\\|");
            return null;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("getSuperProperties can not be called in child process");
            return null;
        }
        if (this.f117675k != null) {
            return this.f117675k.toString();
        }
        this.f117675k = new JSONObject();
        return null;
    }

    /* renamed from: c */
    private boolean m125006c(String str, Object obj) {
        int length;
        if (TextUtils.isEmpty(str)) {
            MLog.m126142e("key is " + str + ", please check key, illegal");
            return false;
        }
        try {
            length = str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            length = 0;
        }
        if (length > 128) {
            MLog.m126142e("key length is " + length + ", please check key, illegal");
            return false;
        }
        if (obj instanceof String) {
            if (((String) obj).getBytes("UTF-8").length <= 256) {
                return true;
            }
            MLog.m126142e("value length is " + ((String) obj).getBytes("UTF-8").length + ", please check value, illegal");
            return false;
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float)) {
            return true;
        }
        MLog.m126142e("value is " + obj + ", please check value, type illegal");
        return false;
    }

    /* renamed from: a */
    public void m125025a(ISysListener iSysListener) {
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("setSysListener can not be called in child process");
        } else {
            this.f117668b = iSysListener;
        }
    }

    /* renamed from: a */
    public void m125014a(Context context, int i11) {
        if (context == null) {
            MLog.m126142e("unexpected null context in setVerticalType");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("setVerticalType can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        AnalyticsConfig.m124999a(f117656a, i11);
    }

    /* renamed from: b */
    private void m125005b(String str, Object obj) {
        try {
            if (this.f117675k == null) {
                this.f117675k = new JSONObject();
            }
            int i11 = 0;
            if (obj.getClass().isArray()) {
                if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    if (strArr.length > 10) {
                        return;
                    }
                    JSONArray jSONArray = new JSONArray();
                    while (i11 < strArr.length) {
                        String str2 = strArr[i11];
                        if (str2 != null && !HelperUtils.checkStrLen(str2, 256)) {
                            jSONArray.put(strArr[i11]);
                        }
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray);
                    return;
                }
                if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    JSONArray jSONArray2 = new JSONArray();
                    while (i11 < jArr.length) {
                        jSONArray2.put(jArr[i11]);
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray2);
                    return;
                }
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    JSONArray jSONArray3 = new JSONArray();
                    while (i11 < iArr.length) {
                        jSONArray3.put(iArr[i11]);
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray3);
                    return;
                }
                if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    JSONArray jSONArray4 = new JSONArray();
                    while (i11 < fArr.length) {
                        jSONArray4.put(fArr[i11]);
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray4);
                    return;
                }
                if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    JSONArray jSONArray5 = new JSONArray();
                    while (i11 < dArr.length) {
                        jSONArray5.put(dArr[i11]);
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray5);
                    return;
                }
                if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    JSONArray jSONArray6 = new JSONArray();
                    while (i11 < sArr.length) {
                        jSONArray6.put((int) sArr[i11]);
                        i11++;
                    }
                    this.f117675k.put(str, jSONArray6);
                    return;
                }
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                JSONArray jSONArray7 = new JSONArray();
                while (i11 < list.size()) {
                    Object obj2 = list.get(i11);
                    if ((obj2 instanceof String) || (obj2 instanceof Long) || (obj2 instanceof Integer) || (obj2 instanceof Float) || (obj2 instanceof Double) || (obj2 instanceof Short)) {
                        jSONArray7.put(list.get(i11));
                    }
                    i11++;
                }
                this.f117675k.put(str, jSONArray7);
                return;
            }
            if ((obj instanceof String) || (obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Double) || (obj instanceof Short)) {
                this.f117675k.put(str, obj);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    private boolean m125008f(String str) {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length < 128) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        MLog.m126142e("The length of profile key must be less than 128 bytes.");
        return false;
    }

    /* renamed from: a */
    public void m125019a(Context context, String str, HashMap<String, Object> map) {
        if (context == null) {
            return;
        }
        try {
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f117656a)) {
                MLog.m126142e("onGKVEvent can not be called in child process");
                return;
            }
            if (!this.f117674j || !this.f117678n) {
                m125013a(f117656a);
            }
            String string = "";
            if (this.f117675k == null) {
                this.f117675k = new JSONObject();
            } else {
                string = this.f117675k.toString();
            }
            C30851u.m125786a(f117656a).m125799a(str, map, string);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
    }

    /* renamed from: c */
    public void m125041c(String str) {
        if (m125009g(str)) {
            m125028a(C30836f.f118322O, (Object) str);
        }
    }

    /* renamed from: d */
    public void m125045d(String str) {
        if (m125009g(str)) {
            m125028a(C30836f.f118323P, (Object) str);
        }
    }

    /* renamed from: a */
    public void m125016a(Context context, String str) {
        if (context == null) {
            UMLog.m125946aq(C30842l.f118561w, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("reportError can not be called in child process");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (UMConfigure.isDebugLog()) {
                UMLog.m125946aq(C30842l.f118562x, 0, "\\|");
                return;
            }
            return;
        }
        try {
            if (!this.f117674j || !this.f117678n) {
                m125013a(f117656a);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(C30836f.f118330W, 2);
            jSONObject.put(C30836f.f118331X, str);
            jSONObject.put("__ii", this.f117672f.m125817c());
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, 4106, CoreProtocol.getInstance(context2), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
    }

    /* renamed from: a */
    public void m125022a(Context context, Throwable th2) {
        if (context != null && th2 != null) {
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!UMUtils.isMainProgress(f117656a)) {
                MLog.m126142e("reportError can not be called in child process");
                return;
            }
            try {
                if (!this.f117674j || !this.f117678n) {
                    m125013a(f117656a);
                }
                m125016a(f117656a, DataHelper.convertExceptionToString(th2));
                return;
            } catch (Exception e11) {
                if (MLog.DEBUG) {
                    MLog.m126146e(e11);
                    return;
                }
                return;
            }
        }
        UMLog.m125946aq(C30842l.f118563y, 0, "\\|");
    }

    /* renamed from: a */
    public void m125018a(Context context, String str, String str2, long j11, int i11) {
        if (context == null) {
            return;
        }
        try {
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!this.f117674j || !this.f117678n) {
                m125013a(f117656a);
            }
            if (m125007e(str)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f117675k == null) {
                this.f117675k = new JSONObject();
            } else {
                string = this.f117675k.toString();
            }
            C30851u.m125786a(f117656a).m125797a(str, str2, j11, i11, string);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
    }

    /* renamed from: b */
    public synchronized void m125036b(Object obj) {
        Context context;
        try {
            context = f117656a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("updateNativePrePropertiesByCoreProtocol can not be called in child process");
            return;
        }
        SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f117656a).edit();
        if (obj != null) {
            String str = (String) obj;
            if (editorEdit != null && !TextUtils.isEmpty(str)) {
                editorEdit.putString(f117658i, str).commit();
            }
        } else if (editorEdit != null) {
            editorEdit.remove(f117658i).commit();
        }
    }

    /* renamed from: a */
    public void m125021a(Context context, String str, Map<String, Object> map, long j11) {
        try {
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            if (Arrays.asList(C30836f.f118346aL).contains(str)) {
                UMLog.m125946aq(C30842l.f118540b, 0, "\\|");
                return;
            }
            if (map.isEmpty()) {
                UMLog.m125946aq(C30842l.f118542d, 0, "\\|");
                return;
            }
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (Arrays.asList(C30836f.f118346aL).contains(it.next().getKey())) {
                    UMLog.m125946aq(C30842l.f118543e, 0, "\\|");
                    return;
                }
            }
            m125004a(context, str, map, j11, false);
            return;
        }
        UMLog.m125946aq(C30842l.f118541c, 0, "\\|");
    }

    /* renamed from: a */
    public void m125020a(Context context, String str, Map<String, Object> map) {
        m125004a(context, str, map, -1L, true);
    }

    /* renamed from: a */
    private void m125004a(Context context, String str, Map<String, Object> map, long j11, boolean z11) {
        try {
            if (context == null) {
                MLog.m126142e("context is null in onEventNoCheck, please check!");
                return;
            }
            if (f117656a == null) {
                f117656a = context.getApplicationContext();
            }
            if (!this.f117674j || !this.f117678n) {
                m125013a(f117656a);
            }
            if (m125007e(str)) {
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> filter ekv [" + str + "].");
                return;
            }
            String string = "";
            if (this.f117675k == null) {
                this.f117675k = new JSONObject();
            } else {
                string = this.f117675k.toString();
            }
            C30851u.m125786a(f117656a).m125798a(str, map, j11, string, z11);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126146e(th2);
            }
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC30852v
    /* renamed from: a */
    public void mo125030a(Throwable th2) {
        try {
            Context context = f117656a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m126142e("onAppCrash can not be called in child process");
                return;
            }
            if (AnalyticsConfig.enable) {
                C30854x c30854x = this.f117670d;
                if (c30854x != null) {
                    c30854x.m125823b();
                }
                C30844n.m125685a(f117656a, "onAppCrash");
                C30843m c30843m = this.f117671e;
                if (c30843m != null) {
                    c30843m.m125823b();
                }
                C30844n c30844n = this.f117673g;
                if (c30844n != null) {
                    c30844n.m125704c();
                }
                C30853w c30853w = this.f117672f;
                if (c30853w != null) {
                    c30853w.m125819c(f117656a, Long.valueOf(System.currentTimeMillis()));
                }
                if (th2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put(C30836f.f118330W, 1);
                    jSONObject.put(C30836f.f118331X, DataHelper.convertExceptionToString(th2));
                    C30841k.m125646a(f117656a).m125664a(this.f117672f.m125817c(), jSONObject.toString(), 1);
                }
                C30847q.m125714a(f117656a).m125759d();
                C30854x.m125821a(f117656a);
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.AUTO) {
                    C30844n.m125693c(f117656a);
                }
                PreferenceWrapper.getDefault(f117656a).edit().commit();
            }
        } catch (Exception e11) {
            if (MLog.DEBUG) {
                MLog.m126144e("Exception in onAppCrash", e11);
            }
        }
    }

    /* renamed from: a */
    public void m125029a(String str, String str2) {
        try {
            Context context = f117656a;
            if (context == null) {
                return;
            }
            if (!UMUtils.isMainProgress(context)) {
                MLog.m126142e("onProfileSignIn can not be called in child process");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C30836f.f118320M, str);
            jSONObject.put("uid", str2);
            jSONObject.put("ts", jCurrentTimeMillis);
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, 4101, CoreProtocol.getInstance(context2), jSONObject);
            Context context3 = f117656a;
            UMWorkDispatch.sendEvent(context3, C30847q.a.f118639o, CoreProtocol.getInstance(context3), jSONObject);
        } catch (Throwable th2) {
            if (MLog.DEBUG) {
                MLog.m126144e(" Excepthon  in  onProfileSignIn", th2);
            }
        }
    }

    /* renamed from: a */
    public void m125032a(boolean z11) {
        Context context = f117656a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("setCatchUncaughtExceptions can not be called in child process");
        } else {
            if (AnalyticsConfig.CHANGE_CATCH_EXCEPTION_NOTALLOW) {
                return;
            }
            AnalyticsConfig.CATCH_EXCEPTION = z11;
        }
    }

    /* renamed from: a */
    public void m125031a(GL10 gl10) {
        String[] gpu = UMUtils.getGPU(gl10);
        if (gpu.length == 2) {
            AnalyticsConfig.GPU_VENDER = gpu[0];
            AnalyticsConfig.GPU_RENDERER = gpu[1];
        }
    }

    /* renamed from: a */
    public void m125011a(double d11, double d12) {
        Context context = f117656a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("setLocation can not be called in child process");
            return;
        }
        if (AnalyticsConfig.f117629a == null) {
            AnalyticsConfig.f117629a = new double[2];
        }
        double[] dArr = AnalyticsConfig.f117629a;
        dArr[0] = d11;
        dArr[1] = d12;
    }

    /* renamed from: a */
    public void m125015a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        if (context == null) {
            MLog.m126142e("unexpected null context in setScenarioType");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("setScenarioType can not be called in child process");
            return;
        }
        if (eScenarioType != null) {
            m125014a(f117656a, eScenarioType.toValue());
        }
        if (this.f117674j && this.f117678n) {
            return;
        }
        m125013a(f117656a);
    }

    /* renamed from: a */
    public void m125012a(long j11) {
        Context context = f117656a;
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("setSessionContinueMillis can not be called in child process");
        } else {
            AnalyticsConfig.kContinueSessionMillis = j11;
            C30731aa.m125089a().m125098a(AnalyticsConfig.kContinueSessionMillis);
        }
    }

    /* renamed from: a */
    public synchronized void m125017a(Context context, String str, Object obj) {
        int i11 = 0;
        if (context == null) {
            UMLog.m125946aq(C30842l.f118527af, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("registerSuperProperty can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (!str.equals(f117667z) && !str.equals(f117652A) && !str.equals(f117653B) && !str.equals(f117654C) && !str.equals(f117655D)) {
                MLog.m126142e("property name is " + str + ", please check key, must be correct!");
                return;
            }
            if ((obj instanceof String) && !HelperUtils.checkStrLen(obj.toString(), 256)) {
                MLog.m126142e("property value is " + obj + ", please check value, lawless!");
                return;
            }
            try {
                if (this.f117675k == null) {
                    this.f117675k = new JSONObject();
                }
                if (obj.getClass().isArray()) {
                    if (obj instanceof String[]) {
                        String[] strArr = (String[]) obj;
                        if (strArr.length > 10) {
                            MLog.m126142e("please check value, size is " + strArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray = new JSONArray();
                        while (i11 < strArr.length) {
                            String str2 = strArr[i11];
                            if (str2 != null && HelperUtils.checkStrLen(str2, 256)) {
                                jSONArray.put(strArr[i11]);
                                i11++;
                            }
                            MLog.m126142e("please check value, length is " + strArr[i11].length() + ", overlength 256!");
                            return;
                        }
                        this.f117675k.put(str, jSONArray);
                    } else if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        if (jArr.length > 10) {
                            MLog.m126142e("please check value, size is " + jArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        while (i11 < jArr.length) {
                            jSONArray2.put(jArr[i11]);
                            i11++;
                        }
                        this.f117675k.put(str, jSONArray2);
                    } else if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        if (iArr.length > 10) {
                            MLog.m126142e("please check value, size is " + iArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray3 = new JSONArray();
                        while (i11 < iArr.length) {
                            jSONArray3.put(iArr[i11]);
                            i11++;
                        }
                        this.f117675k.put(str, jSONArray3);
                    } else if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        if (fArr.length > 10) {
                            MLog.m126142e("please check value, size is " + fArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray4 = new JSONArray();
                        while (i11 < fArr.length) {
                            jSONArray4.put(fArr[i11]);
                            i11++;
                        }
                        this.f117675k.put(str, jSONArray4);
                    } else if (obj instanceof double[]) {
                        double[] dArr = (double[]) obj;
                        if (dArr.length > 10) {
                            MLog.m126142e("please check value, size is " + dArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray5 = new JSONArray();
                        while (i11 < dArr.length) {
                            jSONArray5.put(dArr[i11]);
                            i11++;
                        }
                        this.f117675k.put(str, jSONArray5);
                    } else if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        if (sArr.length > 10) {
                            MLog.m126142e("please check value, size is " + sArr.length + ", overstep 10!");
                            return;
                        }
                        JSONArray jSONArray6 = new JSONArray();
                        while (i11 < sArr.length) {
                            jSONArray6.put((int) sArr[i11]);
                            i11++;
                        }
                        this.f117675k.put(str, jSONArray6);
                    } else {
                        MLog.m126142e("please check value, illegal type!");
                        return;
                    }
                } else {
                    if (!(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Integer) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof Short)) {
                        MLog.m126142e("please check value, illegal type!");
                        return;
                    }
                    this.f117675k.put(str, obj);
                }
            } catch (Throwable unused) {
            }
            Context context2 = f117656a;
            UMWorkDispatch.sendEvent(context2, 8195, CoreProtocol.getInstance(context2), this.f117675k.toString());
            return;
        }
        UMLog.m125946aq(C30842l.f118528ag, 0, "\\|");
    }

    /* renamed from: a */
    public synchronized void m125026a(Object obj) {
        Context context;
        try {
            context = f117656a;
        } catch (Throwable unused) {
        }
        if (context == null) {
            return;
        }
        if (!UMUtils.isMainProgress(context)) {
            MLog.m126142e("registerSuperPropertyByCoreProtocol can not be called in child process");
            return;
        }
        if (obj != null) {
            String str = (String) obj;
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(f117656a).edit();
            if (editorEdit != null && !TextUtils.isEmpty(str)) {
                editorEdit.putString(f117657h, this.f117675k.toString()).commit();
            }
        }
    }

    /* renamed from: a */
    public synchronized void m125023a(Context context, List<String> list) {
        try {
        } finally {
        }
        if (context == null) {
            UMLog.m125946aq(C30842l.f118531aj, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("setFirstLaunchEvent can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        C30851u.m125786a(f117656a).m125800a(list);
    }

    /* renamed from: a */
    public synchronized void m125024a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        String string;
        Object obj;
        if (context == null) {
            UMLog.m125946aq(C30842l.f118533al, 0, "\\|");
            return;
        }
        if (f117656a == null) {
            f117656a = context.getApplicationContext();
        }
        if (!UMUtils.isMainProgress(f117656a)) {
            MLog.m126142e("registerPreProperties can not be called in child process");
            return;
        }
        if (!this.f117674j || !this.f117678n) {
            m125013a(f117656a);
        }
        if (this.f117677m == null) {
            this.f117677m = new JSONObject();
        }
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                jSONObject2 = new JSONObject(this.f117677m.toString());
            } catch (Exception unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            Iterator itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    try {
                        string = itKeys.next().toString();
                        obj = jSONObject.get(string);
                    } catch (Exception unused2) {
                    }
                    if (m125006c(string, obj)) {
                        jSONObject2.put(string, obj);
                        if (jSONObject2.length() > 10) {
                            MLog.m126142e("please check propertics, size overlength!");
                            return;
                        }
                        continue;
                    } else {
                        return;
                    }
                }
            }
            this.f117677m = jSONObject2;
            if (this.f117677m.length() > 0) {
                Context context2 = f117656a;
                UMWorkDispatch.sendEvent(context2, C30847q.a.f118647w, CoreProtocol.getInstance(context2), this.f117677m.toString());
            }
            return;
        }
        UMLog.m125946aq(C30842l.f118534am, 0, "\\|");
    }

    /* renamed from: a */
    public void m125028a(String str, Object obj) {
        if (m125008f(str)) {
            if (!(obj instanceof String) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof Float) && !(obj instanceof Double)) {
                MLog.m126142e("userProfile: Invalid value type, please check!");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pk", str);
                if (obj instanceof String) {
                    String strTrim = (String) obj;
                    if (strTrim.length() > 0) {
                        strTrim = strTrim.trim();
                    }
                    if (!m125009g(strTrim)) {
                        return;
                    } else {
                        jSONObject.put("pv", strTrim);
                    }
                } else {
                    jSONObject.put("pv", obj);
                }
                Context context = f117656a;
                UMWorkDispatch.sendEvent(context, C30847q.a.f118641q, CoreProtocol.getInstance(context), jSONObject);
            } catch (Throwable unused) {
            }
        }
    }
}
