package com.p457uc.crashsdk.export;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class LogType {
    public static final int ANR = 1048576;
    public static final String ANR_TYPE = "anr";
    public static final int JAVA = 16;
    public static final String JAVA_TYPE = "java";
    public static final int NATIVE = 1;
    public static final String NATIVE_TYPE = "jni";
    public static final int UNEXP = 256;
    public static final int UNEXP_ALL = 32512;
    public static final int UNEXP_ANR = 1280;
    public static final int UNEXP_EXIT = 8448;
    public static final int UNEXP_KILL_PROCESS = 4352;
    public static final int UNEXP_KNOWN_REASON = 32000;
    public static final int UNEXP_LOW_MEMORY = 2304;
    public static final int UNEXP_OTHER = 768;
    public static final int UNEXP_RESTART = 16640;
    public static final String UNEXP_TYPE = "unexp";

    public static int addType(int i11, int i12) {
        return (i11 | i12) & 1048849;
    }

    public static boolean isForNative(int i11) {
        return (i11 & 1) != 0;
    }

    public static boolean isForANR(int i11) {
        return (i11 & 1048576) != 0;
    }

    public static boolean isForJava(int i11) {
        return (i11 & 16) != 0;
    }

    public static boolean isForUnexp(int i11) {
        return (i11 & 256) != 0;
    }

    public static int removeType(int i11, int i12) {
        return i11 & (~(i12 & 1048849));
    }
}
