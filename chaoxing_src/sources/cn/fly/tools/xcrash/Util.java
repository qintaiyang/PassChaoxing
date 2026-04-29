package cn.fly.tools.xcrash;

import java.io.File;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class Util {
    static final String ANR_CRASH_TYPE = "anr";
    static final String ANR_LOG_SUFFIX = ".anr.xcrash";
    static final String JAVA_CRASH_TYPE = "java";
    static final String JAVA_LOG_SUFFIX = ".java.xcrash";
    static final String LOG_PREFIX = "tombstone";
    private static final String MEM_INFO_FMT = "%21s %8s\n";
    private static final String MEM_INFO_FMT_2 = "%21s %8s %21s %8s\n";
    static final String NATIVE_CRASH_TYPE = "native";
    static final String NATIVE_LOG_SUFFIX = ".native.xcrash";
    static final String SEP_HEAD = "*** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***";
    static final String SEP_OTHER_THREADS = "--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---";
    static final String SEP_OTHER_THREADS_ENDING = "+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++";
    static final String TAG = "NCRASH";
    static final String TIME_FORMATTER_STR = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
    static final String TRACE_LOG_SUFFIX = ".trace.xcrash";

    public static boolean checkAndCreateDir(String str) {
        File file = new File(str);
        try {
            if (file.exists()) {
                return file.isDirectory();
            }
            file.mkdirs();
            return file.exists() && file.isDirectory();
        } catch (Exception unused) {
            return false;
        }
    }

    private Util() {
    }
}
