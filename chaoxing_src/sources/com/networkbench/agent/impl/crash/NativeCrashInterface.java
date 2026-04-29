package com.networkbench.agent.impl.crash;

import android.content.Context;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.crash.anomalous.AnomalousCallBackControl;
import com.networkbench.agent.impl.data.C29250a;
import com.networkbench.agent.impl.data.p392a.C29258h;
import com.networkbench.agent.impl.data.type.C29297f;
import com.networkbench.agent.impl.harvest.ScreenNameManager;
import com.networkbench.agent.impl.harvest.p408b.C29429a;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29677ab;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.C29709t;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.nbslens.nativecrashlib.NativeInterface;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NativeCrashInterface {
    private static InterfaceC29242e log = C29243f.m117462a();

    public static JsonArray getAppInfo() {
        return getAppInfo("2");
    }

    private static boolean isClassExist() {
        return true;
    }

    public static JsonArray getAppInfo(String str) {
        try {
            return C29709t.m120047c(str);
        } catch (Throwable th2) {
            log.mo117455a("getAppInfo error", th2);
            return new JsonArray();
        }
    }

    public static int getAppPhase() {
        return C29297f.f110663a.m117913a();
    }

    public static JsonObject getCustData() {
        return new C29250a(C29705p.m119822v(), getSessionId()).asJsonObject();
    }

    public static String getSystemLogs() {
        return C29705p.f112229r ? C29229i.m117383a() : "";
    }

    public static void storeCrashInfo(String str, String str2) throws InterruptedException {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("error storeCrashInfo params is null");
        }
        new C29230j(C29705p.m119822v().m119833K(), C29227g.f110249b).mo117377a(str, str2);
        try {
            if (C29705p.m119822v().m119870aG()) {
                NBSAppAgent.debugLog(str2, "TingyunSDK_crash");
            }
        } catch (Throwable th2) {
            C29245h.m117475c("storeCrashInfo debugLog has error", th2);
        }
        Iterator<InterfaceC29226f> it = C29224d.f110239a.iterator();
        while (it.hasNext()) {
            InterfaceC29226f next = it.next();
            if (next.isSpan()) {
                C29245h.m117494u("native storeCrashInfo listeners span   isSpan: " + next.isSpan());
                next.notifyCrash(null, null, System.currentTimeMillis());
            }
        }
        NBSApplicationStateMonitor.getInstance().saveSDKData();
        try {
            Thread.sleep(500L);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        try {
            if (isInitSuccess()) {
                return;
            }
            C29682ag.m119621b(0);
        } catch (Throwable unused2) {
            log.mo117461e("process error");
        }
    }

    public static void answerAnomalousCallBack(int i11, String str, JsonArray jsonArray, JsonArray jsonArray2) {
        AnomalousCallBackControl.getInstance().answerAnomalousCallBack(i11, str, jsonArray, jsonArray2);
    }

    @RequiresApi(api = 16)
    public static String getAddAppInfo() {
        return C29682ag.m119587a(C29705p.m119822v().m119833K(), true);
    }

    public static List<Map.Entry<Thread, StackTraceElement[]>> getAllStackTraces() {
        return C29682ag.m119653f(Thread.getAllStackTraces());
    }

    public static String getAppSoPath() {
        try {
            return C29705p.m119822v().m119833K().getApplicationInfo().nativeLibraryDir;
        } catch (Throwable unused) {
            log.mo117460d("get app so path error");
            return "";
        }
    }

    public static String getCpuArch() {
        C29705p.m119822v();
        return C29705p.f112226o;
    }

    public static int getCrashStackCount() {
        return C29705p.m119822v().m119867aD();
    }

    public static String getCurrentActivity() {
        return ScreenNameManager.getCurrentScreenName();
    }

    public static String getDataTag() {
        return C29705p.m119822v().m119917e();
    }

    public static JsonArray getDeviceData() {
        try {
            return C29709t.m120056g(C29705p.m119822v().m119833K());
        } catch (Throwable th2) {
            log.mo117455a("getDeviceData error", th2);
            return new JsonArray();
        }
    }

    public static long getExcursionOfMsNotConvert(long j11) {
        return C29705p.m119822v().m119926g(j11);
    }

    public static long getInitAgentTime() {
        try {
            return C29705p.m119822v().m119921f(C29705p.m119822v().m119841S());
        } catch (Throwable unused) {
            log.mo117460d("getInitAgentTime error");
            return 0L;
        }
    }

    public static Context getNativeContext() {
        try {
            return C29705p.m119822v().m119833K();
        } catch (Throwable unused) {
            log.mo117460d("getNativeContext error");
            return null;
        }
    }

    public static String getNativeVersion() {
        try {
            return NativeInterface.getNativeVersion();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long getNetworkTimestamp() {
        return C29705p.m119822v().m119900az();
    }

    public static String getSessionId() {
        return NBSBitmapBeansControl.getInstance().getSessionId();
    }

    public static int getStackTraceLimitCount() {
        if (NBSAgent.getStackTraceLimit() == 0) {
            return 100;
        }
        return NBSAgent.getStackTraceLimit();
    }

    public static String getSuuid() {
        return C29705p.m119822v().m119912d(System.currentTimeMillis());
    }

    public static String getUserActionId() {
        if (C29258h.m117592a() == null) {
            return "";
        }
        return C29258h.m117592a();
    }

    public static void initNativeCrash() {
        if (isClassExist()) {
            try {
                C29429a.m118448a().m118451a(C29429a.f111161b, 0, false);
                NativeInterface.initNativeCrash();
                C29429a.m118448a().m118451a(C29429a.f111161b, 1, true);
            } catch (Throwable th2) {
                log.mo117461e("initNativeCrash failed: " + th2.getMessage());
            }
        }
    }

    public static boolean isEnableBrsAgent() {
        return C29705p.m119822v().m119844V();
    }

    public static boolean isInitSuccess() {
        if (C29682ag.m119656g() == 1) {
            return true;
        }
        return false;
    }

    public static void saveFeature() {
        if (!isInitSuccess()) {
            log.mo117454a("init failed ,native crash set feature 0");
            C29682ag.m119621b(0);
        }
    }

    public static void storeUUID(String str) {
        C29227g.m117360a().m117370a(NBSErrorEventType.crash, str);
        new C29677ab(C29705p.m119822v().m119833K()).m119484b(str);
    }
}
