package com.taobao.accs.utl;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ALog {
    public static volatile boolean isPrintLog = true;
    private static final String preTag = "NAccs.";
    private static volatile ILog sLog;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ILog {
        /* renamed from: d */
        void m122472d(String str, String str2);

        /* renamed from: e */
        void m122473e(String str, String str2);

        /* renamed from: e */
        void m122474e(String str, String str2, Throwable th2);

        /* renamed from: i */
        void m122475i(String str, String str2);

        boolean isPrintLog(int i11);

        boolean isValid();

        void setLogLevel(int i11);

        /* renamed from: w */
        void m122476w(String str, String str2);

        /* renamed from: w */
        void m122477w(String str, String str2, Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Level {
        V,
        D,
        I,
        W,
        E,
        L
    }

    /* renamed from: e */
    public static void m122467e(String str, String str2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122473e(strBuildLogTag, strBuildLogMsg);
            } else {
                Log.e(strBuildLogTag, strBuildLogMsg);
            }
        }
    }

    public static boolean isPrintLog() {
        ILog iLog = sLog;
        return iLog != null ? iLog.isPrintLog(4) : isPrintLog;
    }

    /* renamed from: w */
    public static void m122471w(String str, String str2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122476w(strBuildLogTag, strBuildLogMsg);
            } else {
                Log.w(strBuildLogTag, strBuildLogMsg);
            }
        }
    }

    private static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (str != null) {
            sb2.append(str);
        }
        if (objArr != null) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i12 >= objArr.length) {
                    break;
                }
                sb2.append(" ");
                sb2.append(formatKv(objArr[i11], objArr[i12]));
                i11 += 2;
            }
            if (i11 == objArr.length - 1) {
                sb2.append(" ");
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    private static String buildLogTag(String str) {
        return preTag + str;
    }

    private static String formatKv(Object obj, Object obj2) {
        StringBuilder sb2 = new StringBuilder();
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(Constants.COLON_SEPARATOR);
        if (obj2 == null) {
            obj2 = "";
        }
        sb2.append(obj2);
        return sb2.toString();
    }

    public static void setLog(ILog iLog) {
        if (iLog == null || !iLog.isValid()) {
            return;
        }
        sLog = iLog;
    }

    public static void setPrintLog(boolean z11) {
        isPrintLog = z11;
    }

    /* renamed from: d */
    public static void m122465d(String str, String str2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122472d(strBuildLogTag, strBuildLogMsg);
            } else {
                Log.d(strBuildLogTag, strBuildLogMsg);
            }
        }
    }

    /* renamed from: i */
    public static void m122468i(String str, String str2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122475i(strBuildLogTag, strBuildLogMsg);
            } else {
                Log.i(strBuildLogTag, strBuildLogMsg);
            }
        }
    }

    /* renamed from: v */
    public static void m122469v(String str, String str2, Object... objArr) {
        if (isPrintLog()) {
            Log.v(buildLogTag(str), buildLogMsg(str2, objArr));
        }
    }

    public static boolean isPrintLog(Level level) {
        ILog iLog = sLog;
        if (iLog != null) {
            return iLog.isPrintLog(4);
        }
        return isPrintLog;
    }

    /* renamed from: e */
    public static void m122466e(String str, String str2, Throwable th2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122474e(strBuildLogTag, strBuildLogMsg, th2);
            } else {
                Log.e(strBuildLogTag, strBuildLogMsg, th2);
            }
        }
    }

    /* renamed from: w */
    public static void m122470w(String str, String str2, Throwable th2, Object... objArr) {
        if (isPrintLog()) {
            String strBuildLogTag = buildLogTag(str);
            String strBuildLogMsg = buildLogMsg(str2, objArr);
            ILog iLog = sLog;
            if (iLog != null) {
                iLog.m122477w(strBuildLogTag, strBuildLogMsg, th2);
            } else {
                Log.w(strBuildLogTag, strBuildLogMsg, th2);
            }
        }
    }
}
