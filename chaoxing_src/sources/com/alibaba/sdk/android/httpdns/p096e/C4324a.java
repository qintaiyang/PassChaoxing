package com.alibaba.sdk.android.httpdns.p096e;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4324a implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        try {
            HttpDnsLog.m11664a("Catch an uncaught exception, " + thread.getName() + ", error message: " + th2.getMessage(), th2);
            m11398a(th2);
            th2.printStackTrace();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m11398a(Throwable th2) {
    }
}
