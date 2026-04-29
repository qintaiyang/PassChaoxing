package com.xiaomi.push;

import android.content.Context;
import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.XMPushService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.en */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31990en implements InterfaceC32007fd {

    /* renamed from: a */
    private int f122608a;

    /* renamed from: a */
    AbstractC32004fa f122610a;

    /* renamed from: a */
    XMPushService f122611a;

    /* renamed from: a */
    private Exception f122612a;

    /* renamed from: e */
    private long f122617e;

    /* renamed from: f */
    private long f122618f;

    /* renamed from: a */
    private long f122609a = 0;

    /* renamed from: b */
    private long f122614b = 0;

    /* renamed from: c */
    private long f122615c = 0;

    /* renamed from: d */
    private long f122616d = 0;

    /* renamed from: a */
    private String f122613a = "";

    /* renamed from: b */
    private void m129531b() {
        this.f122614b = 0L;
        this.f122616d = 0L;
        this.f122609a = 0L;
        this.f122615c = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (C31889au.m128680a((Context) this.f122611a)) {
            this.f122609a = jElapsedRealtime;
        }
        if (this.f122611a.m130693c()) {
            this.f122615c = jElapsedRealtime;
        }
    }

    /* renamed from: c */
    private synchronized void m129532c() {
        AbstractC31818b.m128239c("stat connpt = " + this.f122613a + " netDuration = " + this.f122614b + " ChannelDuration = " + this.f122616d + " channelConnectedTime = " + this.f122615c);
        C31986ej c31986ej = new C31986ej();
        c31986ej.f122580a = (byte) 0;
        c31986ej.m129484a(EnumC31985ei.CHANNEL_ONLINE_RATE.m129481a());
        c31986ej.m129485a(this.f122613a);
        c31986ej.m129500d((int) (System.currentTimeMillis() / 1000));
        c31986ej.m129491b((int) (this.f122614b / 1000));
        c31986ej.m129496c((int) (this.f122616d / 1000));
        C31991eo.m129538a().m129543a(c31986ej);
        m129531b();
    }

    /* renamed from: a */
    public Exception m129533a() {
        return this.f122612a;
    }

    /* renamed from: a */
    public synchronized void m129534a() {
        try {
            XMPushService xMPushService = this.f122611a;
            if (xMPushService == null) {
                return;
            }
            String strM128670a = C31889au.m128670a((Context) xMPushService);
            boolean zM128682b = C31889au.m128682b(this.f122611a);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = this.f122609a;
            if (j11 > 0) {
                this.f122614b += jElapsedRealtime - j11;
                this.f122609a = 0L;
            }
            long j12 = this.f122615c;
            if (j12 != 0) {
                this.f122616d += jElapsedRealtime - j12;
                this.f122615c = 0L;
            }
            if (zM128682b) {
                if ((!TextUtils.equals(this.f122613a, strM128670a) && this.f122614b > 30000) || this.f122614b > 5400000) {
                    m129532c();
                }
                this.f122613a = strM128670a;
                if (this.f122609a == 0) {
                    this.f122609a = jElapsedRealtime;
                }
                if (this.f122611a.m130693c()) {
                    this.f122615c = jElapsedRealtime;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C31990en(XMPushService xMPushService) {
        this.f122617e = 0L;
        this.f122618f = 0L;
        this.f122611a = xMPushService;
        m129531b();
        int iMyUid = Process.myUid();
        try {
            this.f122618f = TrafficStats.getUidRxBytes(iMyUid);
            this.f122617e = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("Failed to obtain traffic data during initialization: " + e11);
            this.f122618f = -1L;
            this.f122617e = -1L;
        }
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: b */
    public void mo129057b(AbstractC32004fa abstractC32004fa) {
        m129534a();
        this.f122615c = SystemClock.elapsedRealtime();
        C31992ep.m129552a(0, EnumC31985ei.CONN_SUCCESS.m129481a(), abstractC32004fa.mo129643a(), abstractC32004fa.m129640a());
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129054a(AbstractC32004fa abstractC32004fa) {
        this.f122608a = 0;
        this.f122612a = null;
        this.f122610a = abstractC32004fa;
        this.f122613a = C31889au.m128670a((Context) this.f122611a);
        C31992ep.m129550a(0, EnumC31985ei.CONN_SUCCESS.m129481a());
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129055a(AbstractC32004fa abstractC32004fa, int i11, Exception exc) {
        long uidRxBytes;
        long uidTxBytes;
        if (this.f122608a == 0 && this.f122612a == null) {
            this.f122608a = i11;
            this.f122612a = exc;
            C31992ep.m129558b(abstractC32004fa.mo129643a(), exc);
        }
        if (i11 == 22 && this.f122615c != 0) {
            long jM129641a = abstractC32004fa.m129641a() - this.f122615c;
            if (jM129641a < 0) {
                jM129641a = 0;
            }
            this.f122616d += jM129641a + (C32010fg.m129682b() / 2);
            this.f122615c = 0L;
        }
        m129534a();
        int iMyUid = Process.myUid();
        try {
            uidRxBytes = TrafficStats.getUidRxBytes(iMyUid);
            uidTxBytes = TrafficStats.getUidTxBytes(iMyUid);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("Failed to obtain traffic data: " + e11);
            uidRxBytes = -1;
            uidTxBytes = -1L;
        }
        AbstractC31818b.m128239c("Stats rx=" + (uidRxBytes - this.f122618f) + ", tx=" + (uidTxBytes - this.f122617e));
        this.f122618f = uidRxBytes;
        this.f122617e = uidTxBytes;
    }

    @Override // com.xiaomi.push.InterfaceC32007fd
    /* renamed from: a */
    public void mo129056a(AbstractC32004fa abstractC32004fa, Exception exc) {
        C31992ep.m129551a(0, EnumC31985ei.CHANNEL_CON_FAIL.m129481a(), 1, abstractC32004fa.mo129643a(), C31889au.m128682b(this.f122611a) ? 1 : 0);
        m129534a();
    }
}
