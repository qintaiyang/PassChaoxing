package com.umeng.crash;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public interface UCrashCallback {
    public static final String TYPE_ANR = "anr";
    public static final String TYPE_EXCEPTION = "exception";
    public static final String TYPE_JAVA = "java";
    public static final String TYPE_NATIVE = "jni";

    Map<String, String> getExtras(String str);
}
