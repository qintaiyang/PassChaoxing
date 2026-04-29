package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorJNI;
import com.efs.sdk.memleaksdk.monitor.internal.C25664j;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25665k {

    /* renamed from: a */
    private boolean f98161a;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.k$a */
    public static class a {

        /* renamed from: a */
        private static final C25665k f98162a = new C25665k(0);
    }

    public /* synthetic */ C25665k(byte b11) {
        this();
    }

    /* renamed from: a */
    private void m104986a() {
        if (!this.f98161a && UMonitorJNI.f97348a) {
            this.f98161a = true;
            UMonitorJNI.initStrip();
        }
    }

    private C25665k() {
    }

    /* renamed from: a */
    public synchronized boolean m104987a(String str, String str2) {
        C25661g.m104973b("UMonitor.Strip", "path: " + str + "\nstrip: " + str2);
        if (!UMonitor.isNotSupport()) {
            m104986a();
            boolean zM104984a = false;
            if (!this.f98161a) {
                C25661g.m104976d("UMonitor.Strip", "dump failed caused by so not loaded!");
                return false;
            }
            try {
                UMonitorJNI.initStripPath(str, str2);
                zM104984a = C25664j.a.f98160a.m104984a(str);
                C25661g.m104973b("UMonitor.Strip", "dump result " + zM104984a);
            } catch (Exception e11) {
                C25661g.m104974b("UMonitor.Strip", "dump failed caused by ", e11);
            }
            return zM104984a;
        }
        throw new UnsupportedOperationException("not supported! android sdk version: " + Build.VERSION.SDK_INT);
    }
}
