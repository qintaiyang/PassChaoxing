package com.efs.sdk.memleaksdk.monitor;

import android.app.Application;
import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.internal.C25660f;
import com.efs.sdk.memleaksdk.monitor.internal.C25679y;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UMonitor {
    public static final String TAG = "UMonitor";
    private static Application sApp;

    public static Application getContext() {
        Application application = sApp;
        if (application != null) {
            return application;
        }
        throw new IllegalStateException("UMonitor not init");
    }

    public static void init(Application application) {
        if (application != null) {
            sApp = application;
            C25660f.m104967a().m104968a(application);
        }
    }

    public static void initJavaMonitor(UMonitorConfigJava uMonitorConfigJava) {
        C25679y.f98192b.mo104669a(uMonitorConfigJava);
    }

    public static boolean isNotSupport() {
        return Build.VERSION.SDK_INT > 34;
    }

    public static void startJavaMonitor(long j11) {
        C25679y.f98192b.mo104757a(j11);
    }

    public static void stopJavaMonitor() {
        C25679y.f98192b.mo104759c();
    }
}
