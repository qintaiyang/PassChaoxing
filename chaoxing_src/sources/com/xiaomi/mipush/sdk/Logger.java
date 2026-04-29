package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import com.xiaomi.push.C31952dc;
import com.xiaomi.push.C31953dd;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logger {
    private static boolean sDisablePushLog;
    private static LoggerInterface sUserLogger;

    public static void disablePushFileLog(Context context) {
        sDisablePushLog = true;
        setPushLog(context);
    }

    public static void enablePushFileLog(Context context) {
        sDisablePushLog = false;
        setPushLog(context);
    }

    @Deprecated
    public static File getLogFile(String str) {
        return null;
    }

    public static LoggerInterface getUserLogger() {
        return sUserLogger;
    }

    public static void setLogger(Context context, LoggerInterface loggerInterface) {
        sUserLogger = loggerInterface;
        setPushLog(context);
    }

    public static void setPushLog(Context context) {
        LoggerInterface loggerInterface = sUserLogger;
        boolean z11 = loggerInterface != null;
        boolean z12 = sDisablePushLog;
        if (!(z12 ? false : z11)) {
            loggerInterface = null;
        }
        AbstractC31818b.m128225a(new C31952dc(loggerInterface, z12 ? null : C31953dd.m129155a(context)));
    }

    @Deprecated
    public static void uploadLogFile(Context context, boolean z11) {
    }
}
