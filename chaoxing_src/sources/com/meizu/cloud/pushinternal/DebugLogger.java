package com.meizu.cloud.pushinternal;

import android.content.Context;
import com.meizu.p337d.C28911g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DebugLogger {
    public static boolean debug;

    /* renamed from: e */
    public static void m115483e(String str, String str2) {
        C28911g.m115562c().mo115549b(str, str2);
    }

    public static void init(Context context) {
        C28911g.m115562c().m115563a(context);
    }

    /* renamed from: e */
    public static void m115484e(String str, String str2, Throwable th2) {
        C28911g.m115562c().mo115546a(str, str2, th2);
    }

    public static void init(Context context, String str) {
        C28911g.m115562c().m115564a(context, str);
    }

    /* renamed from: d */
    public static void m115482d(String str, String str2) {
        C28911g.m115562c().mo115552d(str, str2);
    }

    public static void flush() {
        C28911g.m115562c().mo115550b(false);
    }

    /* renamed from: i */
    public static void m115485i(String str, String str2) {
        C28911g.m115562c().mo115545a(str, str2);
    }

    public static boolean isDebuggable() {
        return C28911g.m115562c().mo115548a();
    }

    public static void switchDebug(boolean z11) {
        C28911g.m115562c().mo115547a(z11);
    }

    /* renamed from: w */
    public static void m115486w(String str, String str2) {
        C28911g.m115562c().mo115551c(str, str2);
    }
}
