package com.baidu.platform.comapi.util;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class ThreadFactoryC4708b implements ThreadFactory {

    /* renamed from: a */
    private String f13529a;

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, this.f13529a);
    }

    public ThreadFactoryC4708b(String str) {
        this.f13529a = "BaiduMapSDK-" + str;
    }
}
