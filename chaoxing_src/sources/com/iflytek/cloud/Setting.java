package com.iflytek.cloud;

import android.os.Environment;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.resource.Resource;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class Setting {

    /* renamed from: a */
    public static final String f105865a;

    /* renamed from: b */
    private static String f105866b;

    /* renamed from: c */
    private static boolean f105867c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LOG_LEVEL {
        all,
        detail,
        normal,
        low,
        none
    }

    @Deprecated
    public static boolean getLocationEnable() {
        return false;
    }

    static {
        String str = Environment.getExternalStorageDirectory().getPath() + "/msc/msc.log";
        f105865a = str;
        f105866b = str;
        f105867c = false;
    }

    public static LOG_LEVEL getLogLevel() {
        LOG_LEVEL log_level = LOG_LEVEL.none;
        try {
            return LOG_LEVEL.values()[DebugLog.getLogLevel().ordinal()];
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            return log_level;
        }
    }

    public static String getLogPath() {
        return f105866b;
    }

    public static boolean getSaveTestLog() {
        return f105867c;
    }

    public static void setLogLevel(LOG_LEVEL log_level) {
        if (log_level != null) {
            try {
                DebugLog.setLogLevel(DebugLog.z895z.values()[log_level.ordinal()]);
            } catch (Exception e11) {
                DebugLog.LogE(e11);
            }
        }
    }

    public static void setLogPath(String str) {
        f105866b = str;
    }

    public static void setSaveTestLog(boolean z11) {
        f105867c = z11;
    }

    private Setting() {
    }

    public static boolean getShowLog() {
        return DebugLog.getShowLog();
    }

    public static void setLocale(Locale locale) {
        Resource.setUILanguage(locale);
    }

    public static void setShowLog(boolean z11) {
        DebugLog.setShowLog(z11);
    }

    @Deprecated
    public static void setLocationEnable(boolean z11) {
    }
}
