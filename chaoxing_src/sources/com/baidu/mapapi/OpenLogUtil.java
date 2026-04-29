package com.baidu.mapapi;

import com.baidu.mapsdkplatform.comjni.tools.C5022a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class OpenLogUtil {

    /* renamed from: a */
    private static ModuleName f12308a = null;

    /* renamed from: b */
    private static boolean f12309b = true;

    /* renamed from: c */
    private static boolean f12310c;

    /* renamed from: d */
    private static String f12311d;

    public static String getMapLogFilePath() {
        return f12311d;
    }

    public static boolean isMapLogEnable() {
        return f12310c;
    }

    public static boolean isNativeLogAnalysisEnable() {
        return f12309b;
    }

    public static void setMapLogEnable(boolean z11) {
        f12310c = z11;
    }

    public static void setMapLogFilePath(String str) {
        f12311d = str;
    }

    public static void setModuleLogEnable(ModuleName moduleName, boolean z11) {
        f12308a = moduleName;
        C5022a.m15237a(z11, moduleName.ordinal());
    }

    public static void setNativeLogAnalysisEnable(boolean z11) {
        f12309b = z11;
    }
}
