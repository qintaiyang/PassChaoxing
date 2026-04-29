package anet.channel.util;

import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ALog {
    private static Object LOG_BREAK;
    private static boolean canUseTlog;
    private static boolean isPrintLog;
    private static volatile ILog log;
    public static Logcat logcat;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ILog {
        /* renamed from: d */
        void mo2395d(String str, String str2);

        /* renamed from: e */
        void mo2396e(String str, String str2);

        /* renamed from: e */
        void mo2397e(String str, String str2, Throwable th2);

        /* renamed from: i */
        void mo2398i(String str, String str2);

        boolean isPrintLog(int i11);

        boolean isValid();

        void setLogLevel(int i11);

        /* renamed from: w */
        void mo2399w(String str, String str2);

        /* renamed from: w */
        void mo2400w(String str, String str2, Throwable th2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Level {

        /* renamed from: D */
        public static final int f2430D = 1;

        /* renamed from: E */
        public static final int f2431E = 4;

        /* renamed from: I */
        public static final int f2432I = 2;

        /* renamed from: N */
        public static final int f2433N = 5;

        /* renamed from: V */
        public static final int f2434V = 0;

        /* renamed from: W */
        public static final int f2435W = 3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Logcat implements ILog {
        int defaultLevel = 1;

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: e */
        public void mo2396e(String str, String str2) {
            Log.e(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        public boolean isValid() {
            return true;
        }

        @Override // anet.channel.util.ALog.ILog
        public void setLogLevel(int i11) {
            if (i11 < 0 || i11 > 5) {
                this.defaultLevel = 5;
            } else {
                this.defaultLevel = i11;
            }
        }

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: w */
        public void mo2399w(String str, String str2) {
            Log.w(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: e */
        public void mo2397e(String str, String str2, Throwable th2) {
            Log.e(str, str2, th2);
        }

        @Override // anet.channel.util.ALog.ILog
        public boolean isPrintLog(int i11) {
            return i11 >= this.defaultLevel;
        }

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: w */
        public void mo2400w(String str, String str2, Throwable th2) {
            Log.w(str, str2, th2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: d */
        public void mo2395d(String str, String str2) {
            Log.d(str, str2);
        }

        @Override // anet.channel.util.ALog.ILog
        /* renamed from: i */
        public void mo2398i(String str, String str2) {
            Log.i(str, str2);
        }
    }

    /* renamed from: d */
    public static void m2652d(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(1) || log == null) {
            return;
        }
        log.mo2395d(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* renamed from: e */
    public static void m2654e(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(4) || log == null) {
            return;
        }
        log.mo2396e(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* renamed from: i */
    public static void m2655i(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(2) || log == null) {
            return;
        }
        log.mo2398i(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    /* renamed from: w */
    public static void m2657w(String str, String str2, String str3, Object... objArr) {
        if (!isPrintLog(3) || log == null) {
            return;
        }
        log.mo2399w(buildLogTag(str), buildLogMsg(str2, str3, objArr));
    }

    static {
        Logcat logcat2 = new Logcat();
        logcat = logcat2;
        log = logcat2;
        LOG_BREAK = "|";
        isPrintLog = true;
        canUseTlog = true;
    }

    private static String buildLogMsg(String str, String str2, Object... objArr) {
        if (str == null && str2 == null && objArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(64);
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(LOG_BREAK);
            sb2.append("[seq:");
            sb2.append(str2);
            sb2.append("] ");
        }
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
                Object obj = objArr[i11];
                if (obj == null) {
                    obj = "";
                }
                sb2.append(obj);
                sb2.append(Constants.COLON_SEPARATOR);
                Object obj2 = objArr[i12];
                if (obj2 == null) {
                    obj2 = "";
                }
                sb2.append(obj2);
                i11 += 2;
            }
            if (i11 < objArr.length) {
                sb2.append(" ");
                sb2.append(objArr[i11]);
            }
        }
        return sb2.toString();
    }

    public static ILog getLog() {
        return log;
    }

    public static boolean isPrintLog(int i11) {
        if (isPrintLog && log != null) {
            return log.isPrintLog(i11);
        }
        return false;
    }

    public static void setLevel(int i11) {
        if (log != null) {
            log.setLogLevel(i11);
        }
    }

    public static void setLog(ILog iLog) {
        if (iLog == null) {
            return;
        }
        if ((canUseTlog || !iLog.getClass().getSimpleName().toLowerCase().contains("tlog")) && iLog.isValid()) {
            log = iLog;
        }
    }

    public static void setPrintLog(boolean z11) {
        isPrintLog = z11;
    }

    @Deprecated
    public static void setUseTlog(boolean z11) {
        if (z11) {
            canUseTlog = true;
        } else {
            canUseTlog = false;
            log = logcat;
        }
    }

    /* renamed from: e */
    public static void m2653e(String str, String str2, String str3, Throwable th2, Object... objArr) {
        if (!isPrintLog(4) || log == null) {
            return;
        }
        log.mo2397e(buildLogTag(str), buildLogMsg(str2, str3, objArr), th2);
    }

    /* renamed from: w */
    public static void m2656w(String str, String str2, String str3, Throwable th2, Object... objArr) {
        if (!isPrintLog(3) || log == null) {
            return;
        }
        log.mo2400w(buildLogTag(str), buildLogMsg(str2, str3, objArr), th2);
    }

    private static String buildLogTag(String str) {
        return str;
    }
}
