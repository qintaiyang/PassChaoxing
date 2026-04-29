package com.alibaba.sdk.android.httpdns.log;

import android.util.Log;
import com.alibaba.sdk.android.httpdns.ILogger;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpDnsLog {

    /* renamed from: a */
    private static final HashSet<ILogger> f9370a = new HashSet<>();

    /* renamed from: a */
    private static boolean f9371a;

    /* renamed from: a */
    public static void m11663a(String str) {
        if (f9371a) {
            Log.d("httpdns", str);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[D]" + str);
            }
        }
    }

    /* renamed from: b */
    public static void m11667b(String str) {
        if (f9371a) {
            Log.e("httpdns", str);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[E]" + str);
            }
        }
    }

    /* renamed from: a */
    public static void m11664a(String str, Throwable th2) {
        if (f9371a) {
            Log.e("httpdns", str, th2);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[E]" + str);
            }
            m11665a(th2);
        }
    }

    /* renamed from: b */
    public static void m11668b(String str, Throwable th2) {
        if (f9371a) {
            Log.e("httpdns", str, th2);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[W]" + str);
            }
            m11665a(th2);
        }
    }

    /* renamed from: c */
    public static void m11669c(String str) {
        if (f9371a) {
            Log.i("httpdns", str);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[I]" + str);
            }
        }
    }

    /* renamed from: d */
    public static void m11670d(String str) {
        if (f9371a) {
            Log.w("httpdns", str);
        }
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log("[W]" + str);
            }
        }
    }

    public static void enable(boolean z11) {
        f9371a = z11;
    }

    public static void removeLogger(ILogger iLogger) {
        if (iLogger != null) {
            f9370a.remove(iLogger);
        }
    }

    public static void setLogger(ILogger iLogger) {
        if (iLogger != null) {
            f9370a.add(iLogger);
        }
    }

    /* renamed from: a */
    private static void m11665a(Throwable th2) {
        HashSet<ILogger> hashSet = f9370a;
        if (hashSet.size() > 0) {
            Iterator<ILogger> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().log(Log.getStackTraceString(th2));
            }
        }
    }

    /* renamed from: a */
    public static boolean m11666a() {
        return f9371a;
    }
}
