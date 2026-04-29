package com.baidu.platform.comapi.logstatistics;

import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LogUsrActStatistics extends C5156a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.logstatistics.LogUsrActStatistics$b */
    public static class C5155b {

        /* renamed from: a */
        private static final LogUsrActStatistics f14725a = new LogUsrActStatistics();
    }

    private LogUsrActStatistics() {
    }

    public static LogUsrActStatistics getInstance() {
        return C5155b.f14725a;
    }

    public void addLogWithLowLevel(String str, String str2, String str3, Map<String, Object> map) {
        C5159d.m16250b().m16253a(1200, 1, appendLogTag(str, str2, str3), map);
    }
}
