package com.arthenica.ffmpegkit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AbiDetect {

    /* renamed from: a */
    public static final String f9822a = "arm-v7a";

    /* renamed from: b */
    public static final String f9823b = "arm-v7a-neon";

    /* renamed from: c */
    public static boolean f9824c;

    /* renamed from: c */
    public static void m12089c() {
        f9824c = true;
    }

    public static native String getNativeAbi();

    public static native String getNativeBuildConf();

    public static native String getNativeCpuAbi();

    public static native boolean isNativeLTSBuild();

    /* renamed from: a */
    public static String m12087a() {
        return f9824c ? f9823b : getNativeAbi();
    }

    static {
        C4562u.m12306i();
    }

    /* renamed from: b */
    public static String m12088b() {
        return getNativeCpuAbi();
    }
}
