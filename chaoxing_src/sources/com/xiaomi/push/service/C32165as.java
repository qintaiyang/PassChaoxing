package com.xiaomi.push.service;

import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31991eo;
import com.xiaomi.push.service.XMPushService.C32129e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.as */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C32165as {

    /* renamed from: d */
    private static int f124060d = 300000;

    /* renamed from: a */
    private XMPushService f124063a;

    /* renamed from: b */
    private int f124064b = 0;

    /* renamed from: c */
    private int f124065c = 0;

    /* renamed from: a */
    private int f124061a = 500;

    /* renamed from: a */
    private long f124062a = 0;

    /* renamed from: a */
    public void m130882a() {
        this.f124062a = System.currentTimeMillis();
        this.f124063a.m130675a(1);
        this.f124064b = 0;
    }

    public C32165as(XMPushService xMPushService) {
        this.f124063a = xMPushService;
    }

    /* renamed from: a */
    public void m130883a(boolean z11) {
        if (!this.f124063a.m130687a()) {
            AbstractC31818b.m128239c("should not reconnect as no client or network.");
            return;
        }
        if (z11) {
            if (!this.f124063a.m130688a(1)) {
                this.f124064b++;
            }
            this.f124063a.m130675a(1);
            AbstractC31818b.m128228a("ReconnectionManager", "-->tryReconnect(): exec ConnectJob");
            XMPushService xMPushService = this.f124063a;
            xMPushService.getClass();
            xMPushService.m130678a(xMPushService.new C32129e());
            return;
        }
        if (this.f124063a.m130688a(1)) {
            return;
        }
        int iM130881a = m130881a();
        this.f124064b++;
        AbstractC31818b.m128227a("schedule reconnect in " + iM130881a + NBSSpanMetricUnit.Millisecond);
        XMPushService xMPushService2 = this.f124063a;
        xMPushService2.getClass();
        xMPushService2.m130679a(xMPushService2.new C32129e(), (long) iM130881a);
        if (this.f124064b == 2 && C31991eo.m129538a().m129545a()) {
            C32213z.m131240b();
        }
        if (this.f124064b == 3) {
            C32213z.m131237a();
        }
    }

    /* renamed from: a */
    private int m130881a() {
        if (this.f124064b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i11 = this.f124064b;
        if (i11 > 4) {
            return (int) (dRandom * 60000.0d);
        }
        if (i11 > 1) {
            return (int) (dRandom * 10000.0d);
        }
        if (this.f124062a == 0) {
            return 0;
        }
        if (System.currentTimeMillis() - this.f124062a < 310000) {
            int i12 = this.f124061a;
            int i13 = f124060d;
            if (i12 >= i13) {
                return i12;
            }
            int i14 = this.f124065c + 1;
            this.f124065c = i14;
            if (i14 >= 4) {
                return i13;
            }
            this.f124061a = (int) (i12 * 1.5d);
            return i12;
        }
        this.f124061a = 1000;
        this.f124065c = 0;
        return 0;
    }
}
