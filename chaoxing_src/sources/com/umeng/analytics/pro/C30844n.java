package com.umeng.analytics.pro;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.mobile.chat.C8560b;
import com.umeng.analytics.C30724b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C30837g;
import com.umeng.analytics.pro.C30841k;
import com.umeng.analytics.vshelper.C30868b;
import com.umeng.analytics.vshelper.InterfaceC30867a;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.C30965d;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* renamed from: com.umeng.analytics.pro.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30844n {

    /* renamed from: a */
    public static String f118565a;

    /* renamed from: b */
    boolean f118574b;

    /* renamed from: c */
    boolean f118575c;

    /* renamed from: f */
    InterfaceC30867a f118576f;

    /* renamed from: g */
    Application.ActivityLifecycleCallbacks f118577g;

    /* renamed from: h */
    private final Map<String, Long> f118578h;

    /* renamed from: l */
    private boolean f118579l;

    /* renamed from: m */
    private int f118580m;

    /* renamed from: n */
    private int f118581n;

    /* renamed from: i */
    private static JSONArray f118568i = new JSONArray();

    /* renamed from: j */
    private static Object f118569j = new Object();

    /* renamed from: k */
    private static Application f118570k = null;

    /* renamed from: d */
    static String f118566d = null;

    /* renamed from: e */
    static int f118567e = -1;

    /* renamed from: o */
    private static boolean f118571o = true;

    /* renamed from: p */
    private static Object f118572p = new Object();

    /* renamed from: q */
    private static InterfaceC30788cd f118573q = new C30868b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.n$a */
    public static class a {

        /* renamed from: a */
        private static final C30844n f118583a = new C30844n();

        private a() {
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m125682a(C30844n c30844n) {
        int i11 = c30844n.f118581n;
        c30844n.f118581n = i11 - 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m125688b(C30844n c30844n) {
        int i11 = c30844n.f118580m;
        c30844n.f118580m = i11 - 1;
        return i11;
    }

    /* renamed from: e */
    public static /* synthetic */ int m125696e(C30844n c30844n) {
        int i11 = c30844n.f118581n;
        c30844n.f118581n = i11 + 1;
        return i11;
    }

    /* renamed from: f */
    public static /* synthetic */ int m125698f(C30844n c30844n) {
        int i11 = c30844n.f118580m;
        c30844n.f118580m = i11 + 1;
        return i11;
    }

    private C30844n() {
        this.f118578h = new HashMap();
        this.f118579l = false;
        this.f118574b = false;
        this.f118575c = false;
        this.f118580m = 0;
        this.f118581n = 0;
        this.f118576f = PageNameMonitor.getInstance();
        this.f118577g = new Application.ActivityLifecycleCallbacks() { // from class: com.umeng.analytics.pro.n.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                if (FieldManager.allow(C30965d.f119406F)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger enabled.");
                    synchronized (C30844n.f118572p) {
                        try {
                            if (C30844n.f118571o) {
                                return;
                            }
                        } finally {
                        }
                    }
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onActivityPaused: FirstResumeTrigger disabled.");
                }
                if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
                    if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                        C30724b.m125003a().m125056i();
                    }
                } else {
                    C30844n.this.m125692c(activity);
                    C30724b.m125003a().m125056i();
                    C30844n.this.f118574b = false;
                    C30844n.f118573q.mo125414d(activity);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (FieldManager.allow(C30965d.f119406F)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger enabled.");
                    synchronized (C30844n.f118572p) {
                        try {
                            if (C30844n.f118571o) {
                                boolean unused = C30844n.f118571o = false;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    C30844n.this.m125684a(activity);
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onActivityResumed: FirstResumeTrigger disabled.");
                    C30844n.this.m125684a(activity);
                }
                C30844n.f118573q.mo125413c(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                if (activity != null) {
                    if (C30844n.this.f118580m <= 0) {
                        if (C30844n.f118566d == null) {
                            C30844n.f118566d = UUID.randomUUID().toString();
                        }
                        if (C30844n.f118567e == -1) {
                            C30844n.f118567e = activity.isTaskRoot() ? 1 : 0;
                        }
                        if (C30844n.f118567e == 0 && UMUtils.isMainProgress(activity)) {
                            HashMap map = new HashMap();
                            map.put("activityName", activity.toString());
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            C30724b c30724bM125003a = C30724b.m125003a();
                            if (c30724bM125003a != null) {
                                c30724bM125003a.m125020a((Context) activity, "$$_onUMengEnterForegroundInitError", (Map<String, Object>) map);
                            }
                            C30844n.f118567e = -2;
                            if (UMConfigure.isDebugLog()) {
                                UMLog.mutlInfo(2, C30842l.f118539ar);
                            }
                        } else if (C30844n.f118567e == 1 || !UMUtils.isMainProgress(activity)) {
                            HashMap map2 = new HashMap();
                            map2.put("pairUUID", C30844n.f118566d);
                            map2.put("pid", Integer.valueOf(Process.myPid()));
                            map2.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map2.put("activityName", activity.toString());
                            if (C30724b.m125003a() != null) {
                                C30724b.m125003a().m125020a((Context) activity, "$$_onUMengEnterForeground", (Map<String, Object>) map2);
                            }
                        }
                    }
                    if (C30844n.this.f118581n < 0) {
                        C30844n.m125696e(C30844n.this);
                    } else {
                        C30844n.m125698f(C30844n.this);
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                MobclickAgent.PageMode pageMode = UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION;
                MobclickAgent.PageMode pageMode2 = MobclickAgent.PageMode.AUTO;
                if (activity != null) {
                    if (activity.isChangingConfigurations()) {
                        C30844n.m125682a(C30844n.this);
                        return;
                    }
                    C30844n.m125688b(C30844n.this);
                    if (C30844n.this.f118580m <= 0) {
                        if (C30844n.f118567e == 0 && UMUtils.isMainProgress(activity)) {
                            return;
                        }
                        int i11 = C30844n.f118567e;
                        if (i11 == 1 || (i11 == 0 && !UMUtils.isMainProgress(activity))) {
                            HashMap map = new HashMap();
                            map.put("pairUUID", C30844n.f118566d);
                            map.put(C8560b.f28065B, "Normal");
                            map.put("pid", Integer.valueOf(Process.myPid()));
                            map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(activity) ? 1 : 0));
                            map.put("activityName", activity.toString());
                            C30724b c30724bM125003a = C30724b.m125003a();
                            if (c30724bM125003a != null) {
                                c30724bM125003a.m125020a((Context) activity, "$$_onUMengEnterBackground", (Map<String, Object>) map);
                            }
                            if (C30844n.f118566d != null) {
                                C30844n.f118566d = null;
                            }
                        }
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                C30844n.f118573q.mo125408a(activity, bundle);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }
        };
        synchronized (this) {
            try {
                if (f118570k != null) {
                    m125700g();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    private void m125700g() {
        if (this.f118579l) {
            return;
        }
        this.f118579l = true;
        if (f118570k != null) {
            f118570k.registerActivityLifecycleCallbacks(this.f118577g);
        }
    }

    /* renamed from: c */
    public void m125704c() {
        m125692c((Activity) null);
        m125702b();
    }

    /* renamed from: b */
    public void m125703b(Context context) {
        synchronized (f118572p) {
            if (f118571o) {
                f118571o = false;
                Activity globleActivity = DeviceConfig.getGlobleActivity(context);
                if (globleActivity == null) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                    return;
                }
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + globleActivity.getLocalClassName());
                m125684a(globleActivity);
                return;
            }
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
        }
    }

    /* renamed from: c */
    public static void m125693c(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (f118569j) {
                    string = f118568i.toString();
                    f118568i = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put(C30837g.d.a.f118445c, new JSONArray(string));
                    C30841k.m125646a(context).m125665a(C30853w.m125803a().m125817c(), jSONObject, C30841k.a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public boolean m125701a() {
        return this.f118579l;
    }

    /* renamed from: a */
    public static synchronized C30844n m125683a(Context context) {
        try {
            if (f118570k == null && context != null) {
                if (context instanceof Activity) {
                    f118570k = ((Activity) context).getApplication();
                } else if (context instanceof Application) {
                    f118570k = (Application) context;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a.f118583a;
    }

    /* renamed from: a */
    public static void m125685a(Context context, String str) {
        if (f118567e == 1 && UMUtils.isMainProgress(context)) {
            HashMap map = new HashMap();
            map.put("pairUUID", f118566d);
            map.put(C8560b.f28065B, str);
            if (f118566d != null) {
                f118566d = null;
            }
            if (context != null) {
                map.put("pid", Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
                map.put("Context", context.toString());
                C30724b.m125003a().m125020a(context, "$$_onUMengEnterBackground", (Map<String, Object>) map);
            }
        }
    }

    /* renamed from: b */
    public void m125702b() {
        this.f118579l = false;
        if (f118570k != null) {
            f118570k.unregisterActivityLifecycleCallbacks(this.f118577g);
            f118570k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m125692c(Activity activity) {
        long jLongValue;
        long jCurrentTimeMillis;
        try {
            synchronized (this.f118578h) {
                try {
                    if (f118565a == null && activity != null) {
                        f118565a = activity.getPackageName() + C3734b.f7400h + activity.getLocalClassName();
                    }
                    if (TextUtils.isEmpty(f118565a) || !this.f118578h.containsKey(f118565a)) {
                        jLongValue = 0;
                        jCurrentTimeMillis = 0;
                    } else {
                        jLongValue = this.f118578h.get(f118565a).longValue();
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                        this.f118578h.remove(f118565a);
                    }
                } finally {
                }
            }
            synchronized (f118569j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C30836f.f118395v, f118565a);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put(C30836f.f118397x, jLongValue);
                    jSONObject.put("type", 0);
                    f118568i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    private void m125689b(Activity activity) {
        f118565a = activity.getPackageName() + C3734b.f7400h + activity.getLocalClassName();
        synchronized (this.f118578h) {
            this.f118578h.put(f118565a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m125684a(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent.PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent.PageMode.MANUAL) {
                synchronized (f118572p) {
                    C30724b.m125003a().m125055h();
                }
                return;
            }
            return;
        }
        if (activity != null) {
            String str = activity.getPackageName() + C3734b.f7400h + activity.getLocalClassName();
            this.f118576f.activityResume(str);
            if (this.f118574b) {
                this.f118574b = false;
                if (!TextUtils.isEmpty(f118565a)) {
                    if (f118565a.equals(str)) {
                        return;
                    }
                    m125689b(activity);
                    synchronized (f118572p) {
                        C30724b.m125003a().m125055h();
                    }
                    return;
                }
                f118565a = str;
                return;
            }
            m125689b(activity);
            synchronized (f118572p) {
                C30724b.m125003a().m125055h();
            }
        }
    }
}
