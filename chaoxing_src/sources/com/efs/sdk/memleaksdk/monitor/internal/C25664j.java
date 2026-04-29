package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import android.os.Debug;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorJNI;
import com.networkbench.agent.impl.NBSSpanMetricUnit;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
class C25664j {

    /* renamed from: a */
    private boolean f98159a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.j$a */
    public static class a {

        /* renamed from: a */
        private static final C25664j f98160a = new C25664j(0);
    }

    public /* synthetic */ C25664j(byte b11) {
        this();
    }

    /* renamed from: a */
    private void m104983a() {
        if (!this.f98159a && UMonitorJNI.f97348a) {
            this.f98159a = true;
            UMonitorJNI.init();
        }
    }

    private C25664j() {
    }

    /* renamed from: a */
    public synchronized boolean m104984a(String str) {
        C25661g.m104973b("UMonitor.Dump", "dump " + str);
        if (!UMonitor.isNotSupport()) {
            m104983a();
            boolean zResumeVM = false;
            if (!this.f98159a) {
                C25661g.m104976d("UMonitor.Dump", "failed, so not load.");
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                C25661g.m104973b("UMonitor.Dump", "before suspend.");
                int iSuspendVM = UMonitorJNI.suspendVM();
                if (iSuspendVM == 0) {
                    Debug.dumpHprofData(str);
                    UMonitorJNI.exit();
                } else if (iSuspendVM > 0) {
                    zResumeVM = UMonitorJNI.resumeVM(iSuspendVM);
                    C25661g.m104973b("UMonitor.Dump", "dump hprof result: " + zResumeVM + ", from pid:" + iSuspendVM + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + NBSSpanMetricUnit.Millisecond);
                }
            } catch (Throwable th2) {
                C25661g.m104974b("UMonitor.Dump", "dump hprof failed.", th2);
            }
            return zResumeVM;
        }
        throw new UnsupportedOperationException("not supported! android sdk version: " + Build.VERSION.SDK_INT);
    }
}
