package com.networkbench.agent.impl.coulometry;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.background.NBSApplicationStateMonitor;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29165a;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29166b;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29167c;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29168d;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29169e;
import com.networkbench.agent.impl.coulometry.p380a.p382b.C29170f;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.coulometry.p383b.C29184k;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29173b {

    /* renamed from: a */
    BatteryManager f110060a;

    /* renamed from: c */
    private ScheduledExecutorService f110062c;

    /* renamed from: d */
    private int f110063d;

    /* renamed from: f */
    private ScheduledFuture<?> f110065f;

    /* renamed from: g */
    private boolean f110066g;

    /* renamed from: e */
    private int f110064e = 600000;

    /* renamed from: b */
    List<C29170f> f110061b = Collections.synchronizedList(new ArrayList());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.b$a */
    public static final class a {

        /* renamed from: a */
        private static int f110069a = 3;

        /* renamed from: b */
        private static int f110070b = 3;

        /* renamed from: c */
        private static int f110071c = 3;

        /* renamed from: a */
        public static boolean m117154a() {
            int i11 = f110069a;
            if (i11 != 3) {
                return i11 == 1;
            }
            String str = Build.BRAND;
            int i12 = (C29682ag.m119682r(str) || !str.toLowerCase().contains("oppo")) ? 2 : 1;
            f110069a = i12;
            return i12 == 1;
        }

        /* renamed from: b */
        public static boolean m117155b() {
            int i11 = f110069a;
            if (i11 != 3) {
                return i11 == 1;
            }
            String str = Build.BRAND;
            int i12 = (C29682ag.m119682r(str) || !str.toLowerCase().contains("realme")) ? 2 : 1;
            f110069a = i12;
            return i12 == 1;
        }

        /* renamed from: c */
        public static boolean m117156c() {
            int i11 = f110070b;
            if (i11 != 3) {
                return i11 == 1;
            }
            String str = Build.HARDWARE;
            int i12 = (C29682ag.m119682r(str) || !(str.toLowerCase().contains("hi") || str.toLowerCase().contains("kirin"))) ? 2 : 1;
            f110070b = i12;
            return i12 == 1;
        }

        /* renamed from: d */
        public static boolean m117157d() {
            int i11 = f110071c;
            if (i11 != 3) {
                return i11 == 1;
            }
            String str = Build.BRAND;
            int i12 = (C29682ag.m119682r(str) || !str.toLowerCase().contains(AndroidReferenceMatchers.SAMSUNG)) ? 2 : 1;
            f110071c = i12;
            return i12 == 1;
        }
    }

    /* renamed from: d */
    private void m117148d() {
        this.f110062c = Executors.newScheduledThreadPool(1);
    }

    /* renamed from: b */
    public boolean m117152b() {
        return this.f110065f != null;
    }

    /* renamed from: c */
    public synchronized void m117153c() {
        if (!m117152b()) {
            C29245h.m117499z("NBSCoulometryService: Attempting to stop when not running");
            return;
        }
        try {
            this.f110065f.cancel(true);
            this.f110065f = null;
            ScheduledExecutorService scheduledExecutorService = this.f110062c;
            if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                this.f110062c.shutdown();
            }
        } catch (Throwable th2) {
            C29245h.m117490q("HarvestTimer stop  has an error : " + th2.getMessage());
        }
    }

    /* renamed from: b */
    private void m117146b(long j11, C29167c c29167c) {
        AbstractC29175b abstractC29175b = (AbstractC29175b) CoulometryModuleWrapper.getInstance().getEvent("Location");
        if (abstractC29175b == null) {
            C29245h.m117499z("event is null");
            return;
        }
        long jM117163d = abstractC29175b.m117163d();
        C29245h.m117499z("extractedLocation  locationDruation:" + jM117163d);
        C29168d c29168d = new C29168d(InterfaceC29161a.f110004j, "", "s");
        c29168d.m117116a(m117140a(((float) jM117163d) / 1000.0f, j11), c29168d.m117115a());
        c29167c.m117112a(c29168d);
    }

    /* renamed from: d */
    private void m117149d(long j11, C29167c c29167c) {
        C29184k c29184k = (C29184k) CoulometryModuleWrapper.getInstance().getEvent(InterfaceC29161a.f110002h);
        if (c29184k != null) {
            long jM117200a = c29184k.m117200a();
            C29245h.m117499z("extractedTrafficCount  trafficCount:" + jM117200a);
            C29168d c29168d = new C29168d(InterfaceC29161a.f110002h, "", NBSSpanMetricUnit.Kilobytes);
            c29168d.m117116a(m117140a((float) jM117200a, j11), c29168d.m117115a());
            c29167c.m117112a(c29168d);
        }
    }

    /* renamed from: a */
    public synchronized void m117150a() {
        try {
            if (m117152b()) {
                return;
            }
            ScheduledExecutorService scheduledExecutorService = this.f110062c;
            if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
                m117148d();
            }
            if (C29705p.m119822v().m119868aE().m119992a()) {
                C29245h.m117499z("NBSGlobalSettings.isMainProcess :" + C29705p.f112228q);
                if (this.f110066g && C29705p.f112228q == 0) {
                    this.f110065f = this.f110062c.scheduleAtFixedRate(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.coulometry.b.1

                        /* renamed from: a */
                        float f110067a = 0.0f;

                        @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
                        public void tryCatchRun() {
                            float fM117139a;
                            if (NBSApplicationStateMonitor.getInstance().isForegrounded()) {
                                C29173b c29173b = C29173b.this;
                                if (c29173b.f110060a == null) {
                                    c29173b.f110060a = (BatteryManager) C29705p.m119822v().m119833K().getSystemService("batterymanager");
                                }
                                Intent intentRegisterReceiver = C29705p.m119822v().m119833K().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                                if (intentRegisterReceiver != null) {
                                    int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                                    int intExtra2 = 0;
                                    if (intExtra != 2 && intExtra != 5) {
                                        if (this.f110067a == 0.0f) {
                                            this.f110067a = C29173b.m117139a(C29173b.this.f110060a);
                                        }
                                        if (this.f110067a > 10000.0f) {
                                            fM117139a = C29173b.m117139a(C29173b.this.f110060a) / 1000.0f;
                                        } else {
                                            fM117139a = C29173b.m117139a(C29173b.this.f110060a);
                                        }
                                        intExtra2 = intentRegisterReceiver.getIntExtra("temperature", 0);
                                    } else {
                                        fM117139a = 0.0f;
                                    }
                                    if (fM117139a != 0.0f && fM117139a != -1.0f && intExtra2 != 0 && intExtra2 != -1) {
                                        C29173b.this.m117142a(intExtra2, fM117139a);
                                    }
                                }
                            }
                        }
                    }, 0L, this.f110063d, TimeUnit.MILLISECONDS);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C29173b(int i11, boolean z11) {
        this.f110063d = 5000;
        this.f110066g = true;
        if (i11 > 5) {
            this.f110063d = i11;
        }
        this.f110066g = z11;
        this.f110062c = Executors.newScheduledThreadPool(2);
    }

    /* renamed from: c */
    private void m117147c(long j11, C29167c c29167c) {
        AbstractC29175b abstractC29175b = (AbstractC29175b) CoulometryModuleWrapper.getInstance().getEvent(InterfaceC29161a.f109997c);
        if (abstractC29175b != null) {
            long jM117165f = abstractC29175b.m117165f();
            C29245h.m117499z("extractedWakeLock  wakeLockDruation:" + jM117165f);
            C29168d c29168d = new C29168d(InterfaceC29161a.f110003i, "", "s");
            c29168d.m117116a(m117140a(((float) jM117165f) / 1000.0f, j11), c29168d.m117115a());
            c29167c.m117112a(c29168d);
            return;
        }
        C29245h.m117499z("event is null");
    }

    /* renamed from: a */
    public void m117151a(C29169e c29169e) {
        if (C29705p.m119822v().m119868aE().m119992a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m117144a(c29169e.m117132d());
            m117149d(jCurrentTimeMillis, c29169e.m117132d());
            m117147c(jCurrentTimeMillis, c29169e.m117132d());
            m117146b(jCurrentTimeMillis, c29169e.m117132d());
            m117143a(jCurrentTimeMillis, c29169e.m117132d());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m117142a(float f11, float f12) {
        C29170f c29170f;
        try {
            int size = this.f110061b.size();
            if (size != 0 && (c29170f = this.f110061b.get(size - 1)) != null && c29170f.f110051a.equals(Harvest.currentActivity)) {
                if (f11 != 0.0f && f11 != -1.0f) {
                    c29170f.f110052b.add(Float.valueOf(f11 / 10.0f));
                }
                if (f12 == 0.0f || f12 == -1.0f) {
                    return;
                }
                c29170f.f110053c.add(Float.valueOf(f12));
                return;
            }
            C29170f c29170f2 = new C29170f(Harvest.currentActivity);
            if (f11 != 0.0f && f11 != -1.0f) {
                c29170f2.f110052b.add(Float.valueOf(f11 / 10.0f));
            }
            if (f12 != 0.0f && f12 != -1.0f) {
                c29170f2.f110053c.add(Float.valueOf(f12));
            }
            this.f110061b.add(c29170f2);
        } catch (Throwable th2) {
            C29245h.m117499z("addTemperatureAndElectric has an error : " + th2.getMessage());
        }
    }

    /* renamed from: a */
    private void m117143a(long j11, C29167c c29167c) {
        AbstractC29175b abstractC29175b = (AbstractC29175b) CoulometryModuleWrapper.getInstance().getEvent(InterfaceC29161a.f109996b);
        if (abstractC29175b != null) {
            long jM117164e = abstractC29175b.m117164e();
            C29245h.m117499z("extractedAlarm alarmSetCount:" + jM117164e);
            C29168d c29168d = new C29168d(InterfaceC29161a.f110005k, "", "");
            c29168d.m117116a(m117140a((float) jM117164e, j11), c29168d.m117115a());
            c29167c.m117112a(c29168d);
            return;
        }
        C29245h.m117499z("event is null");
    }

    /* renamed from: a */
    private synchronized void m117144a(C29167c c29167c) {
        try {
            C29245h.m117499z("extractedBattery " + this.f110061b.size());
            if (this.f110061b.size() > 0) {
                C29168d c29168d = new C29168d(InterfaceC29161a.f110000f, "", "°C");
                C29168d c29168d2 = new C29168d(InterfaceC29161a.f110001g, "", "mA");
                for (C29170f c29170f : this.f110061b) {
                    c29170f.m117133a();
                    if (c29170f.m117134b().floatValue() != 0.0f) {
                        c29168d.m117116a(m117141a(c29170f.m117134b().floatValue(), c29170f.f110054d, c29170f.f110051a), c29168d.m117115a());
                    }
                    if (c29170f.m117135c().floatValue() != 0.0f) {
                        c29168d2.m117116a(m117141a(c29170f.m117135c().floatValue(), c29170f.f110054d, c29170f.f110051a), c29168d2.m117115a());
                    }
                }
                c29167c.m117112a(c29168d2);
                c29167c.m117112a(c29168d);
                this.f110061b.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @RequiresApi(api = 21)
    /* renamed from: a */
    public static float m117139a(BatteryManager batteryManager) {
        float longProperty = batteryManager.getLongProperty(2);
        if (longProperty < -1.0E7f || longProperty > 1.0E7f) {
            return 0.0f;
        }
        return Math.abs(longProperty);
    }

    /* renamed from: a */
    private C29166b m117140a(float f11, long j11) {
        C29166b c29166b = new C29166b(j11, f11);
        c29166b.m117107a(new C29165a("app.on_background", "0"));
        return c29166b;
    }

    /* renamed from: a */
    private C29166b m117141a(float f11, long j11, String str) {
        C29166b c29166b = new C29166b(j11, f11);
        c29166b.m117107a(new C29165a("page.name", str));
        c29166b.m117107a(new C29165a("app.on_background", "0"));
        return c29166b;
    }
}
