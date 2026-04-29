package com.huawei.hms.aaid.plugin;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ProxyCenter {
    private PushProxy proxy;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.aaid.plugin.ProxyCenter$a */
    public static class C27238a {

        /* renamed from: a */
        private static ProxyCenter f102532a = new ProxyCenter();
    }

    private static ProxyCenter getInstance() {
        return C27238a.f102532a;
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy pushProxy) {
        getInstance().proxy = pushProxy;
    }
}
