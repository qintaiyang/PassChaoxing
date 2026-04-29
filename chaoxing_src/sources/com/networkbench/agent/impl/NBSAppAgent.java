package com.networkbench.agent.impl;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.TimingLogger;
import android.view.View;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.asyncaction.p376a.InterfaceC29110a;
import com.networkbench.agent.impl.crash.C29224d;
import com.networkbench.agent.impl.crash.C29225e;
import com.networkbench.agent.impl.crash.C29227g;
import com.networkbench.agent.impl.crash.C29229i;
import com.networkbench.agent.impl.crash.NativeCrashInterface;
import com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl;
import com.networkbench.agent.impl.crash.p389a.C29215a;
import com.networkbench.agent.impl.crash.p389a.C29218d;
import com.networkbench.agent.impl.data.AnomalousData;
import com.networkbench.agent.impl.data.p392a.C29252b;
import com.networkbench.agent.impl.data.p392a.C29254d;
import com.networkbench.agent.impl.data.p392a.C29261k;
import com.networkbench.agent.impl.data.p392a.C29264n;
import com.networkbench.agent.impl.data.type.C29293b;
import com.networkbench.agent.impl.data.type.C29295d;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.data.type.C29298g;
import com.networkbench.agent.impl.data.type.SlowStartState;
import com.networkbench.agent.impl.harvest.ApplicationInformation;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.instrumentation.NBSWebChromeClient;
import com.networkbench.agent.impl.instrumentation.NBSWebChromeX5Client;
import com.networkbench.agent.impl.instrumentation.TingyunAnomalousDataFeedBack;
import com.networkbench.agent.impl.instrumentation.TingyunErrorEventFeedBack;
import com.networkbench.agent.impl.instrumentation.TingyunErrorIdGenerateBlock;
import com.networkbench.agent.impl.instrumentation.callback.INBSNetworkBody;
import com.networkbench.agent.impl.instrumentation.callback.INBSNetworkHeader;
import com.networkbench.agent.impl.okhttp3.C29544d;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.p400f.C29329a;
import com.networkbench.agent.impl.p402g.C29381d;
import com.networkbench.agent.impl.p415m.C29534b;
import com.networkbench.agent.impl.p415m.C29538f;
import com.networkbench.agent.impl.plugin.p416a.C29568c;
import com.networkbench.agent.impl.plugin.p418c.C29574b;
import com.networkbench.agent.impl.session.Event;
import com.networkbench.agent.impl.session.ISpan;
import com.networkbench.agent.impl.session.NullSpan;
import com.networkbench.agent.impl.session.SpanType;
import com.networkbench.agent.impl.session.Transaction;
import com.networkbench.agent.impl.session.network.NBSNetworkCallbackManager;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.session.screen.NBSScreenRecordControl;
import com.networkbench.agent.impl.tracing.CustomTracer;
import com.networkbench.agent.impl.util.C29655a;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29713x;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.agent.impl.util.NBSAndroidAgentImpl;
import com.taobao.accs.utl.BaseMonitor;
import com.umeng.analytics.AnalyticsConfig;
import java.security.SecureRandom;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class NBSAppAgent {
    public static final int ALL_ENDBLED = 131071;
    public static final int ALL_TRACE_COLLECT_ENDBLED = 1024;
    public static final int ANR_ENABLED = 64;
    public static final int BATTERY_ERROR_ENABLED = 32768;
    public static final int BATTERY_MODULE_ENABLED = 16384;
    public static final boolean BUSINESSS = true;
    public static final int CDN_ENDBLED = 256;
    public static final boolean CONTROLLER_MODE = false;
    public static final int CRASH_ENABLED = 4;
    public static final int CROSS_APP_ENABLED = 32;
    public static final boolean DEBUG_MODE = false;
    public static final int HTTP_NETWORK_ENABLED = 1;
    public static final int LOG_LEVEL_DEBUG = 4;
    public static final int LOG_LEVEL_ERROR = 8;
    public static int LOG_LEVEL_FLAG = 1;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_VERBOSE = 2;
    public static final int LOG_LEVEL_WARNING = 16;
    public static final int LOG_MODULE_ENABLED = 4096;
    public static final boolean NETWORK_ONLY = false;
    public static final int OOM_MODULE_ENABLED = 8192;
    public static final int RECORD_ENDBLED = 512;
    public static final int RECORD_NETWORK_ENABLE = 65536;
    public static final int SOCKET_DATA_ENABLED = 16;
    private static final String TAG = "NBSAgent.NBSAppAgent";
    public static final boolean TRACE_LOG_MODE = false;
    public static final int UI_ENABLED = 2;
    public static final int USER_ACTION_ENABLED = 128;
    public static final int VIOLENCE_ENDBLED = 2048;
    public static final int WEBVIEW_ENABLED = 8;
    private static InterfaceC29242e log = C29243f.m117462a();
    private static boolean onlyMainProcess = false;
    private static NBSAppAgent appAgent = null;
    private static Map<String, NBSTransactionState> webTimings = new ConcurrentHashMap();
    public static String schemeIgnore = "";
    private boolean ssl = true;
    private boolean crashReportEnabled = true;
    private volatile boolean apmIsRunning = false;
    private int ratio = 100;
    private boolean anrReportEnabled = true;

    private NBSAppAgent() {
    }

    private boolean hitPercent() {
        try {
        } catch (Throwable th2) {
            Logger.error(TAG, "hitPercent sdk error", th2);
        }
        return new SecureRandom().nextInt(100) + 1 <= this.ratio;
    }

    private boolean isInstrumented() {
        return true;
    }

    public static void leaveAction(int i11, String str) {
        try {
            if (C29705p.m119822v().m119883ah()) {
                C29264n.m117661a(i11, Long.valueOf(str).longValue());
            }
        } catch (Throwable th2) {
            C29245h.m117475c("leaveAction has an error : ", th2);
        }
    }

    public static void maskSensitiveRegion(View view) {
        try {
            NBSScreenRecordControl.getInstance().maskSensitiveRegion(view);
        } catch (Throwable th2) {
            C29245h.m117475c("maskSensitiveRegion has an error : ", th2);
        }
    }

    public static void maskViewId(int i11) {
        try {
            NBSScreenRecordControl.getInstance().maskViewById(i11);
        } catch (Throwable th2) {
            Logger.error(TAG, "maskViewById has an error : ", th2);
        }
    }

    @Deprecated
    public static void onEvent(String str, String str2, Map<String, Object> map) {
        try {
            C29534b.m118772b().m118775a(str, str2, map);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setUserProfile eventId = " + str + "\n eventTag " + str2 + "\n Map " + C29682ag.m119584a(map).toString());
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" onEvent has an error ", th2);
        }
    }

    public static void reportError(String str, Exception exc, Map<String, Object> map) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            log.mo117454a("reportError(String message, Exception e, Map<String, Object> metaData)");
            reportErrorType(str, exc, map, 2);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117470a(exc, "reportErrorType   message = " + str + "\nmetaData = " + C29682ag.m119584a(map).toString(), new Object[0]);
            }
        } catch (Throwable th2) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            C29245h.m117475c(" reportError has an error ", th2);
        }
    }

    public static void setLogging(int i11) {
        if (i11 <= 0) {
            return;
        }
        C29229i.f110256b = i11;
    }

    public static void setPageName(Activity activity, String str) {
        if (activity == null || str == null) {
            return;
        }
        try {
            C29252b.f110375a.m117551a(activity.getClass().getName(), C29713x.m120068a(str, 128));
        } catch (Throwable th2) {
            Logger.error(TAG, "error setPageName", th2);
        }
    }

    public static void setViewTag(View view, String str) {
        try {
            setViewTag(view, C29104R.string.view_attached_id, str);
        } catch (Throwable th2) {
            Logger.error(TAG, "setViewTag error", th2);
        }
    }

    public static void startNextSession() {
        try {
            startNextSession(null);
        } catch (Throwable th2) {
            C29245h.m117475c("startNextSession has an error : ", th2);
        }
    }

    public static ISpan startTransaction(String str, String str2) {
        try {
            return startTransaction(str, str2, "", SpanType.TYPE_TRANSACTION);
        } catch (Throwable th2) {
            Logger.error(TAG, "startTransaction  error", th2);
            return new NullSpan();
        }
    }

    public static void unMaskSensitiveRegion(View view) {
        try {
            NBSScreenRecordControl.getInstance().unMaskSensitiveRegion(view);
        } catch (Throwable th2) {
            C29245h.m117475c("unMaskSensitiveRegion has an error : ", th2);
        }
    }

    public static void unMaskViewId(int i11) {
        try {
            NBSScreenRecordControl.getInstance().unMaskViewById(i11);
        } catch (Throwable th2) {
            Logger.error(TAG, "unMaskViewById has an error : ", th2);
        }
    }

    public NBSAppAgent setRedirectHost(String str) {
        try {
            HarvestConnection.redirectHostList = null;
            HarvestConnection.redirectHost = str;
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "setRedirectHost  error", th2);
            return this;
        }
    }

    public NBSAppAgent setStartOption(int i11) {
        setStartOption(i11, false);
        return this;
    }

    public synchronized void start(Context context) {
        if (this.apmIsRunning) {
            log.mo117457b("NBSAgent is already running.");
            return;
        }
        TimingLogger timingLogger = new TimingLogger("NBSAgent", "NBSAppAgent start");
        try {
            C29705p.m119822v().m119854a(context);
        } catch (Throwable th2) {
            log.mo117455a("Error occurred while starting the NBS agent!", th2);
        }
        if (C29682ag.m119641d()) {
            log.mo117454a("tingyun oom process, not run sdk");
            return;
        }
        C29705p.m119822v().m119854a(context);
        C29655a.f112053a.m119281b(System.currentTimeMillis());
        C29243f.m117463a(new C29244g());
        C29677ab c29677ab = new C29677ab(context);
        try {
            checkAppStartType(c29677ab, context);
            c29677ab.m119488c(C29295d.m117904a(context).m117912c().m119745b());
        } catch (Throwable unused) {
        }
        if (System.currentTimeMillis() < c29677ab.m119467O()) {
            log.mo117457b("NBSAgent disable !");
            Log.d("TingYun", "disable:true");
            return;
        }
        Log.d("TingYun", "disable:false");
        if (hitPercent()) {
            boolean zM119624b = C29682ag.m119624b(context);
            C29705p.f112228q = !zM119624b ? 1 : 0;
            if (!zM119624b && TextUtils.isEmpty(C29293b.m117884a().m117895e())) {
                log.mo117454a("is not main process!  is not deviceId !  NBSAgent not start!");
                return;
            }
            if (onlyMainProcess && !zM119624b) {
                log.mo117454a("is not main process! NBSAgent not start!");
                return;
            }
            if (isFilter()) {
                log.mo117461e("because os version is below 23, skip run sdk with sm encrypt");
                closeSDK(context);
                return;
            }
            log.mo117457b("NBSAgent start.");
            timingLogger.addSplit("setLog");
            if (!isInstrumented()) {
                log.mo117457b("NBSAgent not enabled.");
                return;
            }
            log.mo117457b("NBSAgent enabled.");
            log.mo117457b(MessageFormat.format("NBSAgent V{0}", NBSAgent.getVersion()));
            C29705p.m119822v().m119947k(this.ssl);
            if (C29705p.m119822v().m119841S() <= 0) {
                C29705p.m119822v().m119902b(TimeUnit.SECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS));
            }
            if (!C29293b.m117884a().m117896f()) {
                log.mo117457b("Application inject code failed，please contact tingyun for tech support");
                C29293b.m117884a().m117890b(context);
            }
            if (C29705p.m119822v().m119884ai()) {
                Logger.debug(TAG, "begin initLogTrack in start");
                NBSLogger.initLogTrack(C29705p.m119822v().m119833K(), C29574b.m118919a());
            }
            if (C29682ag.m119634c(context)) {
                log.mo117457b("Android app is debugMode !");
                setStartOption(131071, true);
            }
            setStartOption(4, true);
            if (C29705p.m119822v().m119948k()) {
                C29705p.m119822v().m119845W();
            }
            NBSAndroidAgentImpl nBSAndroidAgentImpl = new NBSAndroidAgentImpl(context);
            NBSAgent.setImpl(nBSAndroidAgentImpl);
            C29705p.m119822v().m119899ay();
            if ((C29705p.m119822v().m119868aE().m119992a() || C29705p.m119822v().m119868aE().m119996c()) && C29705p.f112228q == 0) {
                log.mo117454a("begin init battery module");
                C29381d.m118287a().m118289a(C29705p.m119822v().m119833K(), log, 0, C29705p.m119822v().m119871aH());
            }
            if (this.crashReportEnabled) {
                enableCrashReporting(context);
                if (C29430b.m118455a().m118468h() && C29705p.m119822v().m119880ae()) {
                    NativeCrashInterface.initNativeCrash();
                    C29245h.m117490q("NativeCrashInterface.initNativeCrash :  true  !");
                }
            }
            nBSAndroidAgentImpl.m119262a(context);
            this.apmIsRunning = true;
            timingLogger.addSplit("instrument");
            timingLogger.dumpToLog();
        }
    }

    @Deprecated
    public synchronized void startInApplication(Context context) {
        log.mo117454a("NBSAgent starts at application! ");
        start(context);
    }

    private void closeSDK(Context context) {
        try {
            C29692c c29692c = new C29692c(context);
            C29677ab c29677ab = new C29677ab(context);
            C29705p.m119822v().m119915d(false);
            c29677ab.m119482b(c29692c.m119745b());
            c29677ab.m119471a(0);
        } catch (Throwable th2) {
            Logger.error(TAG, "close sdk error", th2);
        }
    }

    private static void configCrossApplicationInfo(Map<String, String> map, NBSTransactionState nBSTransactionState) {
        String str = "";
        if (map != null) {
            try {
                if (map.size() != 0) {
                    if (map.containsKey(C29705p.f112232u)) {
                        nBSTransactionState.setAppData(map.get(C29705p.f112232u));
                    }
                    if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
                        if (map.get(C29705p.f112235x) != null) {
                            str = map.get(C29705p.f112235x);
                        }
                        nBSTransactionState.setAppDataNew(str);
                        return;
                    }
                    return;
                }
            } catch (Throwable th2) {
                C29245h.m117475c("configCrossApplicationInfo has an error : ", th2);
                return;
            }
        }
        log.mo117454a("configCrossApplicationInfo responseHeader is null");
        if (C29705p.m119822v().m119887al() && C29705p.m119822v().m119844V()) {
            nBSTransactionState.setAppDataNew("");
        }
    }

    public static void enable() {
        try {
            new C29677ab(C29705p.m119822v().m119833K()).m119496e(0L);
            Log.d("TingYun", "enable!");
        } catch (Throwable unused) {
        }
    }

    public static Map<String, String> getApmsHeaderToRequest() {
        HashMap map = new HashMap();
        try {
            if (C29705p.m119822v().m119905b()) {
                try {
                    String strM119895au = C29705p.m119822v().m119895au();
                    JSONArray jSONArrayM119849a = C29705p.m119822v().m119849a();
                    for (int i11 = 0; i11 < jSONArrayM119849a.length() && i11 < 10; i11++) {
                        String string = jSONArrayM119849a.getString(i11);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, strM119895au);
                        }
                    }
                } catch (Throwable th2) {
                    log.mo117455a("getapms error", th2);
                }
            }
        } catch (Throwable th3) {
            C29245h.m117475c("getApmsHeaderToRequest has an error : ", th3);
        }
        return map;
    }

    public static Map<String, String> getExtraHeaderToRequest() {
        HashMap map = new HashMap();
        try {
            if (!C29705p.m119822v().m119887al()) {
                log.mo117454a("getExtraHeaderToRequest cross app enabled is false");
                return map;
            }
            if (!TextUtils.isEmpty(C29705p.m119822v().m119890ao())) {
                map.put(C29705p.f112233v, C29705p.m119822v().m119890ao());
            }
            if (C29705p.m119822v().m119892aq() && !TextUtils.isEmpty(C29705p.m119822v().m119891ap())) {
                map.put(C29705p.f112234w, C29705p.m119822v().m119891ap());
            }
            return map;
        } catch (Throwable th2) {
            C29245h.m117475c("getExtraHeaderToRequest has an error : ", th2);
            return map;
        }
    }

    public static Map<String, Boolean> getSwitchConfig() {
        HashMap map = new HashMap();
        try {
            map.put("enabled", Boolean.valueOf(C29705p.m119822v().m119952l()));
            map.put("crashReporting", Boolean.valueOf(C29705p.m119822v().m119879ad()));
            map.put("webRequest", Boolean.valueOf(C29705p.m119822v().m119846X()));
            map.put("action", Boolean.valueOf(C29705p.m119822v().m119876aa()));
            map.put("ui", Boolean.valueOf(C29705p.m119822v().m119883ah()));
            map.put("logLevel", Boolean.FALSE);
            return map;
        } catch (Throwable th2) {
            Logger.error(TAG, "getSwitchConfig  error", th2);
            return map;
        }
    }

    public static String getTingyunDeviceId() {
        try {
            return new C29677ab(C29705p.m119822v().m119833K()).m119523o();
        } catch (Throwable unused) {
            Log.i("TingYun", "获取 TingyunDeviceId 方法出错 , 需要查看一下gradle是否有apply newlens, 是否有初始化了听云SDK...");
            return "";
        }
    }

    public static void leaveBreadcrumb(String str) {
        try {
            if (Harvest.addActionAndInteraction(C29705p.f112237z + str) && C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" leaveBreadcrumb = " + str);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" leaveBreadcrumb has an error ", th2);
        }
    }

    public static void reportErrorWeb(String str, Map<String, Object> map, String str2, int i11) {
        try {
            reportErrorWebInner(str, map, str2, i11, "com.facebook.react.JavaScript");
        } catch (Throwable th2) {
            C29245h.m117475c("reportErrorWeb has an error : ", th2);
        }
    }

    private static void reportErrorWebInner(String str, Map<String, Object> map, String str2, int i11, String str3) {
        log.mo117454a("reportErrorWeb messge:" + str + ", errorStackTrace:" + str2 + ", type:" + i11);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            log.mo117454a("reportErrorWeb");
            if (C29430b.m118455a().m118467g()) {
                log.mo117454a("NBSGlobalSettings.getInstance().isUserAction_Enable() is true");
                C29215a.m117250c().m117254a(new C29218d.a().m117285a(str).m117286a(str2, str3).m117288a(map).m117291b(i11).m117282a(3).m117290b().m117289a());
                if (C29705p.m119822v().m119948k()) {
                    C29245h.m117488o("reportErrorType type = " + i11 + "\n message = " + str + "\nmetaData = " + C29682ag.m119584a(map).toString() + "\nerrorStackTrace = " + str2);
                }
            }
        } catch (Throwable th2) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            log.mo117455a("error happened in reportError(String message, Exception e, Map<String, Object> metaData)", th2);
        }
    }

    public static List<String> retriveResponseHeader() {
        ArrayList arrayList = new ArrayList();
        try {
            if (!C29705p.m119822v().m119887al()) {
                log.mo117454a("retriveResponseHeader cross app enabled is false");
                return arrayList;
            }
            arrayList.add(C29705p.f112232u);
            if (C29705p.m119822v().m119892aq()) {
                arrayList.add(C29705p.f112235x);
            }
            return arrayList;
        } catch (Throwable th2) {
            C29245h.m117475c("retriveResponseHeader has an error : ", th2);
            return arrayList;
        }
    }

    public static NBSAppAgent setLicenseKey(String str) {
        NBSAppAgent nBSAppAgent;
        synchronized (NBSAppAgent.class) {
            try {
                if (appAgent == null) {
                    appAgent = new NBSAppAgent(str);
                }
                nBSAppAgent = appAgent;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nBSAppAgent;
    }

    public static void setLogging(String str) {
        if (str == null) {
            return;
        }
        C29229i.f110255a = str;
    }

    public static void setNetworkThreshold(long j11) {
        if (j11 < 0) {
            return;
        }
        C29705p.f112218a = (int) j11;
    }

    public static void setPageLoadingEndTime(Class cls) {
        if (cls == null) {
            return;
        }
        try {
            C29111b.f109797a.m116825a(System.currentTimeMillis(), cls.getName());
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setPageLoadingEndTime className = " + cls);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" setPageLoadingEndTime has an error ", th2);
        }
    }

    public static void setRequestBodyCallback(INBSNetworkBody iNBSNetworkBody) {
        if (iNBSNetworkBody == null) {
            return;
        }
        try {
            NBSNetworkCallbackManager.instance.setRequestBodyCallback(iNBSNetworkBody);
        } catch (Throwable th2) {
            Logger.error(TAG, "setRequestBodyCallback", th2);
        }
    }

    public static void setRequestHeaderCallback(INBSNetworkHeader iNBSNetworkHeader) {
        if (iNBSNetworkHeader == null) {
            return;
        }
        try {
            NBSNetworkCallbackManager.instance.setRequestHeaderCallback(iNBSNetworkHeader);
        } catch (Throwable th2) {
            Logger.error(TAG, "setRequestHeaderCallback", th2);
        }
    }

    public static void setResponseBodyCallback(INBSNetworkBody iNBSNetworkBody) {
        if (iNBSNetworkBody == null) {
            return;
        }
        try {
            NBSNetworkCallbackManager.instance.setRespBodyCallback(iNBSNetworkBody);
        } catch (Throwable th2) {
            Logger.error(TAG, "setResponseBodyCallback", th2);
        }
    }

    public static void setResponseHeaderCallback(INBSNetworkHeader iNBSNetworkHeader) {
        if (iNBSNetworkHeader == null) {
            return;
        }
        try {
            NBSNetworkCallbackManager.instance.setRespHeaderCallback(iNBSNetworkHeader);
        } catch (Throwable th2) {
            Logger.error(TAG, "setResponseHeaderCallback", th2);
        }
    }

    private NBSAppAgent setStartOption(int i11, boolean z11) {
        try {
            C29705p.m119822v().m119852a(i11, z11);
            return this;
        } catch (Throwable th2) {
            C29245h.m117475c("setStartOption has an error : ", th2);
            return this;
        }
    }

    public static void setUserIdentifier(String str) {
        try {
            if (str == null) {
                if (C29705p.m119822v().m119948k()) {
                    C29245h.m117488o(" setUserIdentifier = " + ((Object) null));
                    return;
                }
                return;
            }
            if (str.length() > 256) {
                str = str.substring(0, 256);
                log.mo117454a(" userId must be m than 0,less than 64 ,remove it ");
            }
            C29705p.m119822v().m119928g(str);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setUserIdentifier = " + str);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" setUserIdentifier has an error ", th2);
        }
    }

    public static void setViewContent(View view, String str) {
        if (str == null || view == null) {
            return;
        }
        try {
            view.setTag(C29104R.string.view_attached_content, C29713x.m120068a(str, 128));
        } catch (Throwable th2) {
            Logger.error(TAG, "error set view content", th2);
        }
    }

    public static void setViewId(View view, String str) {
        try {
            setViewTag(view, C29104R.string.view_attached_id, str);
        } catch (Throwable th2) {
            Logger.error(TAG, "setViewId error", th2);
        }
    }

    public static void setWebviewProgressControlVol(int i11) {
        try {
            NBSWebChromeX5Client.progressControl = i11;
            NBSWebChromeClient.progressControl = i11;
        } catch (Throwable th2) {
            Logger.error(TAG, "setWebviewProgressControlVol  error", th2);
        }
    }

    public static ISpan startSpan(String str, String str2) {
        try {
            return startTransaction(str, str2, "", SpanType.TYPE_SPAN);
        } catch (Throwable th2) {
            Logger.error(TAG, "startSpan  error", th2);
            return new NullSpan();
        }
    }

    public static void startWebRequestTiming(Map<String, Object> map) {
        if (map != null) {
            try {
                String str = (String) map.get("requestTag");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                NBSTransactionState nBSTransactionState = new NBSTransactionState();
                nBSTransactionState.setUrl((String) map.get("url"));
                nBSTransactionState.resetStartTimeStamp(((Long) map.get(AnalyticsConfig.RTD_START_TIME)).longValue());
                webTimings.put(str, nBSTransactionState);
            } catch (Throwable th2) {
                C29245h.m117475c(" reportError has an error ", th2);
            }
        }
    }

    public static void stopWebRequestTiming(Map<String, Object> map, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4) {
        NBSTransactionState nBSTransactionState;
        if (map == null) {
            return;
        }
        try {
            String str = (String) map.get("requestTag");
            if (TextUtils.isEmpty(str) || (nBSTransactionState = webTimings.get(str)) == null) {
                return;
            }
            if (map4 != null && map4.size() > 0) {
                Iterator<Map.Entry<String, String>> it = map4.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    if (next != null) {
                        nBSTransactionState.setUUid(next.getValue());
                        break;
                    }
                }
            }
            if (map3 != null) {
                nBSTransactionState.getApmsList().putAll(map3);
            }
            configCrossApplicationInfo(map2, nBSTransactionState);
            int iIntValue = ((Integer) map.get(BaseMonitor.COUNT_POINT_DNS)).intValue();
            if (iIntValue >= 0) {
                nBSTransactionState.setDnsElapse(iIntValue);
            }
            nBSTransactionState.setIpAddress(map.get(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP) == null ? "" : (String) map.get(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP));
            nBSTransactionState.setStatusCode(map.get("responseCode") == null ? 0 : ((Integer) map.get("responseCode")).intValue());
            nBSTransactionState.endWithEndTimeStamp(map.get("endTime") == null ? 0L : ((Long) map.get("endTime")).longValue());
            if (nBSTransactionState.isError()) {
                nBSTransactionState.setErrorDataInfo("", new HashMap(), "");
            }
            C29318c c29318c = new C29318c(nBSTransactionState);
            if (nBSTransactionState.isError()) {
                c29318c.m118021a("");
            }
            C29680ae.m119551a(c29318c);
            webTimings.remove(str);
        } catch (Throwable th2) {
            C29245h.m117475c(" reportError has an error ", th2);
        }
    }

    public NBSAppAgent enableLogging(boolean z11) {
        C29705p.f112229r = z11;
        return this;
    }

    public NBSAppAgent enableNetworkContentRecord(boolean z11) {
        NBSNetworkCallbackManager.instance.setEnableNetworkContentRecord(z11);
        return this;
    }

    public boolean isSslEnabled() {
        return this.ssl;
    }

    public NBSAppAgent setChannelID(String str) {
        try {
            ApplicationInformation.customSetChannelId = str == null ? "" : str;
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setChannelID channelID = " + str);
            }
            return this;
        } catch (Throwable th2) {
            C29245h.m117475c("setChannelID has an error : ", th2);
            return this;
        }
    }

    @Deprecated
    public NBSAppAgent setDefaultCert(boolean z11) {
        try {
            HarvestConnection.IsCertEnabled = z11;
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "setDefaultCert  error", th2);
            return this;
        }
    }

    public NBSAppAgent setHttpEnabled(boolean z11) {
        this.ssl = !z11;
        return this;
    }

    public NBSAppAgent setMultiRedirectHost(String[] strArr) {
        if (strArr != null) {
            try {
                if (strArr.length != 0) {
                    HarvestConnection.redirectHostList = strArr;
                    HarvestConnection.redirectHost = strArr[0];
                    return this;
                }
            } catch (Throwable th2) {
                Logger.error(TAG, "setMultiRedirectHost  error", th2);
                return this;
            }
        }
        log.mo117457b("setMultiRedirectHost error");
        return this;
    }

    public NBSAppAgent setOkhttpTcpListener(boolean z11) {
        C29544d.f111527b = z11;
        return this;
    }

    @Deprecated
    public NBSAppAgent withAnrEnabled(boolean z11) {
        this.anrReportEnabled = z11;
        return this;
    }

    public NBSAppAgent withApmTraceIdLength(int i11) {
        if (i11 >= 8 && i11 <= 32) {
            return this;
        }
        log.mo117454a("apmTraceIdLength length must bigger than 8,less or equals 32");
        return this;
    }

    public NBSAppAgent withCrashReportEnabled(boolean z11) {
        this.crashReportEnabled = z11;
        return this;
    }

    public NBSAppAgent withOnlyMainProcEnabled(boolean z11) {
        onlyMainProcess = z11;
        return this;
    }

    public NBSAppAgent withSampleRatio(int i11) {
        this.ratio = i11;
        return this;
    }

    public static void beginTracer(String str) {
        try {
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" beginTracer  = " + str);
            }
            CustomTracer.beginTracer(C29682ag.m119615b(), str);
        } catch (Throwable th2) {
            C29245h.m117475c(" beginTracer has an error ", th2);
        }
    }

    private void checkAppStartType(C29677ab c29677ab, Context context) {
        try {
            int iM119745b = C29295d.m117904a(context).m117912c().m119745b();
            C29705p.m119822v().m119901b(iM119745b);
            if (C29682ag.m119623b(c29677ab.m119499f(), iM119745b)) {
                C29297f.f110663a.m117914a(C29297f.a.FIRST_RUN);
                List<InterfaceC29110a> listM116824a = C29111b.f109797a.m116824a();
                if (listM116824a.size() > 0) {
                    for (int i11 = 0; i11 < listM116824a.size(); i11++) {
                        try {
                            InterfaceC29110a interfaceC29110a = listM116824a.get(i11);
                            if (interfaceC29110a instanceof C29298g) {
                                C29298g c29298g = (C29298g) interfaceC29110a;
                                if (c29298g.m117935d() == C29297f.a.COLD_RUN.m117920a()) {
                                    c29298g.m117932a(C29297f.a.FIRST_RUN.m117920a());
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
            c29677ab.m119482b(iM119745b);
        } catch (Throwable unused2) {
        }
    }

    public static void customActionEnd(String str, String str2, Map<String, Object> map) {
        try {
            if (TextUtils.isEmpty(str)) {
                Log.i("NBSAgent", "actionName 为空 , 自定义action失效.");
            } else if (C29705p.m119822v().m119883ah()) {
                C29254d.m117562a(str, str2, map);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("customActionEnd has an error : ", th2);
        }
    }

    public static void customActionStart(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                Log.i("NBSAgent", "actionName 为空 , 自定义action失效.");
            } else if (C29705p.m119822v().m119883ah()) {
                C29254d.m117561a(str);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("customActionStart has an error : ", th2);
        }
    }

    public static void customLogInvokeStackTrace(int i11) {
        try {
            NBSLogger.customLogInvokeStackTrace(i11);
        } catch (Throwable th2) {
            Logger.error(TAG, "error customLogInvokeStackTrace", th2);
        }
    }

    public static void debugLog(String str, String str2) {
        try {
            NBSLogger.logDebug(str, str2);
        } catch (Throwable th2) {
            Logger.error(TAG, "debug log error", th2);
        }
    }

    public static void disable() {
        try {
            Harvest.getInstance().disableSdk(TimeUnit.DAYS.toMillis(36500L));
            Log.d("TingYun", "disable!");
        } catch (Throwable unused) {
        }
    }

    private static void disableLog() {
        try {
            C29705p.m119822v().m119969r(false);
            new C29677ab(C29705p.m119822v().m119833K()).m119485b(false);
            Log.d("TingYun", "disableLog!");
        } catch (Throwable unused) {
        }
    }

    public static void disableTimeUnit(TimeUnit timeUnit, long j11) {
        try {
            long millis = timeUnit.toMillis(j11);
            if (j11 <= 0) {
                millis = TimeUnit.DAYS.toMillis(1L);
            }
            TimeUnit timeUnit2 = TimeUnit.DAYS;
            if (millis > timeUnit2.toMillis(30L)) {
                millis = timeUnit2.toMillis(30L);
            }
            Harvest.getInstance().disableSdk(millis);
            Log.d("TingYun", "disableTimeUnit,disable time:" + millis + NBSSpanMetricUnit.Millisecond);
        } catch (Throwable unused) {
        }
    }

    private static void disableUpload() {
        try {
            C29705p.m119822v().m119966q(false);
            new C29677ab(C29705p.m119822v().m119833K()).m119490c(false);
            Log.d("TingYun", "disableUpload!");
        } catch (Throwable unused) {
        }
    }

    private static void disableUploadAndEnableLog() {
        disableUpload();
        enableLog();
    }

    private void enableCrashReporting(Context context) {
        try {
            C29227g.m117365a(context);
            C29224d.m117350a(C29227g.m117360a());
        } catch (Throwable th2) {
            C29245h.m117475c(" enableCrashReporting has an error ", th2);
        }
    }

    private static void enableLog() {
        try {
            C29705p.m119822v().m119969r(true);
            new C29677ab(C29705p.m119822v().m119833K()).m119485b(true);
            Log.d("TingYun", "enableLog!");
        } catch (Throwable unused) {
        }
    }

    private static void enableUpload() {
        try {
            C29705p.m119822v().m119966q(true);
            new C29677ab(C29705p.m119822v().m119833K()).m119490c(true);
            Log.d("TingYun", "enableUpload!");
        } catch (Throwable unused) {
        }
    }

    private static void enableUploadAndDisableLog() {
        enableUpload();
        disableLog();
    }

    public static void endTracer(String str) {
        try {
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" endTracer  = " + str);
            }
            CustomTracer.endTracer(C29682ag.m119615b(), str);
        } catch (Throwable th2) {
            C29245h.m117475c(" endTracer has an error ", th2);
        }
    }

    public static void enterAction(String str, int i11, String str2) {
        try {
            if (C29705p.m119822v().m119883ah()) {
                C29264n.m117663a(SlowStartState.ListenerActionType.Clicked, str, true, -1, Long.valueOf(str2).longValue(), i11);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("enterAction has an error : ", th2);
        }
    }

    public static void enterActionFlutter(String str, int i11, String str2) {
        try {
            if (C29705p.m119822v().m119883ah()) {
                C29264n.m117663a(SlowStartState.ListenerActionType.CustomAction, str, true, -1, Long.valueOf(str2).longValue(), i11);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("enterActionFlutter has an error : ", th2);
        }
    }

    public static void errorLog(String str, String str2) {
        try {
            NBSLogger.logError(str, str2);
        } catch (Throwable th2) {
            Logger.error(TAG, "error log error", th2);
        }
    }

    public static String getLastCrashUUID() {
        return C29682ag.m119672l();
    }

    public static String getSessionId() {
        try {
            return NBSBitmapBeansControl.getInstance().getSessionId();
        } catch (Throwable th2) {
            C29245h.m117475c("getSessionId has an error : ", th2);
            return "";
        }
    }

    public static void infoLog(String str, String str2) {
        try {
            NBSLogger.logInfo(str, str2);
        } catch (Throwable th2) {
            Logger.error(TAG, "info log error", th2);
        }
    }

    private static boolean isFilter() {
        if (C29705p.m119822v().f112239C && Build.VERSION.SDK_INT < 23) {
            log.mo117457b("you os version is below android6.0, skip run sdk");
            return true;
        }
        return false;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x006e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void leaveActionFlutterPage(int r2, java.lang.String r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.Object> r5) {
        /*
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L77
            long r0 = r3.longValue()     // Catch: java.lang.Throwable -> L77
            r3 = 0
            com.networkbench.agent.impl.data.a.m r2 = com.networkbench.agent.impl.data.p392a.C29264n.m117662a(r2, r0, r4, r3)     // Catch: java.lang.Throwable -> L77
            com.networkbench.agent.impl.data.p392a.C29264n.f110481b = r2     // Catch: java.lang.Throwable -> L77
            android.os.Looper r4 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L77
            android.os.Looper r5 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L77
            if (r4 != r5) goto L22
            com.networkbench.agent.impl.d.e r4 = com.networkbench.agent.impl.NBSAppAgent.log     // Catch: java.lang.Throwable -> L77
            java.lang.String r5 = "leaveActionFlutterPage happened in mainLooper"
            r4.mo117454a(r5)     // Catch: java.lang.Throwable -> L77
            goto L2a
        L22:
            com.networkbench.agent.impl.d.e r4 = com.networkbench.agent.impl.NBSAppAgent.log     // Catch: java.lang.Throwable -> L77
            java.lang.String r5 = "leaveActionFlutterPage happened not in mainLooper"
            r4.mo117454a(r5)     // Catch: java.lang.Throwable -> L77
        L2a:
            com.networkbench.agent.impl.d.e r4 = com.networkbench.agent.impl.NBSAppAgent.log     // Catch: java.lang.Throwable -> L6e
            java.lang.String r5 = "leaveActionFlutterPage add to data"
            r4.mo117454a(r5)     // Catch: java.lang.Throwable -> L6e
            com.networkbench.agent.impl.data.p392a.C29264n.f110481b = r3     // Catch: java.lang.Throwable -> L6e
            if (r2 == 0) goto L7e
            com.networkbench.agent.impl.data.d.d r3 = new com.networkbench.agent.impl.data.d.d     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = r2.f110468g     // Catch: java.lang.Throwable -> L6e
            r5 = 0
            r3.<init>(r5, r4, r2)     // Catch: java.lang.Throwable -> L6e
            boolean r2 = r3.m117748f()     // Catch: java.lang.Throwable -> L6e
            if (r2 != 0) goto L67
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6e
            r2.<init>()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = "add leaveActionFlutterPage data in harvest data pageData: "
            r2.append(r4)     // Catch: java.lang.Throwable -> L6e
            com.networkbench.com.google.gson.JsonElement r4 = r3.asJson()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L6e
            r2.append(r4)     // Catch: java.lang.Throwable -> L6e
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L6e
            com.networkbench.agent.impl.p391d.C29245h.m117484k(r2)     // Catch: java.lang.Throwable -> L6e
            com.networkbench.agent.impl.data.d.g r2 = com.networkbench.agent.impl.harvest.HarvestData.successPageDatas     // Catch: java.lang.Throwable -> L6e
            r2.mo117699a(r3)     // Catch: java.lang.Throwable -> L6e
            goto L7e
        L67:
            java.lang.String r2 = "not add data in harvest data because crossTheBorder is true"
            com.networkbench.agent.impl.p391d.C29245h.m117484k(r2)     // Catch: java.lang.Throwable -> L6e
            goto L7e
        L6e:
            com.networkbench.agent.impl.d.e r2 = com.networkbench.agent.impl.NBSAppAgent.log     // Catch: java.lang.Throwable -> L77
            java.lang.String r3 = "thread execute error"
            r2.mo117460d(r3)     // Catch: java.lang.Throwable -> L77
            goto L7e
        L77:
            r2 = move-exception
            java.lang.String r3 = "leaveActionFlutterPage has an error : "
            com.networkbench.agent.impl.p391d.C29245h.m117475c(r3, r2)
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.networkbench.agent.impl.NBSAppAgent.leaveActionFlutterPage(int, java.lang.String, java.lang.String, java.util.Map):void");
    }

    public static void maskClass(Class cls) {
        try {
            NBSScreenRecordControl.getInstance().maskViewByClass(cls);
        } catch (Throwable th2) {
            Logger.error(TAG, "maskViewByClass has an error : ", th2);
        }
    }

    public static void maskRegion(Rect rect) {
        try {
            NBSScreenRecordControl.getInstance().maskSensitiveRegion(rect);
        } catch (Throwable th2) {
            C29245h.m117475c("maskSensitiveRegion has an error : ", th2);
        }
    }

    public static void maskScreens(String str) {
        try {
            NBSScreenRecordControl.getInstance().maskPageByName(str);
        } catch (Throwable th2) {
            Logger.error(TAG, "maskPageByName has an error : ", th2);
        }
    }

    public static void maskSensitiveRegion(Rect rect) {
        try {
            NBSScreenRecordControl.getInstance().maskSensitiveRegion(rect);
        } catch (Throwable th2) {
            C29245h.m117475c("maskSensitiveRegion has an error : ", th2);
        }
    }

    public static void maskView(View view) {
        try {
            NBSScreenRecordControl.getInstance().maskSensitiveRegion(view);
        } catch (Throwable th2) {
            C29245h.m117475c("maskSensitiveRegion has an error : ", th2);
        }
    }

    public static void maskViewId(String str) {
        try {
            NBSScreenRecordControl.getInstance().maskViewByTag(str);
        } catch (Throwable th2) {
            Logger.error(TAG, "maskViewById has an error : ", th2);
        }
    }

    public static void pauseVideoReplay() {
        try {
            NBSScreenRecordControl.getInstance().pauseScreenRecord();
        } catch (Throwable th2) {
            Logger.error(TAG, "pauseScreenRecord", th2);
        }
    }

    public static void reportErrorFlutter(String str, Map<String, Object> map, String str2, int i11) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            log.mo117454a("reportErrorFlutter messge:" + str + ", errorStackTrace:" + str2 + ", type:" + i11);
            reportErrorWebInner(str, map, str2, i11, "flutter");
        } catch (Throwable th2) {
            C29245h.m117475c("reportErrorFlutter has an error : ", th2);
        }
    }

    private static void reportErrorType(String str, Exception exc, Map<String, Object> map, int i11) {
        try {
            if (onlyMainProcess && !C29682ag.m119624b(C29227g.f110248a)) {
                log.mo117454a("非主进程不采集自定义崩溃数据...");
                if (C29705p.m119822v().m119948k()) {
                    C29245h.m117473b("非主进程不采集自定义崩溃数据...", new Object[0]);
                    return;
                }
                return;
            }
            if (C29430b.m118455a().m118467g()) {
                log.mo117454a("reportErrorType");
                C29215a.m117250c().m117254a(new C29218d.a().m117285a(str).m117287a(exc).m117288a(map).m117291b(i11).m117282a(2).m117290b().m117289a());
                if (C29705p.m119822v().m119948k()) {
                    C29245h.m117472b("reportErrorType type = " + i11 + "\n message = " + str + "\nmetaData = " + C29682ag.m119584a(map).toString(), exc);
                }
            }
        } catch (Throwable th2) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            C29245h.m117475c(" reportError has an error ", th2);
        }
    }

    public static void reportEvent(String str, Map<String, Object> map) {
        try {
            if (!C29705p.m119822v().m119952l() || C29713x.m120074c(str)) {
                return;
            }
            HarvestData.getSpanDatas().addEvent(new Event(str, 4, map));
        } catch (Throwable th2) {
            C29245h.m117475c("reportEvent has an error : ", th2);
        }
    }

    public static void resumeVideoReplay() {
        try {
            NBSScreenRecordControl.getInstance().resumeScreenRecord();
        } catch (Throwable th2) {
            Logger.error(TAG, "resumeScreenRecord", th2);
        }
    }

    public static void setAgentErrorEventFeedBack(TingyunErrorEventFeedBack tingyunErrorEventFeedBack) {
        try {
            C29227g.m117360a().m117372a(tingyunErrorEventFeedBack);
        } catch (Throwable th2) {
            Logger.error(TAG, "setAgentErrorEventFeedBack  error", th2);
        }
    }

    public static void setBusinessLine(String str, String str2) {
        try {
            C29705p.m119822v().m119859a(ConfigurationName.dataTagKey, str2);
        } catch (Throwable th2) {
            Logger.error(TAG, "setBusinessLine  error", th2);
        }
    }

    public static void setCellCollectEnabled(boolean z11) {
        C29568c.m118887a(z11);
    }

    public static void setCustomOnResumeEndIns(String str) {
        try {
            C29293b.m117884a().m117893c(System.currentTimeMillis());
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setCustomOnResumeEndIns className = " + str);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" setCustomOnResumeEndIns has an error ", th2);
        }
    }

    public static void setCustomPageName(String str) {
        try {
            NBSAppInstrumentation.setCustomPageName(str);
            NBSFragmentSession.custPageName = str;
        } catch (Throwable th2) {
            C29245h.m117475c(" setCustomPageName has an error ", th2);
        }
    }

    public static void setDataTypeCallBack(int i11, TingyunAnomalousDataFeedBack tingyunAnomalousDataFeedBack) {
        try {
            AnomalousCallBackControl.getInstance().setAnomalousDataFeedBack(i11, tingyunAnomalousDataFeedBack);
        } catch (Throwable th2) {
            Logger.error(TAG, "setDataTypeCallBack  error", th2);
        }
    }

    public static void setErrorIdGenerateBlock(TingyunErrorIdGenerateBlock tingyunErrorIdGenerateBlock) {
        try {
            AnomalousCallBackControl.getInstance().setErrorIdGenerateBlock(tingyunErrorIdGenerateBlock);
        } catch (Throwable th2) {
            Logger.error(TAG, "setErrorIdGenerateBlock  error", th2);
        }
    }

    public static void setLatLng(double d11, double d12) {
        try {
            C29705p.m119822v().m119850a(d11, d12);
        } catch (Throwable th2) {
            Logger.error(TAG, "setLatLng  error", th2);
        }
    }

    public static void setLogEnable(boolean z11) {
        C29705p.m119822v().m119910c(z11);
    }

    public static void setLogging(int i11, String str) {
        if (str == null || i11 <= 0) {
            return;
        }
        C29229i.f110256b = i11;
        C29229i.f110255a = str;
    }

    public static void setOaidData(String str) {
        try {
            C29705p.m119822v().m119909c(str);
        } catch (Throwable th2) {
            Logger.error(TAG, "setOaidData  error", th2);
        }
    }

    public static void setPrivacyDataBlackList(List<Object> list) {
        try {
            C29329a.m118049a().m118051a(list);
        } catch (Throwable unused) {
        }
    }

    public static void setSessionIdleTime(int i11) {
        try {
            NBSBitmapBeansControl.getInstance().setSessionIdleTime(i11);
        } catch (Throwable th2) {
            C29245h.m117475c("setSessionIdleTime has an error : ", th2);
        }
    }

    public static void setUserCrashMessage(String str, String str2) {
        try {
            C29225e.m117357a(str, str2);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setUserCrashMessage key = " + str + "    ----value = " + str2);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" setUserCrashMessage has an error ", th2);
        }
    }

    public static void setUserProfile(String str, String str2, Long l11, String str3, String str4, Map<String, Object> map) {
        try {
            C29538f.m118798a().m118799a(str, str2, l11, str3, str4, map);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" setUserProfile userID = " + str + "\n userName " + str2 + "\n signupTime " + l11 + "\n provice " + str3 + "\n city " + str4 + "\n Map " + C29682ag.m119584a(map).toString());
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" setUserProfile has an error ", th2);
        }
    }

    private static void setViewTag(View view, int i11, String str) {
        if (str == null || view == null || i11 <= 0) {
            return;
        }
        try {
            view.setTag(i11, C29713x.m120068a(str, 128));
        } catch (Throwable th2) {
            Logger.error(TAG, "setViewTag error", th2);
        }
    }

    public static void standbyEventActionEnd(String str) {
        try {
            if (C29705p.m119822v().m119883ah() && Harvest.isInitialized()) {
                C29261k.m117639b(str);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "standbyEventActionEnd  error", th2);
        }
    }

    public static void standbyEventActionStart(String str) {
        try {
            if (C29705p.m119822v().m119883ah() && Harvest.isInitialized()) {
                C29261k.m117638a(str);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "standbyEventActionStart  error", th2);
        }
    }

    private static void startNextSession(String str) {
        try {
            NBSBitmapBeansControl.getInstance().startNextSession(str);
        } catch (Throwable th2) {
            C29245h.m117475c("startNextSession has an error : ", th2);
        }
    }

    public static void startVideoReplay() {
        try {
            NBSScreenRecordControl.getInstance().startScreenRecord();
        } catch (Throwable th2) {
            Logger.error(TAG, "startScreenRecord", th2);
        }
    }

    private static void stopVideoReplay() {
        try {
            NBSScreenRecordControl.getInstance().stopScreenRecord();
        } catch (Throwable th2) {
            Logger.error(TAG, "stopScreenRecord", th2);
        }
    }

    public static void unMaskClass(Class cls) {
        try {
            NBSScreenRecordControl.getInstance().unMaskViewByClass(cls);
        } catch (Throwable th2) {
            Logger.error(TAG, "unMaskViewByClass has an error : ", th2);
        }
    }

    public static void unMaskRegion(Rect rect) {
        try {
            NBSScreenRecordControl.getInstance().unMaskSensitiveRegion(rect);
        } catch (Throwable th2) {
            C29245h.m117475c("unMaskSensitiveRegion has an error : ", th2);
        }
    }

    public static void unMaskScreens(String str) {
        try {
            NBSScreenRecordControl.getInstance().unMaskPageByName(str);
        } catch (Throwable th2) {
            Logger.error(TAG, "unMaskPageByName has an error : ", th2);
        }
    }

    public static void unMaskSensitiveRegion(Rect rect) {
        try {
            NBSScreenRecordControl.getInstance().unMaskSensitiveRegion(rect);
        } catch (Throwable th2) {
            C29245h.m117475c("unMaskSensitiveRegion has an error : ", th2);
        }
    }

    public static void unMaskView(View view) {
        try {
            NBSScreenRecordControl.getInstance().unMaskSensitiveRegion(view);
        } catch (Throwable th2) {
            C29245h.m117475c("unMaskSensitiveRegion has an error : ", th2);
        }
    }

    public static void unMaskViewId(String str) {
        try {
            NBSScreenRecordControl.getInstance().unMaskViewByTag(str);
        } catch (Throwable th2) {
            Logger.error(TAG, "unMaskViewById has an error : ", th2);
        }
    }

    public static void warningLog(String str, String str2) {
        try {
            NBSLogger.logWaring(str, str2);
        } catch (Throwable th2) {
            Logger.error(TAG, "warning log error", th2);
        }
    }

    public NBSAppAgent closeLogForUpdateHint() {
        C29705p.m119822v().f112238A = false;
        return this;
    }

    public NBSAppAgent encryptionRequired(boolean z11) {
        C29705p.m119822v().f112239C = z11;
        return this;
    }

    public NBSAppAgent isCustomAppStart(boolean z11) {
        try {
            C29293b.m117884a().m117891b(z11);
            return this;
        } catch (Throwable th2) {
            C29245h.m117475c(" isCustomAppStart has an error ", th2);
            return this;
        }
    }

    public NBSAppAgent isHarmonyOs(boolean z11) {
        try {
            C29705p.m119822v().f112305e = z11;
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "isHarmonyOs  error", th2);
            return this;
        }
    }

    public NBSAppAgent isHookWebChromeClient(boolean z11) {
        try {
            C29705p.m119822v().m119935h(z11);
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "isHookWebChromeClient  error", th2);
            return this;
        }
    }

    public NBSAppAgent isOperatorCollect(boolean z11) {
        try {
            C29705p.m119822v().m119962p(z11);
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "isOperatorCollect  error", th2);
            return this;
        }
    }

    public NBSAppAgent setIngoreScheme(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            schemeIgnore = str;
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "setIngoreScheme  error", th2);
            return this;
        }
    }

    public NBSAppAgent setOkhttpResponseBodyFilter(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                C29544d.f111528c.add(str);
                return this;
            }
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "setOkhttpResponseBodyFilter  error", th2);
            return this;
        }
    }

    public NBSAppAgent setProxy(String str, int i11) {
        if (TextUtils.isEmpty(str)) {
            return this;
        }
        InitUrlConnection.proxy = str;
        InitUrlConnection.port = i11;
        return this;
    }

    public NBSAppAgent setRequestIdHeader(String str) {
        if (TextUtils.isEmpty(str)) {
            log.mo117461e("setRequestIdHeader is empty or null");
            return this;
        }
        C29705p.m119822v().f112308h = str;
        return this;
    }

    public NBSAppAgent setVersionName(String str) {
        try {
            C29705p.m119822v().f112310j = str;
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o("setVersionName  : versionName = " + str);
                return this;
            }
            return this;
        } catch (Throwable th2) {
            Logger.error(TAG, "setVersionName  error", th2);
            return this;
        }
    }

    public static void leaveAction(int i11, String str, String str2, Map<String, Object> map) {
        try {
            if (C29705p.m119822v().m119883ah()) {
                C29264n.m117662a(i11, Long.valueOf(str).longValue(), str2, map);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("leaveAction has an error : ", th2);
        }
    }

    private static ISpan startTransaction(String str, String str2, String str3, SpanType spanType) {
        if (!C29713x.m120074c(str) && !C29713x.m120074c(str2)) {
            if (!C29705p.m119822v().m119952l()) {
                return new NullSpan();
            }
            if (!C29705p.m119822v().m119892aq()) {
                return new NullSpan();
            }
            return new Transaction(str, str2, str3, spanType);
        }
        log.mo117460d("name or operation is empty, please check");
        return new NullSpan();
    }

    public static <T extends ComponentCallbacks> void setPageName(T t11, String str) {
        if (t11 == null || str == null) {
            return;
        }
        try {
            C29252b.f110375a.m117551a(t11.getClass().getName(), C29713x.m120068a(str, 128));
        } catch (Throwable th2) {
            Logger.error(TAG, "error setPageName", th2);
        }
    }

    private NBSAppAgent(String str) {
        try {
            C29705p.m119822v().m119934h(str);
        } catch (Throwable th2) {
            C29245h.m117475c("NBSAppAgent has an error : ", th2);
        }
    }

    @Deprecated
    public static void onEvent(String str) {
        try {
            C29534b.m118772b().m118775a(str, null, null);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o(" onEvent  = " + str);
            }
        } catch (Throwable th2) {
            C29245h.m117475c(" onEvent has an error ", th2);
        }
    }

    public static void reportError(String str, Map<String, Object> map) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            log.mo117454a("reportError(String message, Map<String, Object> metaData)");
            reportErrorType(str, new Exception(C29682ag.m119648e(2)), map, 1);
            if (C29705p.m119822v().m119948k()) {
                C29245h.m117488o("reportErrorType   message = " + str + "\nmetaData = " + C29682ag.m119584a(map).toString());
            }
        } catch (Throwable th2) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            C29245h.m117475c(" reportError has an error ", th2);
        }
    }

    public static void reportError(String str, AnomalousData anomalousData) {
        try {
            if (onlyMainProcess && !C29682ag.m119624b(C29227g.f110248a)) {
                log.mo117454a("非主进程不采集自定义崩溃数据...");
                if (C29705p.m119822v().m119948k()) {
                    C29245h.m117473b("非主进程不采集自定义崩溃数据...", new Object[0]);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(str)) {
                log.mo117454a("reportError : message == null or \"\"  return !");
                return;
            }
            if (anomalousData == null) {
                return;
            }
            try {
                if (C29430b.m118455a().m118467g()) {
                    log.mo117454a("reportErrorType");
                    C29215a.m117250c().m117254a(new C29218d.a().m117285a(str).m117283a(anomalousData).m117289a());
                    if (C29705p.m119822v().m119948k()) {
                        C29245h.m117488o("reportErrorType type = 2\n message = " + str + "\nmetaData = " + ((Object) null));
                    }
                }
            } catch (Throwable unused) {
                C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            }
        } catch (Throwable th2) {
            C29429a.m118448a().m118451a(C29429a.f111160a, 0, true);
            C29245h.m117475c("reportError has an error : ", th2);
        }
    }

    private NBSAppAgent withLoggingEnabled(boolean z11) {
        return this;
    }
}
