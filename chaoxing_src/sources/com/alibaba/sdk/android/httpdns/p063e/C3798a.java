package com.alibaba.sdk.android.httpdns.p063e;

import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.lang.Thread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3798a implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            HttpDnsLog.m8382a("Catch an uncaught exception, " + thread.getName() + ", error message: " + th.getMessage(), th);
            m8116a(th);
            th.printStackTrace();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    private void m8116a(Throwable th) {
    }
}
