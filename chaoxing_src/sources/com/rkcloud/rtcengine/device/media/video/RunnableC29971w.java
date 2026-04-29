package com.rkcloud.rtcengine.device.media.video;

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final /* synthetic */ class RunnableC29971w implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ CountDownLatch f113848a;

    @Override // java.lang.Runnable
    public final void run() {
        this.f113848a.countDown();
    }
}
