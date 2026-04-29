package com.networkbench.agent.impl.util;

import androidx.annotation.VisibleForTesting;
import com.networkbench.agent.impl.p391d.C29244g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class Logger {

    @VisibleForTesting
    public static C29244g log = new C29244g();

    public static void debug(String str, String str2) {
        log.m117465f(str);
        log.mo117454a(str2);
    }

    public static void error(String str, String str2) {
        log.m117465f(str);
        log.mo117460d(str2);
    }

    public static void info(String str, String str2) {
        log.m117465f(str);
        log.mo117457b(str2);
    }

    public static void verbose(String str, String str2) {
        log.m117465f(str);
        log.mo117459c(str2);
    }

    public static void warning(String str, String str2) {
        log.m117465f(str);
        log.mo117461e(str2);
    }

    public static void debug(String str, String str2, Object... objArr) {
        log.m117465f(str);
        log.mo117456a(str2, objArr);
    }

    public static void error(String str, String str2, Throwable th2) {
        log.m117465f(str);
        log.mo117455a(str2, th2);
    }

    public static void info(String str, String str2, Object... objArr) {
        log.m117465f(str);
        log.mo117458b(str2, objArr);
    }
}
