package com.vivo.push.util;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class ThreadFactoryC31789h implements ThreadFactory {

    /* renamed from: a */
    final /* synthetic */ String f121660a;

    public ThreadFactoryC31789h(String str) {
        this.f121660a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName(this.f121660a);
        thread.setDaemon(true);
        return thread;
    }
}
