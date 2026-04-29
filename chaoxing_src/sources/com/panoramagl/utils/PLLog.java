package com.panoramagl.utils;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLLog {
    private static final String kPanoramaGLTag = "PanoramaGL - ";

    public static void debug(String str, String str2) {
        Log.d(kPanoramaGLTag + str, str2);
    }

    public static void error(String str, String str2) {
        Log.e(kPanoramaGLTag + str, str2);
    }

    public static void debug(String str, Throwable th2) {
        Log.d(kPanoramaGLTag + str, "", th2);
    }

    public static void error(String str, Throwable th2) {
        Log.e(kPanoramaGLTag + str, "", th2);
    }

    public static void debug(String str, String str2, Object... objArr) {
        Log.d(kPanoramaGLTag + str, String.format(str2, objArr));
    }

    public static void error(String str, String str2, Object... objArr) {
        Log.e(kPanoramaGLTag + str, String.format(str2, objArr));
    }
}
