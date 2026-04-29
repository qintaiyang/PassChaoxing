package com.taobao.accs.net;

import anet.channel.strategy.dispatch.DispatchEvent;
import anet.channel.strategy.dispatch.HttpDispatcher;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.net.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C30222i implements HttpDispatcher.IDispatchEventListener {

    /* renamed from: a */
    final /* synthetic */ C30221h f114978a;

    public C30222i(C30221h c30221h) {
        this.f114978a = c30221h;
    }

    @Override // anet.channel.strategy.dispatch.HttpDispatcher.IDispatchEventListener
    public void onEvent(DispatchEvent dispatchEvent) {
        ThreadPoolExecutorFactory.schedule(new RunnableC30223j(this), C23470c.f86893b, TimeUnit.MILLISECONDS);
    }
}
