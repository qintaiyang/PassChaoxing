package com.chaoxing.mobile;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.CrashLog;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p295ui.WebClient;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import l30.C37317b;
import m00.C37590a;
import p878q9.C39258a;
import xcrash.InterfaceC41372f;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C16072i implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final Application f57521a;

    /* renamed from: b */
    public final Thread.UncaughtExceptionHandler f57522b;

    /* renamed from: c */
    public final File f57523c;

    /* renamed from: e */
    public static File m62235e(@NonNull Context context) {
        return C39258a.m159707i(context, CrashHianalyticsData.EVENT_ID_CRASH, new String[0]).getDirectory();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.i$a */
    public static class a implements InterfaceC41372f {

        /* renamed from: a */
        public Application f57524a;

        public a(@NonNull Application application) {
            this.f57524a = application;
        }

        @Override // xcrash.InterfaceC41372f
        public void onCrash(String logPath, String emergency) throws Exception {
            Map<String, String> mapM167473d = TombstoneParser.m167473d(logPath, emergency);
            Map<String, String> mapM62240j = C16072i.m62240j(mapM167473d);
            mapM62240j.putAll(mapM167473d);
            C16072i.m62238h(C16072i.m62235e(this.f57524a), C16072i.m62237g(this.f57524a).m31487d("anr").m31501r(mapM62240j).m31484a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.i$b */
    public static class b implements InterfaceC41372f {

        /* renamed from: a */
        public Application f57525a;

        public b(@NonNull Application application) {
            this.f57525a = application;
        }

        @Override // xcrash.InterfaceC41372f
        public void onCrash(String logPath, String emergency) throws Exception {
            Map<String, String> mapM167473d = TombstoneParser.m167473d(logPath, emergency);
            Map<String, String> mapM62240j = C16072i.m62240j(mapM167473d);
            if (mapM167473d.containsKey("java stacktrace")) {
                mapM62240j.put("java stacktrace", mapM167473d.get("java stacktrace"));
                mapM167473d.remove("java stacktrace");
            }
            if (mapM167473d.containsKey("logcat")) {
                mapM62240j.put("logcat", mapM167473d.get("logcat"));
                mapM167473d.remove("logcat");
            }
            if (mapM167473d.containsKey("signal")) {
                mapM62240j.put("signal", mapM167473d.get("signal"));
                mapM167473d.remove("signal");
            }
            if (mapM167473d.containsKey("backtrace")) {
                mapM62240j.put("backtrace", mapM167473d.get("backtrace"));
                mapM167473d.remove("backtrace");
            }
            if (mapM167473d.containsKey("build id")) {
                mapM62240j.put("build id", mapM167473d.get("build id"));
                mapM167473d.remove("build id");
            }
            if (mapM167473d.containsKey("stack")) {
                mapM62240j.put("stack", mapM167473d.get("stack"));
                mapM167473d.remove("stack");
            }
            mapM62240j.putAll(mapM167473d);
            C16072i.m62238h(C16072i.m62235e(this.f57525a), C16072i.m62237g(this.f57525a).m31487d("native").m31502s(mapM62240j).m31484a());
        }
    }

    /* renamed from: g */
    public static CrashLog.C8205b m62237g(@NonNull Application application) {
        return new CrashLog.C8205b(application).m31503t(WebClient.f100159m).m31490g(C8104e.m30969l().m30985s() ? C4504d.f9767u : "front").m31504u(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: j */
    public static Map<String, String> m62240j(Map<String, String> tombstoneMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (tombstoneMap.containsKey("Tombstone maker")) {
            linkedHashMap.put("Tombstone maker", tombstoneMap.get("Tombstone maker"));
            tombstoneMap.remove("Tombstone maker");
        }
        if (tombstoneMap.containsKey("Crash time")) {
            linkedHashMap.put("Crash type", tombstoneMap.get("Crash type"));
            tombstoneMap.remove("Crash type");
        }
        if (tombstoneMap.containsKey("Start time")) {
            linkedHashMap.put("Start time", tombstoneMap.get("Start time"));
            tombstoneMap.remove("Start time");
        }
        if (tombstoneMap.containsKey("Crash time")) {
            linkedHashMap.put("Crash time", tombstoneMap.get("Crash time"));
            tombstoneMap.remove("Crash time");
        }
        if (tombstoneMap.containsKey("App ID")) {
            linkedHashMap.put("App ID", tombstoneMap.get("App ID"));
            tombstoneMap.remove("App ID");
        }
        if (tombstoneMap.containsKey("App version")) {
            linkedHashMap.put("App version", tombstoneMap.get("App version"));
            tombstoneMap.remove("App version");
        }
        if (tombstoneMap.containsKey("Rooted")) {
            linkedHashMap.put("Rooted", tombstoneMap.get("Rooted"));
            tombstoneMap.remove("Rooted");
        }
        if (tombstoneMap.containsKey("API level")) {
            linkedHashMap.put("API level", tombstoneMap.get("API level"));
            tombstoneMap.remove("API level");
        }
        if (tombstoneMap.containsKey("OS version")) {
            linkedHashMap.put("OS version", tombstoneMap.get("OS version"));
            tombstoneMap.remove("OS version");
        }
        if (tombstoneMap.containsKey("Kernel version")) {
            linkedHashMap.put("Kernel version", tombstoneMap.get("Kernel version"));
            tombstoneMap.remove("Kernel version");
        }
        if (tombstoneMap.containsKey("ABI list")) {
            linkedHashMap.put("ABI list", tombstoneMap.get("ABI list"));
            tombstoneMap.remove("ABI list");
        }
        if (tombstoneMap.containsKey("Manufacturer")) {
            linkedHashMap.put("Manufacturer", tombstoneMap.get("Manufacturer"));
            tombstoneMap.remove("Manufacturer");
        }
        if (tombstoneMap.containsKey("Brand")) {
            linkedHashMap.put("Brand", tombstoneMap.get("Brand"));
            tombstoneMap.remove("Brand");
        }
        if (tombstoneMap.containsKey("Model")) {
            linkedHashMap.put("Model", tombstoneMap.get("Model"));
            tombstoneMap.remove("Model");
        }
        if (tombstoneMap.containsKey("Build fingerprint")) {
            linkedHashMap.put("Build fingerprint", tombstoneMap.get("Build fingerprint"));
            tombstoneMap.remove("Build fingerprint");
        }
        if (tombstoneMap.containsKey("ABI")) {
            linkedHashMap.put("ABI", tombstoneMap.get("ABI"));
            tombstoneMap.remove("ABI");
        }
        if (tombstoneMap.containsKey("pid")) {
            linkedHashMap.put("pid", tombstoneMap.get("pid"));
            tombstoneMap.remove("pid");
        }
        return linkedHashMap;
    }

    public C16072i(@NonNull Application application, @Nullable Thread.UncaughtExceptionHandler defaultHandler) {
        this.f57521a = application;
        this.f57522b = defaultHandler;
        this.f57523c = m62235e(application);
    }

    /* renamed from: h */
    public static void m62238h(@NonNull File logDir, @NonNull CrashLog crashLog) {
        C6335d.m22917b().m22968k().m22959b(crashLog);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }
        C6335d.m22917b().m22962e(logDir).m22966i(new SimpleDateFormat(C37317b.f137893b).format(new Date()) + ".cxlog").m22968k().m22959b(crashLog);
    }

    /* renamed from: i */
    public static void m62239i(@NonNull Application application) {
        m62236f(application);
        Thread.setDefaultUncaughtExceptionHandler(new C16072i(application, Thread.getDefaultUncaughtExceptionHandler()));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NonNull Thread t11, @NonNull Throwable e11) {
        C6335d.m22919d().m23008u().mo22908e(C37590a.f138586c, "uncaughtException", e11);
        m62238h(this.f57523c, m62237g(this.f57521a).m31487d("java").m31499p(t11).m31500q(e11).m31484a());
        if (t11.getName().equals("FinalizerWatchdogDaemon") && (e11 instanceof TimeoutException)) {
            C6335d.m22919d().m23008u().mo22907e("ignore", "ignore FinalizerWatchdogDaemon Crash");
            return;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f57522b;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(t11, e11);
        }
    }

    /* renamed from: f */
    public static void m62236f(@NonNull Application application) {
    }
}
