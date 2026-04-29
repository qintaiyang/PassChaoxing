package com.networkbench.agent.impl.okhttp3.tcp;

import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSHttpTcpFactory implements EventListener.Factory {

    /* renamed from: a */
    private EventListener.Factory f111539a;

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        EventListener.Factory factory = this.f111539a;
        if (factory == null) {
            return new NBSHttpTcpListener(call.request().url());
        }
        EventListener eventListenerCreate = factory.create(call);
        return eventListenerCreate.getClass().getName().startsWith("com.tencent") ? eventListenerCreate : new NBSHttpTcpListener(call.request().url(), eventListenerCreate);
    }

    public void setFactory(EventListener.Factory factory) {
        if (factory.getClass().getName().startsWith("com.networkbench.agent.impl")) {
            return;
        }
        this.f111539a = factory;
    }
}
