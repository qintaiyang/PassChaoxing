package com.networkbench.agent.impl;

import android.content.Context;
import com.networkbench.agent.impl.plugin.p418c.C29574b;
import com.networkbench.agent.impl.plugin.p418c.C29579g;
import com.networkbench.agent.impl.util.C29692c;
import com.networkbench.agent.impl.util.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSLogger {
    private static final int DEFAULT_TYPE = 10;
    private static final String TAG = "NBSAgent.NBSLogger";
    private static C29579g instance;

    public static void emergencyStop() {
        instance = null;
    }

    public static void customLogInvokeStackTrace(int i11) {
        try {
            if (i11 < 0) {
                Logger.debug(TAG, "nIncIndex is small than 0, skip");
                return;
            }
            C29579g.f111661a = i11;
            if (isInit()) {
                instance.m118957a(i11);
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "error customLogInvokeStackTrace", th2);
        }
    }

    public static C29579g getLogTraceWrapper() {
        return instance;
    }

    public static void initLogTrack(Context context, C29574b c29574b) {
        try {
            if (instance == null) {
                synchronized (NBSLogger.class) {
                    instance = new C29579g("com.networkbench.agent.impl.logtrack.Logan", new C29692c(context), c29574b);
                }
            }
        } catch (Throwable th2) {
            Logger.error(TAG, "initLogTrack error", th2);
        }
    }

    public static boolean isInit() {
        return instance != null;
    }

    private static void flush() {
        try {
            if (!isInit()) {
                return;
            }
            instance.m118963b();
        } catch (Throwable th2) {
            Logger.error(TAG, "flush log to file error", th2);
        }
    }

    public static void logDebug(String str, String str2) {
        try {
            if (!isInit()) {
                return;
            }
            instance.m118961a(str, str2, 10);
        } catch (Throwable th2) {
            Logger.error(TAG, "debug log error", th2);
        }
    }

    public static void logError(String str, String str2) {
        try {
            if (!isInit()) {
                return;
            }
            instance.m118967d(str, str2, 10);
        } catch (Throwable th2) {
            Logger.error(TAG, "error log error", th2);
        }
    }

    public static void logInfo(String str, String str2) {
        try {
            if (!isInit()) {
                return;
            }
            instance.m118964b(str, str2, 10);
        } catch (Throwable th2) {
            Logger.error(TAG, "info log error", th2);
        }
    }

    public static void logWaring(String str, String str2) {
        try {
            if (!isInit()) {
                return;
            }
            instance.m118966c(str, str2, 10);
        } catch (Throwable th2) {
            Logger.error(TAG, "warning log error", th2);
        }
    }
}
