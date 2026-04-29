package anet.channel.strategy.utils;

import anet.channel.strategy.dispatch.C2493a;
import anet.channel.util.ALog;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ThreadFactoryC2510b implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "AMDC" + C2509a.f1683a.incrementAndGet());
        ALog.m1719i(C2493a.TAG, "thread created!", null, "name", thread.getName());
        thread.setPriority(5);
        return thread;
    }
}
