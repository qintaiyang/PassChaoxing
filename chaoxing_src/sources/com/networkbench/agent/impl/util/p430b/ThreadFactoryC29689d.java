package com.networkbench.agent.impl.util.p430b;

import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ThreadFactoryC29689d implements ThreadFactory {

    /* renamed from: a */
    private final ThreadGroup f112177a;

    /* renamed from: b */
    private final AtomicInteger f112178b = new AtomicInteger(1);

    /* renamed from: c */
    private final String f112179c;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f112177a, runnable, this.f112179c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.f112178b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }

    public ThreadFactoryC29689d(String str) {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = Thread.currentThread().getThreadGroup();
        }
        this.f112177a = threadGroup;
        this.f112179c = str;
    }
}
