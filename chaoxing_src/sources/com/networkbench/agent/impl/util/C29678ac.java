package com.networkbench.agent.impl.util;

import androidx.annotation.VisibleForTesting;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29678ac {

    /* renamed from: a */
    @VisibleForTesting
    public static int f112127a = 0;

    /* renamed from: b */
    private static final String f112128b = "NBSAgent.StackTraceUtil";

    /* renamed from: a */
    public static void m119538a() {
    }

    /* renamed from: a */
    public static String m119537a(int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        return (stackTrace == null || stackTrace.length <= i11) ? "" : stackTrace[i11].getClassName();
    }

    /* renamed from: b */
    public static boolean m119539b(int i11) {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace == null || stackTrace.length <= i11 + 1) {
                return false;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("methodName is:");
            int i12 = i11 - 1;
            sb2.append(stackTrace[i12].getMethodName());
            sb2.append(", className is:");
            sb2.append(stackTrace[i12].getClassName());
            Logger.debug(f112128b, sb2.toString());
            if (!stackTrace[i12].getMethodName().equals(stackTrace[i11].getMethodName())) {
                return false;
            }
            String className = stackTrace[i12].getClassName();
            String className2 = stackTrace[i11].getClassName();
            Logger.debug(f112128b, "topClassName:" + className + ", beindClassName:" + className2);
            return Class.forName(className).isAssignableFrom(Class.forName(className2));
        } catch (Throwable th2) {
            Logger.error(f112128b, "error isInvokedParentAndChild", th2);
            return false;
        }
    }
}
