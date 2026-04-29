package com.chaoxing.xingyun.apm.monitor.performance;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.chaoxing.monitor.utils.C23434a;
import com.chaoxing.xingyun.apm.bean.DevData;
import com.chaoxing.xingyun.apm.bean.MetricsData;
import com.chaoxing.xingyun.apm.monitor.memory.Memory2;
import java.util.Timer;
import java.util.TimerTask;
import nu.C38019a;
import p695ju.C35204b;
import p839ou.C38836a;
import vu.C40807a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.xingyun.apm.monitor.performance.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25190a {

    /* renamed from: d */
    public static final int f95640d = 10000;

    /* renamed from: a */
    public Timer f95641a;

    /* renamed from: b */
    public TimerTask f95642b;

    /* renamed from: c */
    public final DeviceInfo f95643c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.monitor.performance.a$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.xingyun.apm.monitor.performance.a$b */
    public static final class b {

        /* renamed from: a */
        public static final C25190a f95644a = new C25190a(null);
    }

    public /* synthetic */ C25190a(a aVar) {
        this();
    }

    public C25190a() {
        this.f95643c = new DeviceInfo();
    }

    /* renamed from: a */
    public static C25190a m102869a() {
        return b.f95644a;
    }

    /* renamed from: d */
    public DeviceInfo m102872d() {
        return this.f95643c;
    }

    /* renamed from: e */
    public void m102873e() {
        this.f95643c.setDeviceId(C35204b.m140028e());
        this.f95643c.setModel(Build.MODEL);
        this.f95643c.setRoot(C23434a.m94063k());
    }

    /* renamed from: g */
    public void m102875g() {
        TimerTask timerTask = this.f95642b;
        if (timerTask != null) {
            timerTask.cancel();
            this.f95642b = null;
        }
        Timer timer = this.f95641a;
        if (timer != null) {
            timer.cancel();
            this.f95641a = null;
        }
    }

    /* renamed from: b */
    public DevData m102870b(Context context) {
        DeviceInfo deviceInfoM102872d = m102869a().m102872d();
        DevData devData = new DevData();
        devData.setDid(deviceInfoM102872d.getDeviceId());
        if (ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) {
            devData.setAid(C40807a.m165746a(context));
        }
        devData.setOs("android");
        devData.setDm(deviceInfoM102872d.getModel());
        devData.setIsRoot(deviceInfoM102872d.isRoot() ? 1 : 0);
        return devData;
    }

    /* renamed from: c */
    public MetricsData m102871c() throws Throwable {
        Memory2 memory2M158622d = C38836a.m158622d();
        String strM156607c = C38019a.m156605a().m156607c();
        MetricsData metricsData = new MetricsData();
        metricsData.setM(memory2M158622d.getTotalMemory());
        metricsData.setFs(memory2M158622d.getFreeMemory());
        metricsData.setCpu(strM156607c);
        return metricsData;
    }

    /* renamed from: f */
    public void m102874f() {
        m102875g();
        if (this.f95641a == null) {
            this.f95641a = new Timer();
        }
        if (this.f95642b == null) {
            this.f95642b = new a();
        }
        this.f95641a.schedule(this.f95642b, 5000L, 10000L);
    }
}
