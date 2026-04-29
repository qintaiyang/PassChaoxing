package com.networkbench.agent.impl.floatbtnmanager;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import com.alipay.mobile.nebulacore.core.H5PageImpl;
import com.alipay.mobile.nebulacore.ui.H5Fragment;
import com.alipay.mobile.nebulacore.ui.H5FragmentManager;
import com.alipay.mobile.nebulacore.ui.H5ViewHolder;
import com.alipay.mobile.nebulacore.web.H5WebChromeClient;
import com.alipay.mobile.nebulacore.web.H5WebViewClient;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.data.type.InterfaceC29303l;
import com.networkbench.agent.impl.floatbtnmanager.p401a.C29347c;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.instrumentation.NBSJSBridgeDom;
import com.networkbench.agent.impl.instrumentation.nebula.NBSNebulaJsBridge;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29715z;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.p430b.C29688c;
import com.networkbench.agent.impl.webview.p431a.C29717a;
import com.networkbench.agent.impl.webview.p431a.C29718b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29355c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static boolean f110898a = false;

    /* renamed from: b */
    public static String f110899b = "";

    /* renamed from: c */
    public static String f110900c = "";

    /* renamed from: d */
    private static final String f110901d = "NBSAgent.ActivityTrackingDelegate";

    /* renamed from: e */
    private static final String f110902e = "tingyun.";

    /* renamed from: f */
    private static boolean f110903f = false;

    /* renamed from: g */
    private static boolean f110904g = false;

    /* renamed from: h */
    private static final int f110905h = 123456;

    /* renamed from: i */
    private static C29355c f110906i;

    /* renamed from: j */
    private C29363k f110907j;

    /* renamed from: k */
    private WeakReference<Activity> f110908k;

    /* renamed from: l */
    private List<InterfaceC29303l> f110909l = new CopyOnWriteArrayList();

    /* renamed from: m */
    private boolean f110910m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.floatbtnmanager.c$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f110911a;

        /* renamed from: b */
        final /* synthetic */ String f110912b;

        public AnonymousClass1(Activity activity, String str) {
            this.f110911a = activity;
            this.f110912b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            H5FragmentManager h5FragmentManager;
            while (true) {
                try {
                    h5FragmentManager = this.f110911a.getH5FragmentManager();
                } catch (Throwable th2) {
                    Logger.debug(C29355c.f110901d, this.f110912b + "error in get param", th2);
                }
                if (h5FragmentManager != null) {
                    break;
                }
                Logger.debug(C29355c.f110901d, this.f110912b + "fragmentManager == null");
                try {
                    Thread.sleep(50L);
                } catch (Throwable th3) {
                    Logger.debug(C29355c.f110901d, this.f110912b + "error in thread sleep", th3);
                }
            }
            Logger.debug(C29355c.f110901d, this.f110912b + "fragmentManager != null");
            Method method = h5FragmentManager.getClass().getMethod("getCurrentFragment", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(h5FragmentManager, null);
            if (objInvoke == null) {
                Logger.debug(C29355c.f110901d, this.f110912b + "fragmentManager fragment == null");
                return;
            }
            Logger.debug(C29355c.f110901d, this.f110912b + "fragmentManager fragment is " + objInvoke.getClass().getName());
            if (objInvoke instanceof H5Fragment) {
                final H5ViewHolder rootViewHolder = ((H5Fragment) objInvoke).getRootViewHolder();
                rootViewHolder.getH5Page().getWebView();
                H5WebChromeClient webChromeClient = rootViewHolder.getH5Page().getWebChromeClient();
                H5WebViewClient webViewClient = rootViewHolder.getH5Page().getWebViewClient();
                if (webChromeClient != null && webViewClient != null) {
                    final C29717a c29717a = new C29717a(webChromeClient);
                    final C29718b c29718b = new C29718b(webViewClient);
                    C29355c.this.m118143a(rootViewHolder.getH5Page(), c29717a);
                    C29355c.this.m118144a(rootViewHolder.getH5Page(), c29718b);
                    this.f110911a.runOnUiThread(new Runnable() { // from class: com.networkbench.agent.impl.floatbtnmanager.c.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                rootViewHolder.getH5Page().getWebView().addJavascriptInterface(new NBSNebulaJsBridge(), ConfigurationName.NBS_JS_BRIDGE_NAME);
                                rootViewHolder.getH5Page().getWebView().addJavascriptInterface(new NBSJSBridgeDom(), "nbsDOMChanged");
                                rootViewHolder.getH5Page().getWebView().setWebChromeClient(c29717a);
                                rootViewHolder.getH5Page().getWebView().setWebViewClient(c29718b);
                            } catch (Throwable th4) {
                                C29245h.m117490q("  activity.runOnUiThread  has an error : " + th4.getMessage());
                            }
                        }
                    });
                }
                Logger.debug(C29355c.f110901d, this.f110912b + " H5Page obj:" + rootViewHolder.getH5Page() + ", webview obj:" + rootViewHolder.getH5Page().getWebView() + ", WebChromeClient obj:" + rootViewHolder.getH5Page().getWebChromeClient() + ", WebViewClient obj:" + rootViewHolder.getH5Page().getWebViewClient().getClass().getName());
                Logger.debug(C29355c.f110901d, this.f110912b + " H5Page " + rootViewHolder.getH5Page().getClass().getName() + ", webview:" + rootViewHolder.getH5Page().getWebView().getClass().getName() + ", WebChromeClient:" + rootViewHolder.getH5Page().getWebChromeClient().getClass().getName() + ", WebViewClient:" + rootViewHolder.getH5Page().getWebViewClient().getClass().getName());
            }
        }
    }

    /* renamed from: a */
    private void m118142a(Activity activity, String str, int i11) {
    }

    /* renamed from: b */
    public static C29355c m118147b() {
        if (f110906i == null) {
            f110906i = new C29355c();
        }
        f110898a = true;
        return f110906i;
    }

    /* renamed from: e */
    private boolean m118152e() {
        try {
            Class.forName("com.alipay.mobile.nebulacore.ui.H5Activity");
            return true;
        } catch (Throwable unused) {
            Logger.debug(f110901d, "not find H5Activity class, so not mpaas project");
            return false;
        }
    }

    /* renamed from: c */
    public C29363k m118157c() {
        return this.f110907j;
    }

    /* renamed from: d */
    public WeakReference<Activity> m118158d() {
        return this.f110908k;
    }

    /* renamed from: c */
    private Uri m118149c(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return activity.getIntent().getData();
        } catch (Throwable th2) {
            Logger.debug(f110901d, "error get intent data:", th2);
            return null;
        }
    }

    /* renamed from: d */
    private boolean m118150d(Activity activity) {
        String strM118141a = m118141a(activity);
        if (TextUtils.isEmpty(strM118141a) || !strM118141a.toLowerCase().startsWith(f110902e)) {
            return false;
        }
        return TextUtils.isEmpty(NBSAppAgent.schemeIgnore) || !strM118141a.toLowerCase().contains(NBSAppAgent.schemeIgnore.toLowerCase());
    }

    /* renamed from: f */
    private boolean m118153f(Activity activity) {
        return activity.checkSelfPermission("android.permission.SYSTEM_ALERT_WINDOW") == 0;
    }

    /* renamed from: g */
    private void m118154g(Activity activity) {
        if (Build.VERSION.SDK_INT >= 23 && !m118153f(activity) && !Settings.canDrawOverlays(activity)) {
            activity.requestPermissions(new String[]{"android.permission.SYSTEM_ALERT_WINDOW"}, f110905h);
        }
        Logger.debug(f110901d, "permission result:" + new C29347c(activity).m118129a(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            Logger.debug(f110901d, "onActivityCreated : " + activity.getClass().getName());
            Harvest.addActionAndInteraction(activity.getClass().getName(), "onCreate");
            m118151e(activity);
            Iterator<InterfaceC29303l> it = this.f110909l.iterator();
            while (it.hasNext()) {
                it.next().mo116987a(activity);
            }
        } catch (Throwable th2) {
            Logger.error(f110901d, "error onActivityCreated", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C29363k c29363k;
        try {
            Logger.debug(f110901d, "onActivityPaused");
            Harvest.addActionAndInteraction(activity.getClass().getName(), "onPause");
            if (!f110903f || (c29363k = this.f110907j) == null) {
                return;
            }
            c29363k.mo118159a();
        } catch (Throwable th2) {
            Logger.debug(f110901d, "onActivityResumed e:" + th2.getMessage());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C29363k c29363k;
        try {
            C29705p.m119822v().m119881af();
            Harvest.addActionAndInteraction(activity.getClass().getName(), "onResume");
            Logger.debug(f110901d, "onActivityResumed");
            this.f110908k = new WeakReference<>(activity);
            m118151e(activity);
            if (f110903f && (c29363k = this.f110907j) != null) {
                c29363k.mo118160a(new WeakReference<>(activity));
            }
            Iterator<InterfaceC29303l> it = this.f110909l.iterator();
            while (it.hasNext()) {
                it.next().mo116989c(activity);
            }
        } catch (Throwable th2) {
            Logger.error(f110901d, "onActivityResumed e:", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            Logger.debug(f110901d, " onActivityStarted : " + activity.getClass().getName());
            NBSApplicationStateMonitor.getInstance().onActivityStartMonitor(activity.getClass().getName());
            Iterator<InterfaceC29303l> it = this.f110909l.iterator();
            while (it.hasNext()) {
                it.next().mo116988b(activity);
            }
        } catch (Throwable th2) {
            Logger.error(f110901d, "error onActivityStarted", th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            Logger.debug(f110901d, " onActivityStopped : " + activity.getClass().getName());
            NBSApplicationStateMonitor.getInstance().onActivityStopMonitor(activity.getClass().getName());
        } catch (Throwable th2) {
            Logger.error(f110901d, "error onActivityStopped", th2);
        }
    }

    private C29355c() {
        this.f110910m = false;
        this.f110910m = m118152e();
    }

    /* renamed from: e */
    private void m118151e(Activity activity) {
        if (f110904g) {
            return;
        }
        boolean zM118150d = m118150d(activity);
        f110903f = zM118150d;
        if (zM118150d) {
            f110900c = m118141a(activity);
            f110899b = m118148b(activity);
            m118154g(activity);
            C29688c.m119730a().m119733a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.floatbtnmanager.c.2
                @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                public void tryCatchRun() {
                    Harvest.getInstance().getHarvestConnection().getResourceBmp();
                }
            });
        }
        this.f110907j = new C29363k();
        f110904g = true;
        Logger.debug(f110901d, "runOnlyOnce isStartFromNBSBrowser:" + f110903f);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            Harvest.addActionAndInteraction(activity.getClass().getName(), "onDestroy");
        } catch (Throwable th2) {
            Logger.error(f110901d, "onActivityDestroyed error", th2);
        }
    }

    /* renamed from: a */
    public static C29355c m118140a() {
        if (f110906i == null) {
            f110906i = new C29355c();
        }
        return f110906i;
    }

    /* renamed from: b */
    public void m118156b(InterfaceC29303l interfaceC29303l) {
        this.f110909l.remove(interfaceC29303l);
    }

    /* renamed from: b */
    private String m118148b(Activity activity) {
        String host;
        Uri uriM118149c = m118149c(activity);
        if (uriM118149c != null) {
            host = uriM118149c.getHost();
        } else {
            host = "";
        }
        Logger.debug(f110901d, "intent data value:" + host);
        return host;
    }

    /* renamed from: a */
    public void m118155a(InterfaceC29303l interfaceC29303l) {
        if (this.f110909l.contains(interfaceC29303l)) {
            return;
        }
        this.f110909l.add(interfaceC29303l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118143a(H5PageImpl h5PageImpl, H5WebChromeClient h5WebChromeClient) {
        try {
            Field declaredField = H5PageImpl.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            C29715z.m120098a(declaredField, h5PageImpl, h5WebChromeClient);
        } catch (Throwable th2) {
            Logger.debug(f110901d, "setValueForWebChromeClient failed", th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m118144a(H5PageImpl h5PageImpl, H5WebViewClient h5WebViewClient) {
        try {
            Field declaredField = H5PageImpl.class.getDeclaredField("k");
            declaredField.setAccessible(true);
            C29715z.m120098a(declaredField, h5PageImpl, h5WebViewClient);
        } catch (Throwable th2) {
            Logger.debug(f110901d, "setValueForWebViewClient failed", th2);
        }
    }

    /* renamed from: a */
    private String m118141a(Activity activity) {
        String scheme;
        Uri uriM118149c = m118149c(activity);
        if (uriM118149c != null) {
            scheme = uriM118149c.getScheme();
        } else {
            scheme = "";
        }
        Logger.debug(f110901d, "intent data value:" + scheme);
        return scheme;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
