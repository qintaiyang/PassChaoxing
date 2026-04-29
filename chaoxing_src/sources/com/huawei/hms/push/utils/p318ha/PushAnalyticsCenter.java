package com.huawei.hms.push.utils.p318ha;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PushAnalyticsCenter {

    /* renamed from: a */
    private PushBaseAnalytics f103607a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.push.utils.ha.PushAnalyticsCenter$a */
    public static class C27552a {

        /* renamed from: a */
        private static PushAnalyticsCenter f103608a = new PushAnalyticsCenter();
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f103607a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f103607a = pushBaseAnalytics;
    }

    public static PushAnalyticsCenter getInstance() {
        return C27552a.f103608a;
    }
}
