package com.networkbench.agent.impl.instrumentation;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.crash.oom.OOMModuleWrapper;
import com.networkbench.agent.impl.data.type.C29292a;
import com.networkbench.agent.impl.data.type.C29293b;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.data.type.C29307p;
import com.networkbench.agent.impl.data.type.EnumC29308q;
import com.networkbench.agent.impl.floatbtnmanager.C29355c;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.screen.NBSScreenRecordTimer;
import com.networkbench.agent.impl.util.C29655a;
import com.networkbench.agent.impl.util.C29678ac;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSAppInstrumentation {
    private static final String TAG = "NBSAgent.NBSAppInstrumentation";
    public static C29307p activityTrace;

    @NBSReplaceCallSite
    public static void activityCreateBeginIns(Object obj) {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityCreateBeginIns invoke in parent");
                return;
            }
            String activityName = getActivityName(obj);
            activityTrace.mo117883a(activityName, "#onCreate", EnumC29308q.ACTIVITY_ONCREATE);
            ScreenNameManager.setCurrentActivityName(activityName);
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityCreateBeginIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void activityCreateEndIns() {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityCreateEndIns invoke in parent");
            } else {
                activityTrace.mo117941b();
            }
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityCreateEndIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void activityRestartBeginIns(Object obj) {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityRestartBeginIns invoke in parent");
            } else {
                activityTrace.mo117883a(getActivityName(obj), "#onRestart", EnumC29308q.ACTIVITY_ONRESTART);
            }
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityRestartBeginIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void activityRestartEndIns() {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityRestartEndIns invoke in parent");
            } else {
                activityTrace.mo117941b();
            }
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityRestartEndIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void activityStartBeginIns(Object obj) {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityStartBeginIns invoke in parent");
                return;
            }
            String activityName = getActivityName(obj);
            activityTrace.mo117942b(activityName, EnumC29308q.ACTIVITY_ONSTART);
            ScreenNameManager.setCurrentActivityName(activityName);
            NBSApplicationStateMonitor.getInstance().activityStarted(activityName);
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityStartBeginIns() has an error :" + th2);
        }
    }

    public static void activityStop(Object obj) {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityStop invoke in parent");
            } else {
                NBSApplicationStateMonitor.getInstance().activityStopped(getActivityName(obj));
            }
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  activityStop() has an error :" + th2);
        }
    }

    static {
        try {
            activityTrace = new C29292a();
            C29355c.m118140a().m118155a((C29292a) activityTrace);
        } catch (Throwable unused) {
        }
    }

    @NBSReplaceCallSite
    public static void activityResumeBeginIns(Object obj) {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityResumeBeginIns invoke in parent");
                return;
            }
            String activityName = getActivityName(obj);
            ScreenNameManager.setCurrentActivityName(activityName);
            activityTrace.mo117882a(activityName, EnumC29308q.ACTIVITY_ONRESUME);
        } catch (Throwable th2) {
            Logger.error(TAG, "NBSAppInstrumentation activityResumeBeginIns() error", th2);
        }
    }

    @NBSReplaceCallSite
    public static void activityResumeEndIns() {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityResumeEndIns invoke in parent");
                return;
            }
            Logger.debug(TAG, "activityResumeEndIns");
            activityTrace.mo117880a();
            C29297f.f110663a.m117914a(C29297f.a.RUNNING);
            NBSScreenRecordTimer.storeBitmapDelay(100L);
        } catch (Throwable th2) {
            Logger.error(TAG, "NBSAppInstrumentation activityResumeEndIns() error", th2);
        }
    }

    public static void activityStartEndIns() {
        try {
            if (isInvokedTwice(6)) {
                Logger.debug(TAG, "activityStartEndIns invoke in parent");
            } else {
                activityTrace.mo117943c();
            }
        } catch (Exception e11) {
            Logger.error(TAG, "NBSAppInstrumentation activityStartEndIns() error", e11);
        }
    }

    private static String getActivityName(Object obj) {
        if (obj == null) {
            return "";
        }
        return obj instanceof Activity ? ((Activity) obj).getClass().getName() : obj.getClass().getName();
    }

    public static void setCustomPageName(String str) {
        try {
            activityTrace.m117967a(str);
        } catch (Throwable th2) {
            C29245h.m117482i("setCustomPageName  has an  error!!" + th2.getMessage());
        }
    }

    @NBSReplaceCallSite
    public static void applicationCreateBeginIns() {
        try {
            C29293b.m117884a().m117892c();
        } catch (Throwable th2) {
            Logger.error(TAG, "applicationCreateBeginIns has an error", th2);
        }
    }

    @NBSReplaceCallSite
    public static void applicationCreateEndIns() {
        try {
            Application applicationM119645e = C29682ag.m119645e();
            if ((C29705p.m119822v().m119885aj() && applicationM119645e != null) || C29682ag.m119641d()) {
                Logger.debug(TAG, "init oom module in applicationCreateEndIns");
                OOMModuleWrapper.INSTANCE.initOOMModule();
            }
            if (applicationM119645e != null && C29705p.m119822v().m119952l() && !C29355c.f110898a) {
                C29245h.m117482i("applicationCreateEndIns application start to registerActivityLifecycleCallbacks");
                applicationM119645e.registerActivityLifecycleCallbacks(C29355c.m118147b());
            }
            C29293b.m117884a().m117894d();
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  applicationCreateEndIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void attachBaseContextBeginIns(Context context) {
        try {
            C29293b.m117884a().m117886a(context);
            C29655a.f112053a.m119280a(System.currentTimeMillis());
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  attachBaseContextBeginIns() has an error :" + th2);
        }
    }

    @NBSReplaceCallSite
    public static void attachBaseContextEndIns() {
        try {
            C29293b.m117884a().m117888b();
        } catch (Throwable th2) {
            C29245h.m117482i("NBSAppInstrumentation  attachBaseContextEndIns() has an error :" + th2);
        }
    }

    public static boolean isInvokedTwice(int i11) {
        return C29678ac.m119539b(i11);
    }
}
