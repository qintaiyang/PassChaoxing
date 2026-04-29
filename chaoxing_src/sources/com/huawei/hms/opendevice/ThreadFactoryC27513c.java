package com.huawei.hms.opendevice;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.opendevice.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ThreadFactoryC27513c implements ThreadFactory {

    /* renamed from: a */
    private final ThreadGroup f103451a;

    /* renamed from: b */
    private int f103452b = 1;

    /* renamed from: c */
    private final String f103453c;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        synchronized (this) {
            this.f103452b++;
        }
        Thread thread = new Thread(this.f103451a, runnable, this.f103453c + this.f103452b, 0L);
        thread.setUncaughtExceptionHandler(null);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }

    public ThreadFactoryC27513c(String str) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.f103451a = threadGroup;
        this.f103453c = str + "-pool-";
    }
}
