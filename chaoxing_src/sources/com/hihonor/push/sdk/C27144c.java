package com.hihonor.push.sdk;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hihonor.push.sdk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27144c {
    /* renamed from: a */
    public static void m109283a(String str, String str2, Throwable th2) {
        if (str2.length() > 4000) {
            int i11 = 0;
            while (i11 < str2.length()) {
                int i12 = i11 + 4000;
                if (str2.length() > i12) {
                    str2.substring(i11, i12);
                } else {
                    str2.substring(i11);
                }
                i11 = i12;
            }
        }
    }

    /* renamed from: a */
    public static void m109282a(String str) {
        String strSubstring;
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i11 = 2;
        while (true) {
            if (i11 >= stackTrace.length) {
                strSubstring = "";
                break;
            } else {
                if (!stackTrace[i11].getClass().equals(C27144c.class)) {
                    String className = stackTrace[i11].getClassName();
                    strSubstring = className.substring(className.lastIndexOf(46) + 1);
                    break;
                }
                i11++;
            }
        }
        m109283a("HonorPush_" + strSubstring, str, null);
    }
}
